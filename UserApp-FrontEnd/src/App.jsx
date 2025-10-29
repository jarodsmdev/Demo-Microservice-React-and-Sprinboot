import { useState, useEffect } from 'react'


function App() {
  const [users, setUsers] = useState([]);

   useEffect(() => {
    fetch("http://localhost:8080/api/v1/users")
      .then(response => {
        if (!response.ok) {
          throw new Error("Error al obtener los usuarios");
        }
        return response.json();
      })
      .then(data => setUsers(data))
      .catch(error => console.error("Error:", error));
  }, []);

  return (
    <div style={{ padding: "20px" }}>
      <h1>Lista de Usuarios</h1>
      {users.length === 0 ? (
        <p>Cargando usuarios...</p>
      ) : (
        <ul>
          {users.map(user => (
            <li key={user.userId}>
              <strong>ID: {user.userId} {user.username} {user.lastname}</strong> — {user.address}{" "}
              {user.active ? "🟢 Activo" : "🔴 Inactivo"}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
  

export default App
