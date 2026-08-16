import client from './client';

export const answerApi = {
  getAnswers: async (questionId, page = 0, size = 10, sort = 'createdDate,desc') => {
    const response = await client.get(`/api/v1/questions/${questionId}/answers`, {
      params: { page, size, sort },
    });
    return response.data;
  },

  getAnswer: async (answerId) => {
    const response = await client.get(`/api/v1/answers/${answerId}`);
    return response.data;
  },

  createAnswer: async (questionId, content) => {
    const response = await client.post(`/api/v1/questions/${questionId}/answers`, {
      content,
    });
    return response.data;
  },

  updateAnswer: async (answerId, content) => {
    const response = await client.patch(`/api/v1/answers/${answerId}`, {
      content,
    });
    return response.data;
  },

  deleteAnswer: async (answerId) => {
    const response = await client.delete(`/api/v1/answers/${answerId}`);
    return response.data;
  },

  voteAnswer: async (answerId) => {
    const response = await client.post(`/api/v1/answers/${answerId}/vote`);
    return response.data;
  },

  getVoteCount: async (answerId) => {
    const response = await client.get(`/api/v1/answers/${answerId}/vote`);
    return response.data;
  },

  deleteVote: async (answerId) => {
    const response = await client.delete(`/api/v1/answers/${answerId}/vote`);
    return response.data;
  },
};
