import { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [employees, setEmployees] = useState([]);
  const [name, setName] = useState('');
  const [position, setPosition] = useState('');
  const [salary, setSalary] = useState('');
  const [email, setEmail] = useState('');
  const [departmentId, setDepartmentId] = useState('');

  useEffect(() => {
    fetch('http://localhost:8080/employee')
      .then(response => response.json())
      .then(data => setEmployees(data));
  }, []);

  const addEmployee = () => {
    fetch('http://localhost:8080/employee', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        name: name,
        position: position,
        salary: salary,
        email: email,
        department: { id: departmentId }
      })
    })

      .then(response => response.json())
      .then(newEmployee => {
        setEmployees([...employees, newEmployee]);
        setName('');
        setPosition('');
        setSalary('');
        setEmail('');
        setDepartmentId('');
      });
  };
      const deleteEmployee = (id) => {
        fetch(`http://localhost:8080/employee/${id}`, {
          method: 'DELETE'
        })
          .then(() => {
            setEmployees(employees.filter(emp => emp.id !== id));
          });
      };


  return (
    <div className="App">
      <h1>Employee Management System</h1>
      <div className="form-container">
        <h2>Add New Employee</h2>
        <input
          type="text"
          placeholder="Name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />
        <input
          type="text"
          placeholder="Position"
          value={position}
          onChange={(e) => setPosition(e.target.value)}
        />
        <input
          type="number"
          placeholder="Salary"
          value={salary}
          onChange={(e) => setSalary(e.target.value)}
        />
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />
        <input
          type="number"
          placeholder="Department ID"
          value={departmentId}
          onChange={(e) => setDepartmentId(e.target.value)}
        />
        <button onClick={addEmployee}>Add Employee</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>Name</th>
            <th>Position</th>
            <th>Salary</th>
            <th>Email</th>
            <th>Department</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {employees.map(emp => (
            <tr key={emp.id}>
              <td>{emp.name}</td>
              <td>{emp.position}</td>
              <td>{emp.salary}</td>
              <td>{emp.email}</td>
              <td>{emp.department ? emp.department.name : 'N/A'}</td>
              <td><button onClick={() => deleteEmployee(emp.id)}>Delete</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default App;
