import React, { useState, useEffect } from 'react';
import { Link, useSearchParams, useNavigate } from 'react-router-dom';
import { questionApi } from '../api/question';
import { categoryApi } from '../api/category';
import { useAuth } from '../context/AuthContext';
import Pagination from '../components/Pagination';
import { Eye, ThumbsUp, MessageSquare, PlusCircle, Search, Filter } from 'lucide-react';

export default function QuestionListPage() {
  const navigate = useNavigate();
  const { user } = useAuth();
  const [searchParams, setSearchParams] = useSearchParams();
  const [questions, setQuestions] = useState([]);
  const [categories, setCategories] = useState([]);
  const [totalPages, setTotalPages] = useState(0);
  const [totalElements, setTotalElements] = useState(0);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');

  const currentPage = parseInt(searchParams.get('page') || '0', 10);
  const currentCategory = searchParams.get('category') || '';
  const currentSort = searchParams.get('sort') || 'createdDate,desc';

  useEffect(() => {
    categoryApi.getCategories()
      .then((data) => {
        if (Array.isArray(data)) setCategories(data);
      })
      .catch(() => {});
  }, []);

  useEffect(() => {
    const fetchQuestions = async () => {
      try {
        setLoading(true);
        const data = await questionApi.getQuestions(currentPage, 10, currentSort);
        setQuestions(data.content || []);
        setTotalPages(data.totalPages || 0);
        setTotalElements(data.totalElements || 0);
      } catch (err) {
        console.error('Failed to load questions:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchQuestions();
  }, [currentPage, currentSort]);

  const handlePageChange = (newPage) => {
    searchParams.set('page', newPage.toString());
    setSearchParams(searchParams);
  };

  const handleSortChange = (newSort) => {
    searchParams.set('sort', newSort);
    searchParams.set('page', '0');
    setSearchParams(searchParams);
  };

  const handleCategorySelect = (categoryName) => {
    if (categoryName) {
      searchParams.set('category', categoryName);
    } else {
      searchParams.delete('category');
    }
    searchParams.set('page', '0');
    setSearchParams(searchParams);
  };

  // 클라이언트 사이드 카테고리 & 검색어 필터링
  const filteredQuestions = questions.filter((q) => {
    const matchesCategory = !currentCategory || q.categoryName === currentCategory;
    const matchesSearch = !searchTerm ||
      q.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
      q.content.toLowerCase().includes(searchTerm.toLowerCase());
    return matchesCategory && matchesSearch;
  });

  const handleCreateQuestionClick = () => {
    if (!user) {
      alert('로그인이 필요한 서비스입니다.');
      navigate('/signin');
      return;
    }
    navigate('/question/create');
  };

  return (
    <div>
      {/* Top Banner & Action */}
      <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1.5rem', flexWrap: 'wrap', gap: '1rem' }}>
        <div>
          <h1 style={{ fontSize: '1.6rem', fontWeight: 700, color: 'var(--text-primary)' }}>
            {currentCategory ? `${currentCategory} 게시판` : '모든 질문과 답변'}
          </h1>
          <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem', marginTop: '0.2rem' }}>
            궁금한 점을 질문하고 다양한 개발 지식을 공유해보세요.
          </p>
        </div>
        <button type="button" onClick={handleCreateQuestionClick} className="btn btn-primary">
          <PlusCircle size={18} />
          <span>질문 등록하기</span>
        </button>
      </div>

      {/* Filter & Search Bar */}
      <div className="card" style={{ marginBottom: '1.5rem', padding: '1rem' }}>
        <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', gap: '1rem', flexWrap: 'wrap' }}>
          {/* Category Chips */}
          <div style={{ display: 'flex', gap: '0.4rem', flexWrap: 'wrap', alignItems: 'center' }}>
            <button
              type="button"
              className={`btn btn-sm ${!currentCategory ? 'btn-primary' : 'btn-outline'}`}
              onClick={() => handleCategorySelect('')}
            >
              전체
            </button>
            {categories.map((cat) => (
              <button
                key={cat.id}
                type="button"
                className={`btn btn-sm ${currentCategory === cat.name ? 'btn-primary' : 'btn-outline'}`}
                onClick={() => handleCategorySelect(cat.name)}
              >
                {cat.name}
              </button>
            ))}
          </div>

          {/* Sort & Search */}
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem', flexWrap: 'wrap' }}>
            <div style={{ position: 'relative', width: '220px' }}>
              <input
                type="text"
                className="form-input"
                placeholder="제목 또는 내용 검색"
                style={{ paddingLeft: '2rem', padding: '0.45rem 0.6rem 0.45rem 2rem', fontSize: '0.85rem' }}
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
              />
              <Search size={15} style={{ position: 'absolute', left: '0.65rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
            </div>

            <select
              className="form-select"
              style={{ width: 'auto', padding: '0.45rem 0.75rem', fontSize: '0.85rem' }}
              value={currentSort}
              onChange={(e) => handleSortChange(e.target.value)}
            >
              <option value="createdDate,desc">최신순</option>
              <option value="createdDate,asc">오래된순</option>
            </select>
          </div>
        </div>
      </div>

      {/* Question List */}
      {loading ? (
        <div className="card" style={{ textAlign: 'center', padding: '3rem', color: 'var(--text-muted)' }}>
          질문 목록을 불러오는 중입니다...
        </div>
      ) : filteredQuestions.length === 0 ? (
        <div className="card" style={{ textAlign: 'center', padding: '3rem' }}>
          <p style={{ color: 'var(--text-muted)', marginBottom: '1rem' }}>등록된 질문이 없습니다.</p>
          <Link to="/question/create" className="btn btn-primary btn-sm">첫 번째 질문을 작성해보세요!</Link>
        </div>
      ) : (
        <div style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
          {filteredQuestions.map((q) => {
            const categoryName = q.categoryName || '일반';
            const answerCount = q.answers?.length ?? q.answerCount ?? 0;
            const authorName = q.author?.username || '익명';
            const dateStr = q.createdDate ? new Date(q.createdDate).toLocaleDateString('ko-KR', { year: 'numeric', month: 'short', day: 'numeric' }) : '';

            return (
              <div key={q.id} className="card" style={{ padding: '1.25rem', transition: 'border-color 0.15s ease', cursor: 'pointer' }}>
                <div style={{ display: 'flex', alignItems: 'flex-start', justifyContent: 'space-between', gap: '1rem' }}>
                  <div style={{ flex: 1 }}>
                    <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.4rem' }}>
                      <span className="badge badge-primary">{categoryName}</span>
                      <span style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>{authorName} · {dateStr}</span>
                    </div>

                    <Link to={`/question/${q.id}`} style={{ textDecoration: 'none' }}>
                      <h2 style={{ fontSize: '1.15rem', fontWeight: 600, color: 'var(--text-primary)', marginBottom: '0.4rem', lineHeight: 1.4 }}>
                        {q.title}
                      </h2>
                    </Link>

                    <p style={{
                      fontSize: '0.9rem',
                      color: 'var(--text-secondary)',
                      display: '-webkit-box',
                      WebkitLineClamp: 2,
                      WebkitBoxOrient: 'vertical',
                      overflow: 'hidden',
                      lineHeight: 1.5
                    }}>
                      {q.content}
                    </p>
                  </div>

                  {/* Stats Box */}
                  <div style={{ display: 'flex', gap: '1rem', alignItems: 'center', color: 'var(--text-muted)', fontSize: '0.85rem' }}>
                    <div style={{ display: 'flex', alignItems: 'center', gap: '0.25rem' }} title="조회수">
                      <Eye size={15} />
                      <span>{q.viewCount || 0}</span>
                    </div>
                    <div style={{ display: 'flex', alignItems: 'center', gap: '0.25rem' }} title="추천 수">
                      <ThumbsUp size={15} />
                      <span>{q.votes?.length ?? q.voteCount ?? 0}</span>
                    </div>
                    <div style={{
                      display: 'flex',
                      alignItems: 'center',
                      gap: '0.25rem',
                      padding: '0.25rem 0.5rem',
                      borderRadius: 'var(--radius-sm)',
                      backgroundColor: answerCount > 0 ? 'var(--brand-primary-light)' : 'var(--bg-subtle)',
                      color: answerCount > 0 ? 'var(--brand-primary)' : 'var(--text-muted)',
                      fontWeight: answerCount > 0 ? 600 : 400
                    }} title="답변 수">
                      <MessageSquare size={15} />
                      <span>{answerCount}</span>
                    </div>
                  </div>
                </div>
              </div>
            );
          })}
        </div>
      )}

      {/* Pagination */}
      <Pagination
        page={currentPage}
        totalPages={totalPages}
        onPageChange={handlePageChange}
      />
    </div>
  );
}
