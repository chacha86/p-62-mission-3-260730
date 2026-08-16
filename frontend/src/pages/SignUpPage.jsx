import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { authApi } from '../api/auth';
import { UserPlus, User, Mail, Key } from 'lucide-react';

export default function SignUpPage() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    username: '',
    email: '',
    password: '',
    passwordConfirm: '',
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    const { username, email, password, passwordConfirm } = formData;

    if (!username.trim() || !email.trim() || !password.trim() || !passwordConfirm.trim()) {
      setError('모든 필수 항목을 입력해주세요.');
      return;
    }

    if (username.length < 2 || username.length > 16) {
      setError('사용자 이름은 2자 이상 16자 이하여야 합니다.');
      return;
    }

    if (password.length < 8 || password.length > 32) {
      setError('비밀번호는 8자 이상 32자 이하여야 합니다.');
      return;
    }

    if (password !== passwordConfirm) {
      setError('비밀번호와 비밀번호 확인이 일치하지 않습니다.');
      return;
    }

    try {
      setLoading(true);
      await authApi.signUp({
        username,
        email,
        password,
        confirmPassword: passwordConfirm,
      });
      alert('회원가입이 완료되었습니다! 로그인 페이지로 이동합니다.');
      navigate('/signin');
    } catch (err) {
      setError(err.message || '회원가입에 실패했습니다.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-wrapper">
      <div className="auth-card">
        <h1 className="auth-title">회원가입</h1>
        <p className="auth-subtitle">SBB 커뮤니티의 일원이 되어보세요.</p>

        {error && <div className="alert alert-danger">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label className="form-label">사용자 이름</label>
            <div style={{ position: 'relative' }}>
              <input
                type="text"
                name="username"
                className="form-input"
                placeholder="2~16자 닉네임"
                style={{ paddingLeft: '2.2rem' }}
                value={formData.username}
                onChange={handleChange}
                disabled={loading}
              />
              <User size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">이메일</label>
            <div style={{ position: 'relative' }}>
              <input
                type="email"
                name="email"
                className="form-input"
                placeholder="example@domain.com"
                style={{ paddingLeft: '2.2rem' }}
                value={formData.email}
                onChange={handleChange}
                disabled={loading}
              />
              <Mail size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">비밀번호</label>
            <div style={{ position: 'relative' }}>
              <input
                type="password"
                name="password"
                className="form-input"
                placeholder="8~32자 비밀번호"
                style={{ paddingLeft: '2.2rem' }}
                value={formData.password}
                onChange={handleChange}
                disabled={loading}
              />
              <Key size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">비밀번호 확인</label>
            <div style={{ position: 'relative' }}>
              <input
                type="password"
                name="passwordConfirm"
                className="form-input"
                placeholder="비밀번호 다시 입력"
                style={{ paddingLeft: '2.2rem' }}
                value={formData.passwordConfirm}
                onChange={handleChange}
                disabled={loading}
              />
              <Key size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
            </div>
          </div>

          <button
            type="submit"
            className="btn btn-primary"
            style={{ width: '100%', padding: '0.75rem', marginTop: '0.5rem' }}
            disabled={loading}
          >
            <UserPlus size={16} />
            <span>{loading ? '가입 처리 중...' : '회원가입'}</span>
          </button>
        </form>

        <p style={{ textAlign: 'center', fontSize: '0.85rem', color: 'var(--text-secondary)', marginTop: '1.5rem' }}>
          이미 계정이 있으신가요? <Link to="/signin" style={{ color: 'var(--brand-primary)', fontWeight: 600 }}>로그인</Link>
        </p>
      </div>
    </div>
  );
}
