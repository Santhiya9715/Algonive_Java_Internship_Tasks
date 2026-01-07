import "./Dashboard.css";

function Dashboard() {
  return (
    <div className="dashboard">
      <h1>Hotel Reservation System</h1>

      <p className="subtitle">
        Manage hotel room bookings efficiently. View rooms, make reservations,
        cancel bookings, and handle customer information with ease.
      </p>

      <div className="card-container">
        <div className="card">
          <h3>View Available Rooms</h3>
          <p>Browse and check available rooms.</p>
          <button>View Rooms</button>
        </div>

        <div className="card">
          <h3>Manage Reservations</h3>
          <p>Book new or cancel existing reservations.</p>
          <button>Manage Reservations</button>
        </div>

        <div className="card">
          <h3>Admin Panel</h3>
          <p>Add or remove rooms, generate reports.</p>
          <button>Go to Admin Panel</button>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
