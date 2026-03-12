import { useEffect, useState } from 'react';
import './SearchBar.css';

export default function SearchBar({ onSearch }) {
  const [term, setTerm] = useState('');
  useEffect(() => {
    const id = setTimeout(() => onSearch(term), 400);
    return () => clearTimeout(id);
  }, [term, onSearch]);

  return <input className="search" placeholder="Search products..." value={term} onChange={(e) => setTerm(e.target.value)} />;
}
