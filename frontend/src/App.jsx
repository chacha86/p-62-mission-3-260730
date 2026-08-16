import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import Navbar from './components/Navbar';
import QuestionListPage from './pages/QuestionListPage';
import QuestionDetailPage from './pages/QuestionDetailPage';
import QuestionFormPage from './pages/QuestionFormPage';
import LoginPage from './pages/LoginPage';
import SignUpPage from './pages/SignUpPage';
import ProfilePage from './pages/ProfilePage';
import PasswordResetPage from './pages/PasswordResetPage';

export default function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <div className="app-container">
          <Navbar />
          <main className="main-content">
            <Routes>
              <Route path="/" element={<QuestionListPage />} />
              <Route path="/question/:id" element={<QuestionDetailPage />} />
              <Route path="/question/create" element={<QuestionFormPage />} />
              <Route path="/question/edit/:id" element={<QuestionFormPage />} />
              <Route path="/signin" element={<LoginPage />} />
              <Route path="/signup" element={<SignUpPage />} />
              <Route path="/profile" element={<ProfilePage />} />
              <Route path="/password-reset" element={<PasswordResetPage />} />
            </Routes>
          </main>
          <footer style={{
            borderTop: '1px solid var(--border-color)',
            padding: '1.5rem',
            textAlign: 'center',
            fontSize: '0.85rem',
            color: 'var(--text-muted)',
            backgroundColor: 'var(--bg-surface)'
          }}>
            <p>© {new Date().getFullYear()} SBB Community. All rights reserved.</p>
          </footer>
        </div>
      </AuthProvider>
    </BrowserRouter>
  );
}
