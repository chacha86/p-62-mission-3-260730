import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { CornerDownRight, MessageCircle, Send, Edit2, Trash2 } from 'lucide-react';

export default function ReplySection({
  targetId,
  type = 'question', // 'question' | 'answer'
  apiService,
}) {
  const { user } = useAuth();
  const [replies, setReplies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [newContent, setNewContent] = useState('');
  const [replyToId, setReplyToId] = useState(null);
  const [childContent, setChildContent] = useState('');
  const [editReplyId, setEditReplyId] = useState(null);
  const [editContent, setEditContent] = useState('');

  const fetchReplies = async () => {
    try {
      setLoading(true);
      const data = await apiService.getReplies(targetId);
      // Spring Data Page or Array
      const items = Array.isArray(data) ? data : data.content || [];
      setReplies(items);
    } catch (err) {
      console.error('Failed to load replies:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (targetId) {
      fetchReplies();
    }
  }, [targetId]);

  const handleCreateParent = async (e) => {
    e.preventDefault();
    if (!newContent.trim()) return;
    try {
      await apiService.createParentReply(targetId, newContent);
      setNewContent('');
      fetchReplies();
    } catch (err) {
      alert(err.message || '댓글 작성에 실패했습니다.');
    }
  };

  const handleCreateChild = async (parentId) => {
    if (!childContent.trim()) return;
    try {
      await apiService.createChildReply(targetId, parentId, childContent);
      setChildContent('');
      setReplyToId(null);
      fetchReplies();
    } catch (err) {
      alert(err.message || '대댓글 작성에 실패했습니다.');
    }
  };

  const handleUpdate = async (replyId) => {
    if (!editContent.trim()) return;
    try {
      await apiService.updateReply(targetId, replyId, editContent);
      setEditReplyId(null);
      setEditContent('');
      fetchReplies();
    } catch (err) {
      alert(err.message || '댓글 수정에 실패했습니다.');
    }
  };

  const handleShallowDelete = async (replyId) => {
    if (!window.confirm('댓글을 삭제하시겠습니까?')) return;
    try {
      await apiService.shallowDeleteReply(targetId, replyId);
      fetchReplies();
    } catch (err) {
      alert(err.message || '댓글 삭제에 실패했습니다.');
    }
  };

  const handleDeepDelete = async (replyId) => {
    if (!window.confirm('댓글을 완전히 삭제하시겠습니까? (복구 불가)')) return;
    try {
      await apiService.deepDeleteReply(targetId, replyId);
      fetchReplies();
    } catch (err) {
      alert(err.message || '댓글 완전 삭제에 실패했습니다.');
    }
  };

  // 부모 댓글과 자식 댓글 트리 구성 (백엔드 엔티티 구조: parentId / parentReply)
  // reply.isDeleted, reply.deleted, reply.content, reply.author, reply.createdAt
  const parentReplies = replies.filter((r) => !r.parentId && !r.parent);
  const getChildReplies = (parentId) =>
    replies.filter(
      (r) =>
        r.parentId === parentId ||
        (r.parent && r.parent.id === parentId)
    );

  return (
    <div className="reply-tree">
      <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', marginBottom: '0.75rem', fontWeight: 600, fontSize: '0.9rem', color: 'var(--text-secondary)' }}>
        <MessageCircle size={16} />
        <span>댓글 {replies.length}개</span>
      </div>

      {/* 부모 댓글 목록 */}
      {loading ? (
        <p style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>댓글을 불러오는 중...</p>
      ) : parentReplies.length === 0 ? (
        <p style={{ fontSize: '0.85rem', color: 'var(--text-muted)', marginBottom: '0.75rem' }}>작성된 댓글이 없습니다.</p>
      ) : (
        <div style={{ display: 'flex', flexDirection: 'column' }}>
          {parentReplies.map((reply) => {
            const isAuthor = user && reply.author && (user.id === reply.author.id || user.username === reply.author.username);
            const children = getChildReplies(reply.id);
            const isShallowDeleted = reply.shallowDeleted || reply.isDeleted || reply.deleted;

            return (
              <div key={reply.id} className="reply-item">
                <div className="reply-header">
                  <span className="reply-author">{reply.author?.username || '익명'}</span>
                  <span className="reply-date">
                    {reply.createdAt ? new Date(reply.createdAt).toLocaleDateString('ko-KR', { month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) : ''}
                  </span>
                </div>

                {editReplyId === reply.id ? (
                  <div style={{ marginTop: '0.4rem', display: 'flex', gap: '0.4rem' }}>
                    <input
                      type="text"
                      className="form-input"
                      style={{ padding: '0.4rem 0.6rem', fontSize: '0.9rem' }}
                      value={editContent}
                      onChange={(e) => setEditContent(e.target.value)}
                    />
                    <button className="btn btn-primary btn-sm" onClick={() => handleUpdate(reply.id)}>저장</button>
                    <button className="btn btn-outline btn-sm" onClick={() => setEditReplyId(null)}>취소</button>
                  </div>
                ) : (
                  <p style={{
                    fontSize: '0.9rem',
                    color: isShallowDeleted ? 'var(--text-muted)' : 'var(--text-primary)',
                    fontStyle: isShallowDeleted ? 'italic' : 'normal'
                  }}>
                    {isShallowDeleted ? '삭제된 댓글입니다.' : reply.content}
                  </p>
                )}

                <div className="reply-actions">
                  {user && !isShallowDeleted && (
                    <button
                      type="button"
                      className="reply-action-btn"
                      onClick={() => {
                        setReplyToId(replyToId === reply.id ? null : reply.id);
                        setChildContent('');
                      }}
                    >
                      답글 달기
                    </button>
                  )}
                  {isAuthor && !isShallowDeleted && (
                    <>
                      <button
                        type="button"
                        className="reply-action-btn"
                        onClick={() => {
                          setEditReplyId(reply.id);
                          setEditContent(reply.content);
                        }}
                      >
                        수정
                      </button>
                      <button
                        type="button"
                        className="reply-action-btn"
                        onClick={() => handleShallowDelete(reply.id)}
                      >
                        삭제
                      </button>
                    </>
                  )}
                </div>

                {/* 대댓글 작성 폼 */}
                {replyToId === reply.id && (
                  <div style={{ marginTop: '0.6rem', marginLeft: '1.5rem', display: 'flex', gap: '0.4rem' }}>
                    <CornerDownRight size={16} style={{ color: 'var(--text-muted)', marginTop: '0.5rem' }} />
                    <input
                      type="text"
                      className="form-input"
                      placeholder="답글을 입력하세요..."
                      style={{ padding: '0.4rem 0.6rem', fontSize: '0.9rem' }}
                      value={childContent}
                      onChange={(e) => setChildContent(e.target.value)}
                      onKeyDown={(e) => {
                        if (e.key === 'Enter') handleCreateChild(reply.id);
                      }}
                    />
                    <button className="btn btn-primary btn-sm" onClick={() => handleCreateChild(reply.id)}>
                      등록
                    </button>
                  </div>
                )}

                {/* 자식 댓글(대댓글) 목록 */}
                {children.map((child) => {
                  const isChildAuthor = user && child.author && (user.id === child.author.id || user.username === child.author.username);
                  const isChildDeleted = child.shallowDeleted || child.isDeleted || child.deleted;

                  return (
                    <div key={child.id} className="reply-item reply-child">
                      <div className="reply-header">
                        <span className="reply-author">{child.author?.username || '익명'}</span>
                        <span className="reply-date">
                          {child.createdAt ? new Date(child.createdAt).toLocaleDateString('ko-KR', { month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' }) : ''}
                        </span>
                      </div>

                      {editReplyId === child.id ? (
                        <div style={{ marginTop: '0.4rem', display: 'flex', gap: '0.4rem' }}>
                          <input
                            type="text"
                            className="form-input"
                            style={{ padding: '0.4rem 0.6rem', fontSize: '0.9rem' }}
                            value={editContent}
                            onChange={(e) => setEditContent(e.target.value)}
                          />
                          <button className="btn btn-primary btn-sm" onClick={() => handleUpdate(child.id)}>저장</button>
                          <button className="btn btn-outline btn-sm" onClick={() => setEditReplyId(null)}>취소</button>
                        </div>
                      ) : (
                        <p style={{
                          fontSize: '0.9rem',
                          color: isChildDeleted ? 'var(--text-muted)' : 'var(--text-primary)',
                          fontStyle: isChildDeleted ? 'italic' : 'normal'
                        }}>
                          {isChildDeleted ? '삭제된 댓글입니다.' : child.content}
                        </p>
                      )}

                      {isChildAuthor && !isChildDeleted && (
                        <div className="reply-actions">
                          <button
                            type="button"
                            className="reply-action-btn"
                            onClick={() => {
                              setEditReplyId(child.id);
                              setEditContent(child.content);
                            }}
                          >
                            수정
                          </button>
                          <button
                            type="button"
                            className="reply-action-btn"
                            onClick={() => handleShallowDelete(child.id)}
                          >
                            삭제
                          </button>
                        </div>
                      )}
                    </div>
                  );
                })}
              </div>
            );
          })}
        </div>
      )}

      {/* 부모 댓글 작성 폼 */}
      {user ? (
        <form onSubmit={handleCreateParent} style={{ marginTop: '0.75rem', display: 'flex', gap: '0.5rem' }}>
          <input
            type="text"
            className="form-input"
            placeholder="댓글을 남겨보세요..."
            style={{ padding: '0.45rem 0.75rem', fontSize: '0.9rem' }}
            value={newContent}
            onChange={(e) => setNewContent(e.target.value)}
          />
          <button type="submit" className="btn btn-primary btn-sm">
            <Send size={14} /> 등록
          </button>
        </form>
      ) : (
        <p style={{ fontSize: '0.85rem', color: 'var(--text-muted)', marginTop: '0.5rem' }}>
          댓글을 작성하려면 로그인이 필요합니다.
        </p>
      )}
    </div>
  );
}
