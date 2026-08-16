import React from 'react';
import { ChevronLeft, ChevronRight } from 'lucide-react';

export default function Pagination({ page, totalPages, onPageChange }) {
  if (totalPages <= 1) return null;

  const maxVisiblePages = 5;
  let startPage = Math.max(0, page - Math.floor(maxVisiblePages / 2));
  let endPage = Math.min(totalPages - 1, startPage + maxVisiblePages - 1);

  if (endPage - startPage + 1 < maxVisiblePages) {
    startPage = Math.max(0, endPage - maxVisiblePages + 1);
  }

  const pages = [];
  for (let i = startPage; i <= endPage; i++) {
    pages.push(i);
  }

  return (
    <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'center', gap: '0.35rem', marginTop: '2rem' }}>
      <button
        type="button"
        className="btn btn-outline btn-sm btn-icon"
        disabled={page === 0}
        onClick={() => onPageChange(page - 1)}
        title="이전 페이지"
      >
        <ChevronLeft size={16} />
      </button>

      {pages.map((p) => (
        <button
          key={p}
          type="button"
          className={`btn btn-sm ${p === page ? 'btn-primary' : 'btn-outline'}`}
          style={{ minWidth: '32px' }}
          onClick={() => onPageChange(p)}
        >
          {p + 1}
        </button>
      ))}

      <button
        type="button"
        className="btn btn-outline btn-sm btn-icon"
        disabled={page >= totalPages - 1}
        onClick={() => onPageChange(page + 1)}
        title="다음 페이지"
      >
        <ChevronRight size={16} />
      </button>
    </div>
  );
}
