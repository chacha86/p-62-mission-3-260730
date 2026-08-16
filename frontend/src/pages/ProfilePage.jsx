import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { authApi } from '../api/auth';
import { User, Mail, Shield, KeyRound, Check } from 'lucide-react';

export default function ProfilePage() {
  const navigate = useNavigate();
  const { user, loading: authLoading, logout } = useAuth();

  const [passwordData, setPasswordData] = useState({
    oldPassword: '',
    newPassword: '',
    newPasswordConfirm: '',
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  useEffect(() => {
    if (!authLoading && !user) {
      navigate('/signin', { replace: true });
    }
  }, [user, authLoading, navigate]);

  if (authLoading || !user) {
    return (
      <div className="card" style={{ textAlign: 'center', padding: '3rem', color: 'var(--text-muted)' }}>
        로그인 정보를 확인하는 중입니다...
      </div>
    );
  }

  const handlePasswordChange = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    const { oldPassword, newPassword, newPasswordConfirm } = passwordData;

    if (!oldPassword.trim() || !newPassword.trim() || !newPasswordConfirm.trim()) {
      setError('모든 비밀번호 항목을 입력해주세요.');
      return;
    }

    if (newPassword.length < 8 || newPassword.length > 32) {
      setError('새 비밀번호는 8자 이상 32자 이하여야 합니다.');
      return;
    }

    if (newPassword !== newPasswordConfirm) {
      setError('새 비밀번호와 확인이 일치하지 않습니다.');
      return;
    }

    try {
      setLoading(true);
      await authApi.changePassword({
        currentPassword: oldPassword,
        newPassword,
        newPasswordConfirm,
      });
      setSuccess('비밀번호가 성공적으로 변경되었습니다.');
      setPasswordData({ oldPassword: '', newPassword: '', newPasswordConfirm: '' });
    } catch (err) {
      setError(err.message || '비밀번호 변경에 실패했습니다. 현재 비밀번호를 확인해주세요.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: '640px', margin: '0 auto' }}>
      <h1 style={{ fontSize: '1.6rem', fontWeight: 700, marginBottom: '1.5rem', color: 'var(--text-primary)' }}>
        내 프로필
      </h1>

      {/* Profile Overview Card */}
      <div className="card" style={{ marginBottom: '1.5rem' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1.25rem' }}>
          <div style={{
            width: '60px',
            height: '60px',
            borderRadius: '50%',
            backgroundColor: 'var(--brand-primary-light)',
            color: 'var(--brand-primary)',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            fontSize: '1.5rem',
            fontWeight: 700
          }}>
            {user.username ? user.username.charAt(0).toUpperCase() : 'U'}
          </div>

          <div>
            <h2 style={{ fontSize: '1.2rem', fontWeight: 700 }}>{user.username}</h2>
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.35rem', color: 'var(--text-secondary)', fontSize: '0.9rem', marginTop: '0.2rem' }}>
              <Mail size={14} />
              <span>{user.email}</span>
            </div>
          </div>
        </div>
      </div>

      {/* Password Change Card */}
      <div className="card">
        <h3 style={{ fontSize: '1.15rem', fontWeight: 600, marginBottom: '1.25rem', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
          <KeyRound size={18} />
          <span>비밀번호 변경</span>
        </h3>

        {error && <div className="alert alert-danger">{error}</div>}
        {success && <div className="alert alert-success">{success}</div>}

        <form onSubmit={handlePasswordChange}>
          <div className="form-group">
            <label className="form-label">현재 비밀번호</label>
            <input
              type="password"
              className="form-input"
              value={passwordData.oldPassword}
              onChange={(e) => setPasswordData({ ...passwordData, oldPassword: e.target.value })}
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label className="form-label">새 비밀번호</label>
            <input
              type="password"
              className="form-input"
              placeholder="8자 이상 32자 이하"
              value={passwordData.newPassword}
              onChange={(e) => setPasswordData({ ...passwordData, newPassword: e.target.value })}
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label className="form-label">새 비밀번호 확인</label>
            <input
              type="password"
              className="form-input"
              placeholder="새 비밀번호 다시 입력"
              value={passwordData.newPasswordConfirm}
              onChange={(e) => setPasswordData({ ...passwordData, newPasswordConfirm: e.target.value })}
              disabled={loading}
            />
          </div>

          <div style={{ display: 'flex', justifyContent: 'flex-end', marginTop: '1.25rem' }}>
            <button type="submit" className="btn btn-primary" disabled={loading}>
              <Check size={16} />
              <span>{loading ? '변경 중...' : '비밀번호 변경'}</span>
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
