import React, { useState, useEffect } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { categoryApi } from '../api/category';
import { MessageSquare, User, LogOut, PlusCircle, LogIn, UserPlus } from 'lucide-react';

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [categories, setCategories] = useState([]);

  useEffect(() => {
    categoryApi.getCategories()
      .then((data) => {
        if (Array.isArray(data)) setCategories(data);
      })
      .catch(() => {});
  }, []);

  const handleLogout = async () => {
    await logout();
    navigate('/');
  };

  return (
    <header className="navbar">
      <div className="navbar-inner">
        <div style={{ display: 'flex', alignItems: 'center', gap: '2rem' }}>
          <Link to="/" className="brand-logo">
            <MessageSquare size={24} />
            <span>SBB Q&amp;A</span>
          </Link>

          <nav className="nav-links">
            <Link
              to="/"
              className={`nav-link ${location.pathname === '/' ? 'active' : ''}`}
            >
              전체글
            </Link>
            {categories.map((cat) => (
              <Link
                key={cat.id}
                to={`/?category=${encodeURIComponent(cat.name)}`}
                className={`nav-link ${location.search.includes(`category=${encodeURIComponent(cat.name)}`) ? 'active' : ''}`}
              >
                {cat.name}
              </Link>
            ))}
          </nav>
        </div>

        <div className="nav-auth">
          {user ? (
            <>
              <Link to="/question/create" className="btn btn-primary btn-sm">
                <PlusCircle size={16} />
                <span>질문 등록</span>
              </Link>
              <Link to="/profile" className="btn btn-outline btn-sm">
                <User size={16} />
                <span>{user.username || '내 프로필'}</span>
              </Link>
              <button onClick={handleLogout} className="btn btn-outline btn-sm" title="로그아웃">
                <LogOut size={16} />
              </button>
            </>
          ) : (
            <>
              <Link to="/signin" className="btn btn-outline btn-sm">
                <LogIn size={16} />
                <span>로그인</span>
              </Link>
              <Link to="/signup" className="btn btn-primary btn-sm">
                <UserPlus size={16} />
                <span>회원가입</span>
              </Link>
            </>
          )}
        </div>
      </div>
    </header>
  );
}
