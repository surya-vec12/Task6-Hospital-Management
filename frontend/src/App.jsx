import { useEffect, useState } from 'react';
import api from './api';

export default function App() {
  const [tab, setTab] = useState('patients');
  const [patients, setPatients] = useState([]);
  const [doctors, setDoctors] = useState([]);
  const [appointments, setAppointments] = useState([]);
  const [message, setMessage] = useState('');
  const [patient, setPatient] = useState({name:'', age: '', phone:'', email:''});
  const [doctor, setDoctor] = useState({name:'', specialization:''});
  const [booking, setBooking] = useState({patientId:'', doctorId:'', appointmentDate:''});

  async function load() {
    try {
      const [p,d,a] = await Promise.all([api.get('/patients'), api.get('/doctors'), api.get('/appointments')]);
      setPatients(p.data); setDoctors(d.data); setAppointments(a.data); setMessage('');
    } catch { setMessage('Cannot connect to backend. Start Spring Boot on port 8080.'); }
  }
  useEffect(() => { load(); }, []);

  async function addPatient(e) {
    e.preventDefault();
    try { await api.post('/patients', {...patient, age:Number(patient.age)}); setPatient({name:'',age:'',phone:'',email:''}); await load(); setMessage('Patient added.'); }
    catch { setMessage('Could not add patient. Check the fields and backend.'); }
  }
  async function addDoctor(e) {
    e.preventDefault();
    try { await api.post('/doctors', doctor); setDoctor({name:'',specialization:''}); await load(); setMessage('Doctor added.'); }
    catch { setMessage('Could not add doctor.'); }
  }
  async function book(e) {
    e.preventDefault();
    try { await api.post('/appointments', {...booking, patientId:Number(booking.patientId), doctorId:Number(booking.doctorId), appointmentDate:new Date(booking.appointmentDate).toISOString()}); await load(); setMessage('Appointment booked.'); }
    catch { setMessage('Could not book appointment. Check patient, doctor and future date.'); }
  }
  async function removePatient(id) {
    try { await api.delete(`/patients/${id}`); await load(); setMessage('Patient deleted.'); }
    catch { setMessage('Could not delete patient. They may have appointments linked.'); }
  }
  async function updateStatus(id,status) {
    try { await api.put(`/appointments/${id}/status`, {status}); await load(); }
    catch { setMessage('Could not update appointment.'); }
  }

  return <div className="app">
    <header><div><p className="eyebrow">HOSPITAL ADMINISTRATION</p><h1>CarePoint</h1><p>Hospital Management Dashboard</p></div><button onClick={load}>Refresh data</button></header>
    <nav>{['patients','doctors','appointments'].map(x=><button className={tab===x?'active':''} onClick={()=>setTab(x)} key={x}>{x[0].toUpperCase()+x.slice(1)}</button>)}</nav>
    {message && <p className="message">{message}</p>}
    <main>
      {tab==='patients' && <section><h2>Patients</h2><form onSubmit={addPatient} className="form">
        <input placeholder="Patient name" value={patient.name} onChange={e=>setPatient({...patient,name:e.target.value})} required/>
        <input placeholder="Age" type="number" min="0" max="120" value={patient.age} onChange={e=>setPatient({...patient,age:e.target.value})} required/>
        <input placeholder="Phone" value={patient.phone} onChange={e=>setPatient({...patient,phone:e.target.value})} required/>
        <input placeholder="Email" type="email" value={patient.email} onChange={e=>setPatient({...patient,email:e.target.value})}/>
        <button>Add patient</button></form>
        <div className="cards">{patients.map(p=><article key={p.id}><b>{p.name}</b><span>Age: {p.age}</span><span>{p.phone}</span><span>{p.email}</span><button className="danger" onClick={()=>removePatient(p.id)}>Delete</button></article>)}</div>
      </section>}
      {tab==='doctors' && <section><h2>Doctors</h2><form onSubmit={addDoctor} className="form">
        <input placeholder="Doctor name" value={doctor.name} onChange={e=>setDoctor({...doctor,name:e.target.value})} required/>
        <input placeholder="Specialization" value={doctor.specialization} onChange={e=>setDoctor({...doctor,specialization:e.target.value})} required/>
        <button>Add doctor</button></form>
        <div className="cards">{doctors.map(d=><article key={d.id}><b>{d.name}</b><span>{d.specialization}</span></article>)}</div>
      </section>}
      {tab==='appointments' && <section><h2>Appointments</h2><form onSubmit={book} className="form">
        <select value={booking.patientId} onChange={e=>setBooking({...booking,patientId:e.target.value})} required><option value="">Select patient</option>{patients.map(p=><option value={p.id} key={p.id}>{p.name}</option>)}</select>
        <select value={booking.doctorId} onChange={e=>setBooking({...booking,doctorId:e.target.value})} required><option value="">Select doctor</option>{doctors.map(d=><option value={d.id} key={d.id}>{d.name} – {d.specialization}</option>)}</select>
        <input type="datetime-local" value={booking.appointmentDate} onChange={e=>setBooking({...booking,appointmentDate:e.target.value})} required/>
        <button>Book appointment</button></form>
        <div className="cards">{appointments.map(a=><article key={a.id}><b>Appointment #{a.id}</b><span>Patient: {a.patient?.name}</span><span>Doctor: {a.doctor?.name}</span><span>{a.appointmentDate}</span><span>Status: {a.status}</span><select value={a.status} onChange={e=>updateStatus(a.id,e.target.value)}><option>BOOKED</option><option>COMPLETED</option><option>CANCELLED</option></select></article>)}</div>
      </section>}
    </main>
    <footer>CarePoint demo · Use fictional data only</footer>
  </div>;
}
