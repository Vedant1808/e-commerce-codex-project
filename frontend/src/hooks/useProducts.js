import { useEffect, useState } from 'react';
import api from '../services/api';

export default function useProducts(search) {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    async function fetchProducts() {
      setLoading(true);
      const { data } = await api.get('/products', { params: { search } });
      setProducts(data.content || []);
      setLoading(false);
    }
    fetchProducts();
  }, [search]);

  return { products, loading };
}
