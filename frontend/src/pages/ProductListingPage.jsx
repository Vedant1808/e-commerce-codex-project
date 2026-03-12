import { useState } from 'react';
import SearchBar from '../components/SearchBar';
import ProductCard from '../components/ProductCard';
import useProducts from '../hooks/useProducts';

export default function ProductListingPage() {
  const [search, setSearch] = useState('');
  const { products, loading } = useProducts(search);

  return (
    <section>
      <h2>Products</h2>
      <SearchBar onSearch={setSearch} />
      {loading ? <p>Loading...</p> : <div className="grid">{products.map((p) => <ProductCard key={p.id} product={p} />)}</div>}
    </section>
  );
}
