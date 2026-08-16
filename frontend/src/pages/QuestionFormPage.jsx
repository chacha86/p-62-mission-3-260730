import React, { useState, useEffect } from 'react';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { questionApi } from '../api/question';
import { categoryApi } from '../api/category';
import { useAuth } from '../context/AuthContext';
import MarkdownEditor from '../components/MarkdownEditor';
import { ArrowLeft, Save } from 'lucide-react';

export default function QuestionFormPage() {
  const { id } = useParams(); // 수정 모드일 때 id 존재
  const isEdit = Boolean(id);
  const navigate = useNavigate();
  const { user, loading: authLoading } = useAuth();

  const [categories, setCategories] = useState([]);
  const [selectedCategoryId, setSelectedCategoryId] = useState('');
  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  // 로그인 확인
  useEffect(() => {
    if (!authLoading && !user) {
      navigate('/signin', { replace: true });
    }
  }, [user, authLoading, navigate]);

  // 카테고리 목록 로드
  useEffect(() => {
    categoryApi.getCategories()
      .then((data) => {
        if (Array.isArray(data)) {
          setCategories(data);
          if (data.length > 0 && !selectedCategoryId) {
            setSelectedCategoryId(data[0].id.toString());
          }
        }
      })
      .catch(() => {});
  }, []);

  // 수정 모드일 때 기존 데이터 로드
  useEffect(() => {
    if (isEdit) {
      setLoading(true);
      questionApi.getQuestion(id)
        .then((q) => {
          setTitle(q.title || '');
          setContent(q.content || '');
          if (q.category?.id) {
            setSelectedCategoryId(q.category.id.toString());
          }
        })
        .catch((err) => {
          alert(err.message || '질문 정보를 불러올 수 없습니다.');
          navigate('/');
        })
        .finally(() => setLoading(false));
    }
  }, [id, isEdit, navigate]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    if (!title.trim()) {
      setError('제목을 입력해주세요.');
      return;
    }
    if (!content.trim()) {
      setError('내용을 입력해주세요.');
      return;
    }
    if (!selectedCategoryId) {
      setError('카테고리를 선택해주세요.');
      return;
    }

    const selectedCategory = categories.find((c) => c.id.toString() === selectedCategoryId);

    try {
      setLoading(true);
      if (isEdit) {
        await questionApi.updateQuestion(id, {
          title,
          content,
          category: selectedCategory,
        });
        alert('질문이 수정되었습니다.');
        navigate(`/question/${id}`);
      } else {
        const response = await questionApi.createQuestion({
          title,
          content,
          category: selectedCategory,
        });
        alert('질문이 등록되었습니다.');
        const newId = response.id || response.questionId;
        navigate(newId ? `/question/${newId}` : '/');
      }
    } catch (err) {
      setError(err.message || '저장에 실패했습니다.');
    } finally {
      setLoading(false);
    }
  };

  if (authLoading || !user) {
    return (
      <div className="card" style={{ textAlign: 'center', padding: '3rem', color: 'var(--text-muted)' }}>
        로그인 정보를 확인하는 중입니다...
      </div>
    );
  }

  return (
    <div style={{ maxWidth: '800px', margin: '0 auto' }}>
      <div style={{ marginBottom: '1.25rem' }}>
        <Link to={isEdit ? `/question/${id}` : '/'} className="btn btn-outline btn-sm" style={{ display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
          <ArrowLeft size={14} /> {isEdit ? '질문으로 돌아가기' : '목록으로 돌아가기'}
        </Link>
      </div>

      <div className="card">
        <h1 style={{ fontSize: '1.4rem', fontWeight: 700, marginBottom: '1.5rem', color: 'var(--text-primary)' }}>
          {isEdit ? '질문 수정하기' : '새 질문 작성하기'}
        </h1>

        {error && <div className="alert alert-danger">{error}</div>}

        <form onSubmit={handleSubmit}>
          {/* 카테고리 선택 */}
          <div className="form-group">
            <label className="form-label">카테고리</label>
            <select
              className="form-select"
              value={selectedCategoryId}
              onChange={(e) => setSelectedCategoryId(e.target.value)}
              disabled={loading}
            >
              {categories.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.name}
                </option>
              ))}
            </select>
          </div>

          {/* 제목 입력 */}
          <div className="form-group">
            <label className="form-label">제목</label>
            <input
              type="text"
              className="form-input"
              placeholder="궁금한 내용을 요약하여 제목을 작성해주세요"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              disabled={loading}
            />
          </div>

          {/* 본문 마크다운 에디터 */}
          <div className="form-group">
            <label className="form-label">내용 (마크다운 지원)</label>
            <MarkdownEditor
              value={content}
              onChange={setContent}
              placeholder="질문 내용을 자세하게 작성해주세요. 마크다운 문법(코드 블록, 목록 등)을 지원합니다."
            />
          </div>

          <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '0.5rem', marginTop: '1.5rem' }}>
            <Link to={isEdit ? `/question/${id}` : '/'} className="btn btn-outline">
              취소
            </Link>
            <button type="submit" className="btn btn-primary" disabled={loading}>
              <Save size={16} />
              <span>{loading ? '저장 중...' : isEdit ? '수정 완료' : '질문 등록'}</span>
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
