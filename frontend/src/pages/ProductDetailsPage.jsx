import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import api from '../services/api';
import { toCurrency } from '../utils/currency';

export default function ProductDetailsPage() {
  const { id } = useParams();
  const [product, setProduct] = useState(null);

  useEffect(() => { api.get(`/products/${id}`).then((res) => setProduct(res.data)); }, [id]);
  if (!product) return <p>Loading details...</p>;

  return (
    <section>
      <h2>{product.name}</h2>
      <p>{product.description}</p>
      <strong>{toCurrency(product.price)}</strong>
      <div><button className="btn">Add to Cart</button> <button className="btn">Buy Now</button></div>
    </section>
  );
}
