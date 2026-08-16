import React, { useState, useEffect } from 'react';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { questionApi } from '../api/question';
import { answerApi } from '../api/answer';
import { questionReplyApi, answerReplyApi } from '../api/reply';
import { useAuth } from '../context/AuthContext';
import MarkdownViewer from '../components/MarkdownViewer';
import MarkdownEditor from '../components/MarkdownEditor';
import ReplySection from '../components/ReplySection';
import Pagination from '../components/Pagination';
import { ThumbsUp, Eye, MessageSquare, Edit3, Trash2, ArrowLeft, Send } from 'lucide-react';

export default function QuestionDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();

  const [question, setQuestion] = useState(null);
  const [answers, setAnswers] = useState([]);
  const [answersTotalPages, setAnswersTotalPages] = useState(0);
  const [answerPage, setAnswerPage] = useState(0);
  const [answerSort, setAnswerSort] = useState('createdDate,desc');
  const [newAnswerContent, setNewAnswerContent] = useState('');
  const [editingAnswerId, setEditingAnswerId] = useState(null);
  const [editAnswerContent, setEditAnswerContent] = useState('');
  const [loading, setLoading] = useState(true);
  const [submittingAnswer, setSubmittingAnswer] = useState(false);

  // 질문 상세 로드 & 조회수 증가
  useEffect(() => {
    const fetchDetail = async () => {
      try {
        setLoading(true);
        // 조회수 증가
        try {
          await questionApi.increaseViewCount(id);
        } catch {}

        const qData = await questionApi.getQuestion(id);
        setQuestion(qData);
      } catch (err) {
        alert(err.message || '질문글을 불러오지 못했습니다.');
        navigate('/');
      } finally {
        setLoading(false);
      }
    };

    if (id) fetchDetail();
  }, [id, navigate]);

  // 답변 목록 로드
  const fetchAnswers = async () => {
    try {
      const data = await answerApi.getAnswers(id, answerPage, 10, answerSort);
      setAnswers(data.content || []);
      setAnswersTotalPages(data.totalPages || 0);
    } catch (err) {
      console.error('Failed to load answers:', err);
    }
  };

  useEffect(() => {
    if (id) fetchAnswers();
  }, [id, answerPage, answerSort]);

  // 질문 추천
  const handleVoteQuestion = async () => {
    if (!user) {
      alert('로그인이 필요합니다.');
      return;
    }
    try {
      await questionApi.voteQuestion(id);
      const updated = await questionApi.getQuestion(id);
      setQuestion(updated);
    } catch (err) {
      alert(err.message || '추천 처리에 실패했습니다.');
    }
  };

  // 질문 삭제
  const handleDeleteQuestion = async () => {
    if (!window.confirm('정말 이 질문을 삭제하시겠습니까?')) return;
    try {
      await questionApi.deleteQuestion(id);
      alert('질문이 삭제되었습니다.');
      navigate('/');
    } catch (err) {
      alert(err.message || '질문 삭제에 실패했습니다.');
    }
  };

  // 답변 등록
  const handleCreateAnswer = async (e) => {
    e.preventDefault();
    if (!user) {
      alert('로그인이 필요합니다.');
      return;
    }
    if (!newAnswerContent.trim()) {
      alert('답변 내용을 입력해주세요.');
      return;
    }

    try {
      setSubmittingAnswer(true);
      await answerApi.createAnswer(id, newAnswerContent);
      setNewAnswerContent('');
      setAnswerPage(0);
      fetchAnswers();
    } catch (err) {
      alert(err.message || '답변 등록에 실패했습니다.');
    } finally {
      setSubmittingAnswer(false);
    }
  };

  // 답변 추천
  const handleVoteAnswer = async (answerId) => {
    if (!user) {
      alert('로그인이 필요합니다.');
      return;
    }
    try {
      await answerApi.voteAnswer(answerId);
      fetchAnswers();
    } catch (err) {
      alert(err.message || '답변 추천에 실패했습니다.');
    }
  };

  // 답변 수정
  const handleUpdateAnswer = async (answerId) => {
    if (!editAnswerContent.trim()) return;
    try {
      await answerApi.updateAnswer(answerId, editAnswerContent);
      setEditingAnswerId(null);
      setEditAnswerContent('');
      fetchAnswers();
    } catch (err) {
      alert(err.message || '답변 수정에 실패했습니다.');
    }
  };

  // 답변 삭제
  const handleDeleteAnswer = async (answerId) => {
    if (!window.confirm('정말 이 답변을 삭제하시겠습니까?')) return;
    try {
      await answerApi.deleteAnswer(answerId);
      fetchAnswers();
    } catch (err) {
      alert(err.message || '답변 삭제에 실패했습니다.');
    }
  };

  if (loading || !question) {
    return (
      <div className="card" style={{ textAlign: 'center', padding: '4rem', color: 'var(--text-muted)' }}>
        질문 정보를 불러오는 중입니다...
      </div>
    );
  }

  const isQuestionAuthor = user && question.author && user.id === question.author.id;
  const categoryName = question.categoryName || '일반';
  const questionVoteCount = question.votes?.length ?? question.voteCount ?? 0;

  return (
    <div>
      {/* Back Button */}
      <div style={{ marginBottom: '1.25rem' }}>
        <Link to="/" className="btn btn-outline btn-sm" style={{ display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
          <ArrowLeft size={14} /> 목록으로 돌아가기
        </Link>
      </div>

      {/* Question Card */}
      <div className="card" style={{ marginBottom: '2rem' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.6rem' }}>
          <span className="badge badge-primary">{categoryName}</span>
          <span style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>
            {question.author?.username || '익명'} · {new Date(question.createdDate || Date.now()).toLocaleDateString('ko-KR', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' })}
          </span>
        </div>

        <h1 style={{ fontSize: '1.6rem', fontWeight: 700, marginBottom: '1.25rem', color: 'var(--text-primary)' }}>
          {question.title}
        </h1>

        {/* Content Body with Markdown */}
        <div style={{ minHeight: '100px', marginBottom: '1.5rem' }}>
          <MarkdownViewer content={question.content} />
        </div>

        {/* Question Footer: Actions & Voting */}
        <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', borderTop: '1px solid var(--border-color)', paddingTop: '1rem' }}>
          <div style={{ display: 'flex', gap: '0.5rem', alignItems: 'center' }}>
            <button
              type="button"
              className="btn btn-outline btn-sm"
              onClick={handleVoteQuestion}
              style={{ display: 'inline-flex', alignItems: 'center', gap: '0.4rem' }}
            >
              <ThumbsUp size={15} />
              <span>추천 {questionVoteCount}</span>
            </button>

            <div style={{ display: 'flex', alignItems: 'center', gap: '0.3rem', color: 'var(--text-muted)', fontSize: '0.85rem', marginLeft: '0.5rem' }}>
              <Eye size={15} />
              <span>조회 {question.viewCount || 0}</span>
            </div>
          </div>

          {isQuestionAuthor && (
            <div style={{ display: 'flex', gap: '0.4rem' }}>
              <Link to={`/question/edit/${question.id}`} className="btn btn-outline btn-sm">
                <Edit3 size={14} /> 수정
              </Link>
              <button type="button" className="btn btn-danger btn-sm" onClick={handleDeleteQuestion}>
                <Trash2 size={14} /> 삭제
              </button>
            </div>
          )}
        </div>

        {/* Question Comments (Replies) */}
        <ReplySection
          targetId={question.id}
          type="question"
          apiService={questionReplyApi}
        />
      </div>

      {/* Answers Section */}
      <div style={{ marginBottom: '2rem' }}>
        <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1rem' }}>
          <h2 style={{ fontSize: '1.25rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
            <MessageSquare size={20} />
            <span>답변 {answers.length}개</span>
          </h2>

          <select
            className="form-select"
            style={{ width: 'auto', padding: '0.35rem 0.65rem', fontSize: '0.85rem' }}
            value={answerSort}
            onChange={(e) => setAnswerSort(e.target.value)}
          >
            <option value="createdDate,desc">최신순</option>
            <option value="createdDate,asc">오래된순</option>
          </select>
        </div>

        {/* Answer List */}
        {answers.length === 0 ? (
          <div className="card" style={{ textAlign: 'center', padding: '2rem', color: 'var(--text-muted)', marginBottom: '1.5rem' }}>
            아직 등록된 답변이 없습니다. 첫 번째 답변을 작성해보세요!
          </div>
        ) : (
          <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem', marginBottom: '1.5rem' }}>
            {answers.map((ans) => {
              const isAnsAuthor = user && ans.author && user.id === ans.author.id;
              const ansVoteCount = ans.votes?.length ?? ans.voteCount ?? 0;

              return (
                <div key={ans.id} className="card" style={{ padding: '1.25rem' }}>
                  <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '0.75rem' }}>
                    <span style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>
                      <strong>{ans.author?.username || '익명'}</strong> · {new Date(ans.createdDate || Date.now()).toLocaleDateString('ko-KR', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' })}
                    </span>

                    {isAnsAuthor && !editingAnswerId && (
                      <div style={{ display: 'flex', gap: '0.3rem' }}>
                        <button
                          type="button"
                          className="btn btn-outline btn-sm"
                          onClick={() => {
                            setEditingAnswerId(ans.id);
                            setEditAnswerContent(ans.content);
                          }}
                        >
                          <Edit3 size={13} /> 수정
                        </button>
                        <button
                          type="button"
                          className="btn btn-danger btn-sm"
                          onClick={() => handleDeleteAnswer(ans.id)}
                        >
                          <Trash2 size={13} /> 삭제
                        </button>
                      </div>
                    )}
                  </div>

                  {editingAnswerId === ans.id ? (
                    <div style={{ marginBottom: '1rem' }}>
                      <MarkdownEditor
                        value={editAnswerContent}
                        onChange={setEditAnswerContent}
                      />
                      <div style={{ display: 'flex', gap: '0.5rem', marginTop: '0.75rem' }}>
                        <button className="btn btn-primary btn-sm" onClick={() => handleUpdateAnswer(ans.id)}>
                          수정 완료
                        </button>
                        <button className="btn btn-outline btn-sm" onClick={() => setEditingAnswerId(null)}>
                          취소
                        </button>
                      </div>
                    </div>
                  ) : (
                    <div style={{ marginBottom: '1rem' }}>
                      <MarkdownViewer content={ans.content} />
                    </div>
                  )}

                  {/* Answer Footer (Vote) */}
                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <button
                      type="button"
                      className="btn btn-outline btn-sm"
                      onClick={() => handleVoteAnswer(ans.id)}
                    >
                      <ThumbsUp size={14} />
                      <span>추천 {ansVoteCount}</span>
                    </button>
                  </div>

                  {/* Answer Comments (Replies) */}
                  <ReplySection
                    targetId={ans.id}
                    type="answer"
                    apiService={answerReplyApi}
                  />
                </div>
              );
            })}
          </div>
        )}

        <Pagination
          page={answerPage}
          totalPages={answersTotalPages}
          onPageChange={setAnswerPage}
        />
      </div>

      {/* Answer Write Form */}
      <div className="card">
        <h3 style={{ fontSize: '1.15rem', fontWeight: 600, marginBottom: '0.75rem' }}>답변 작성</h3>
        {user ? (
          <form onSubmit={handleCreateAnswer}>
            <div className="form-group">
              <MarkdownEditor
                value={newAnswerContent}
                onChange={setNewAnswerContent}
                placeholder="답변 내용을 마크다운으로 작성해보세요..."
              />
            </div>
            <div style={{ display: 'flex', justifyContent: 'flex-end' }}>
              <button type="submit" className="btn btn-primary" disabled={submittingAnswer}>
                <Send size={16} />
                <span>{submittingAnswer ? '등록 중...' : '답변 등록'}</span>
              </button>
            </div>
          </form>
        ) : (
          <div style={{ textAlign: 'center', padding: '1.5rem', color: 'var(--text-muted)' }}>
            <p style={{ marginBottom: '0.75rem' }}>답변을 작성하려면 로그인이 필요합니다.</p>
            <Link to="/signin" className="btn btn-primary btn-sm">로그인하러 가기</Link>
          </div>
        )}
      </div>
    </div>
  );
}
