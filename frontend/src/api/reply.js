import client from './client';

export const questionReplyApi = {
  getReplies: async (questionId, page = 0, size = 50) => {
    const response = await client.get(`/api/v1/questions/${questionId}/reply`, {
      params: { page, size },
    });
    return response.data;
  },

  createParentReply: async (questionId, content) => {
    const response = await client.post(`/api/v1/questions/${questionId}/reply`, {
      content,
    });
    return response.data;
  },

  createChildReply: async (questionId, parentReplyId, content) => {
    const response = await client.post(
      `/api/v1/questions/${questionId}/reply/${parentReplyId}`,
      { content }
    );
    return response.data;
  },

  updateReply: async (questionId, replyId, content) => {
    const response = await client.patch(
      `/api/v1/questions/${questionId}/reply/${replyId}`,
      { content }
    );
    return response.data;
  },

  shallowDeleteReply: async (questionId, replyId) => {
    const response = await client.patch(
      `/api/v1/questions/${questionId}/reply/${replyId}/shallow-delete`
    );
    return response.data;
  },

  deepDeleteReply: async (questionId, replyId) => {
    const response = await client.delete(
      `/api/v1/questions/${questionId}/reply/${replyId}/deep-delete`
    );
    return response.data;
  },
};

export const answerReplyApi = {
  getReplies: async (answerId) => {
    const response = await client.get(`/api/v1/answer/${answerId}/reply`);
    return response.data;
  },

  createParentReply: async (answerId, content) => {
    const response = await client.post(`/api/v1/answer/${answerId}/reply`, {
      content,
    });
    return response.data;
  },

  createChildReply: async (answerId, parentReplyId, content) => {
    const response = await client.post(
      `/api/v1/answer/${answerId}/reply/${parentReplyId}`,
      { content }
    );
    return response.data;
  },

  updateReply: async (answerId, replyId, content) => {
    const response = await client.patch(
      `/api/v1/answer/${answerId}/reply/${replyId}`,
      { content }
    );
    return response.data;
  },

  shallowDeleteReply: async (answerId, replyId) => {
    const response = await client.patch(
      `/api/v1/answer/${answerId}/reply/${replyId}/shallow-delete`
    );
    return response.data;
  },

  deepDeleteReply: async (answerId, replyId) => {
    const response = await client.delete(
      `/api/v1/answer/${answerId}/reply/${replyId}/deep-delete`
    );
    return response.data;
  },
};
