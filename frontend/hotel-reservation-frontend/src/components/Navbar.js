import "./Navbar.css";

function Navbar() {
  return (
    <nav className="navbar">
      <div className="logo">ALGONIVE</div>

      <ul className="nav-links">
        <li>Dashboard</li>
        <li>Reservations</li>
        <li>Admin Panel</li>
      </ul>

      <div className="profile">Admin</div>
    </nav>
  );
}

export default Navbar;