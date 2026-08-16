import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { authApi } from '../api/auth';
import { Mail, Key, ShieldCheck, CheckCircle2 } from 'lucide-react';

export default function PasswordResetPage() {
  const navigate = useNavigate();

  const [step, setStep] = useState(1); // 1: 이메일입력, 2: 인증코드입력, 3: 새비밀번호입력, 4: 완료
  const [email, setEmail] = useState('');
  const [code, setCode] = useState('');
  const [resetToken, setResetToken] = useState('');
  const [newPassword, setNewPassword] = useState('');
  const [newPasswordConfirm, setNewPasswordConfirm] = useState('');

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [info, setInfo] = useState('');

  // 1단계: 인증코드 발송
  const handleSendCode = async (e) => {
    e.preventDefault();
    setError('');
    setInfo('');

    if (!email.trim()) {
      setError('이메일을 입력해주세요.');
      return;
    }

    try {
      setLoading(true);
      await authApi.sendResetCode(email);
      setInfo('입력하신 이메일로 인증 코드가 전송되었습니다.');
      setStep(2);
    } catch (err) {
      setError(err.message || '인증 코드 발송에 실패했습니다. 등록된 이메일인지 확인해주세요.');
    } finally {
      setLoading(false);
    }
  };

  // 2단계: 인증코드 확인
  const handleVerifyCode = async (e) => {
    e.preventDefault();
    setError('');

    if (!code.trim()) {
      setError('인증 코드를 입력해주세요.');
      return;
    }

    try {
      setLoading(true);
      const res = await authApi.verifyResetCode(email, code);
      // res.resetToken or res
      const token = res.resetToken || res;
      setResetToken(token);
      setStep(3);
    } catch (err) {
      setError(err.message || '인증 코드가 올바르지 않거나 만료되었습니다.');
    } finally {
      setLoading(false);
    }
  };

  // 3단계: 새 비밀번호 설정
  const handleResetPassword = async (e) => {
    e.preventDefault();
    setError('');

    if (!newPassword.trim() || !newPasswordConfirm.trim()) {
      setError('새 비밀번호를 모두 입력해주세요.');
      return;
    }

    if (newPassword.length < 8 || newPassword.length > 32) {
      setError('비밀번호는 8자 이상 32자 이하여야 합니다.');
      return;
    }

    if (newPassword !== newPasswordConfirm) {
      setError('비밀번호와 비밀번호 확인이 일치하지 않습니다.');
      return;
    }

    try {
      setLoading(true);
      await authApi.resetPassword({
        email,
        resetToken,
        newPassword,
        newPasswordConfirm,
      });
      setStep(4);
    } catch (err) {
      setError(err.message || '비밀번호 재설정에 실패했습니다.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-wrapper">
      <div className="auth-card">
        <h1 className="auth-title">비밀번호 찾기</h1>
        <p className="auth-subtitle">
          {step === 1 && '가입하신 이메일 주소를 입력하시면 인증 코드를 보내드립니다.'}
          {step === 2 && '이메일로 발송된 6자리 인증 코드를 입력해주세요.'}
          {step === 3 && '새로운 비밀번호를 설정해주세요.'}
          {step === 4 && '비밀번호가 성공적으로 변경되었습니다.'}
        </p>

        {error && <div className="alert alert-danger">{error}</div>}
        {info && <div className="alert alert-success">{info}</div>}

        {/* Step 1: 이메일 입력 */}
        {step === 1 && (
          <form onSubmit={handleSendCode}>
            <div className="form-group">
              <label className="form-label">이메일</label>
              <div style={{ position: 'relative' }}>
                <input
                  type="email"
                  className="form-input"
                  placeholder="example@domain.com"
                  style={{ paddingLeft: '2.2rem' }}
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  disabled={loading}
                />
                <Mail size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
              </div>
            </div>

            <button type="submit" className="btn btn-primary" style={{ width: '100%', padding: '0.75rem' }} disabled={loading}>
              <span>{loading ? '코드 발송 중...' : '인증 코드 받기'}</span>
            </button>
          </form>
        )}

        {/* Step 2: 인증 코드 입력 */}
        {step === 2 && (
          <form onSubmit={handleVerifyCode}>
            <div className="form-group">
              <label className="form-label">인증 코드</label>
              <div style={{ position: 'relative' }}>
                <input
                  type="text"
                  className="form-input"
                  placeholder="이메일로 받은 코드"
                  style={{ paddingLeft: '2.2rem' }}
                  value={code}
                  onChange={(e) => setCode(e.target.value)}
                  disabled={loading}
                />
                <ShieldCheck size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
              </div>
            </div>

            <div style={{ display: 'flex', gap: '0.5rem' }}>
              <button type="button" className="btn btn-outline" style={{ flex: 1 }} onClick={() => setStep(1)}>
                이전
              </button>
              <button type="submit" className="btn btn-primary" style={{ flex: 2 }} disabled={loading}>
                <span>{loading ? '확인 중...' : '인증 확인'}</span>
              </button>
            </div>
          </form>
        )}

        {/* Step 3: 새 비밀번호 설정 */}
        {step === 3 && (
          <form onSubmit={handleResetPassword}>
            <div className="form-group">
              <label className="form-label">새 비밀번호</label>
              <div style={{ position: 'relative' }}>
                <input
                  type="password"
                  className="form-input"
                  placeholder="8~32자 새 비밀번호"
                  style={{ paddingLeft: '2.2rem' }}
                  value={newPassword}
                  onChange={(e) => setNewPassword(e.target.value)}
                  disabled={loading}
                />
                <Key size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
              </div>
            </div>

            <div className="form-group">
              <label className="form-label">새 비밀번호 확인</label>
              <div style={{ position: 'relative' }}>
                <input
                  type="password"
                  className="form-input"
                  placeholder="새 비밀번호 다시 입력"
                  style={{ paddingLeft: '2.2rem' }}
                  value={newPasswordConfirm}
                  onChange={(e) => setNewPasswordConfirm(e.target.value)}
                  disabled={loading}
                />
                <Key size={16} style={{ position: 'absolute', left: '0.75rem', top: '50%', transform: 'translateY(-50%)', color: 'var(--text-muted)' }} />
              </div>
            </div>

            <button type="submit" className="btn btn-primary" style={{ width: '100%', padding: '0.75rem' }} disabled={loading}>
              <span>{loading ? '변경 중...' : '비밀번호 재설정 완료'}</span>
            </button>
          </form>
        )}

        {/* Step 4: 재설정 완료 */}
        {step === 4 && (
          <div style={{ textAlign: 'center', padding: '1rem 0' }}>
            <CheckCircle2 size={48} style={{ color: 'var(--success)', margin: '0 auto 1rem auto' }} />
            <p style={{ marginBottom: '1.5rem', fontWeight: 600 }}>
              비밀번호가 안전하게 재설정되었습니다.<br />새로운 비밀번호로 로그인해주세요.
            </p>
            <Link to="/signin" className="btn btn-primary" style={{ width: '100%', padding: '0.75rem' }}>
              로그인하러 가기
            </Link>
          </div>
        )}

        {step !== 4 && (
          <p style={{ textAlign: 'center', fontSize: '0.85rem', color: 'var(--text-secondary)', marginTop: '1.5rem' }}>
            <Link to="/signin" style={{ color: 'var(--brand-primary)' }}>로그인 화면으로 돌아가기</Link>
          </p>
        )}
      </div>
    </div>
  );
}
