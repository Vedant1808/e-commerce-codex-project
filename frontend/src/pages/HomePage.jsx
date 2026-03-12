import { Link } from 'react-router-dom';

export default function HomePage() {
  return (
    <section>
      <h1>Modern Shopping Experience</h1>
      <p>Explore trending products, top deals, and fast delivery.</p>
      <Link to="/products" className="btn">Shop Now</Link>
    </section>
  );
}
