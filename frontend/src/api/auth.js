import client from './client';

export const authApi = {
  // 로그인
  signIn: async (email, password) => {
    const response = await client.post('/api/v1/user/signin', {
      email,
      rawPassword: password,
    });
    return response.data;
  },

  // 회원가입
  signUp: async ({ username, password, rawPassword, confirmPassword, passwordConfirm, email }) => {
    const response = await client.post('/api/v1/user/signup', {
      username,
      rawPassword: rawPassword || password,
      confirmPassword: confirmPassword || passwordConfirm,
      email,
    });
    return response.data;
  },

  // 로그아웃
  signOut: async () => {
    const response = await client.post('/api/v1/user/signout');
    return response.data;
  },

  // 현재 로그인 사용자 정보
  getMe: async () => {
    const response = await client.get('/api/v1/user/me');
    return response.data;
  },

  // 비밀번호 변경
  changePassword: async ({ oldPassword, currentPassword, newPassword, newPasswordConfirm }) => {
    const response = await client.patch('/api/v1/user/password/change', {
      currentPassword: currentPassword || oldPassword,
      newPassword,
      newPasswordConfirm,
    });
    return response.data;
  },

  // 비밀번호 재설정 이메일 인증코드 발송
  sendResetCode: async (email) => {
    // axios.get with data/body
    const response = await client.request({
      url: '/api/v1/user/password/reset',
      method: 'GET',
      data: { email },
    });
    return response.data;
  },

  // 이메일 인증코드 검증
  verifyResetCode: async (email, code) => {
    const response = await client.post('/api/v1/user/password/reset', {
      email,
      code,
    });
    return response.data;
  },

  // 비밀번호 재설정 실행
  resetPassword: async ({ email, resetToken, newPassword, newPasswordConfirm }) => {
    const response = await client.patch('/api/v1/user/password/reset', {
      email,
      resetToken,
      newPassword,
      newPasswordConfirm,
    });
    return response.data;
  },
};
