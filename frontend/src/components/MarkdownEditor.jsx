import React, { useState } from 'react';
import MarkdownViewer from './MarkdownViewer';
import { Edit3, Eye, Code, Bold, Italic, List, Link as LinkIcon } from 'lucide-react';

export default function MarkdownEditor({ value, onChange, placeholder = '마크다운 문법을 지원합니다...' }) {
  const [activeTab, setActiveTab] = useState('write'); // 'write' | 'preview'

  const insertText = (before, after = '') => {
    const textarea = document.getElementById('markdown-textarea');
    if (!textarea) return;

    const start = textarea.selectionStart;
    const end = textarea.selectionEnd;
    const previousText = textarea.value;
    const selectedText = previousText.substring(start, end);

    const replacement = before + (selectedText || '텍스트') + after;
    const newText = previousText.substring(0, start) + replacement + previousText.substring(end);

    onChange(newText);

    setTimeout(() => {
      textarea.focus();
      textarea.setSelectionRange(
        start + before.length,
        start + before.length + (selectedText.length || 3)
      );
    }, 0);
  };

  return (
    <div style={{ border: '1px solid var(--border-color)', borderRadius: 'var(--radius-sm)', overflow: 'hidden' }}>
      <div style={{
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'space-between',
        padding: '0.4rem 0.75rem',
        backgroundColor: 'var(--bg-subtle)',
        borderBottom: '1px solid var(--border-color)'
      }}>
        <div style={{ display: 'flex', gap: '0.25rem' }}>
          <button
            type="button"
            className={`btn btn-sm ${activeTab === 'write' ? 'btn-primary' : 'btn-outline'}`}
            onClick={() => setActiveTab('write')}
          >
            <Edit3 size={14} /> 작성
          </button>
          <button
            type="button"
            className={`btn btn-sm ${activeTab === 'preview' ? 'btn-primary' : 'btn-outline'}`}
            onClick={() => setActiveTab('preview')}
          >
            <Eye size={14} /> 미리보기
          </button>
        </div>

        {activeTab === 'write' && (
          <div style={{ display: 'flex', gap: '0.25rem' }}>
            <button
              type="button"
              className="btn btn-outline btn-sm btn-icon"
              title="굵게"
              onClick={() => insertText('**', '**')}
            >
              <Bold size={14} />
            </button>
            <button
              type="button"
              className="btn btn-outline btn-sm btn-icon"
              title="기울임"
              onClick={() => insertText('*', '*')}
            >
              <Italic size={14} />
            </button>
            <button
              type="button"
              className="btn btn-outline btn-sm btn-icon"
              title="코드 블록"
              onClick={() => insertText('\n```\n', '\n```\n')}
            >
              <Code size={14} />
            </button>
            <button
              type="button"
              className="btn btn-outline btn-sm btn-icon"
              title="목록"
              onClick={() => insertText('\n- ')}
            >
              <List size={14} />
            </button>
            <button
              type="button"
              className="btn btn-outline btn-sm btn-icon"
              title="링크"
              onClick={() => insertText('[', '](https://)')}
            >
              <LinkIcon size={14} />
            </button>
          </div>
        )}
      </div>

      {activeTab === 'write' ? (
        <textarea
          id="markdown-textarea"
          className="form-textarea"
          style={{
            border: 'none',
            borderRadius: 0,
            minHeight: '220px',
            padding: '0.85rem',
            width: '100%',
            outline: 'none',
            boxShadow: 'none'
          }}
          placeholder={placeholder}
          value={value}
          onChange={(e) => onChange(e.target.value)}
        />
      ) : (
        <div style={{ minHeight: '220px', padding: '1rem', backgroundColor: '#ffffff' }}>
          {value ? (
            <MarkdownViewer content={value} />
          ) : (
            <p style={{ color: 'var(--text-muted)', fontSize: '0.9rem' }}>미리 볼 내용이 없습니다.</p>
          )}
        </div>
      )}
    </div>
  );
}
