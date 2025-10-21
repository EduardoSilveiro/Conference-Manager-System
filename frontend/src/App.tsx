import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { Provider } from 'react-redux';
import { store } from './store';
import { useAppSelector } from './store/hooks';
import Navigation from './components/Navigation';
import Login from './pages/Login';
import Register from './pages/Register';
import Home from './pages/Home';
import ConferenceList from './pages/ConferenceList';
import ConferenceDetails from './pages/ConferenceDetails';
import CreateConference from './pages/CreateConference';
import MyConferences from './pages/MyConferences';
import SubmissionList from './pages/SubmissionList';
import CreateSubmission from './pages/CreateSubmission';
import './App.css';

const PrivateRoute: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const isAuthenticated = useAppSelector((state) => state.auth.isAuthenticated);
  return isAuthenticated ? <>{children}</> : <Navigate to="/login" />;
};

function AppContent() {
  return (
    <Router>
      <div className="app">
        <Navigation />
        <main className="main-content">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />
            <Route path="/conferences" element={<ConferenceList />} />
            <Route path="/conferences/:id" element={<ConferenceDetails />} />
            <Route
              path="/conferences/new"
              element={
                <PrivateRoute>
                  <CreateConference />
                </PrivateRoute>
              }
            />
            <Route
              path="/my-conferences"
              element={
                <PrivateRoute>
                  <MyConferences />
                </PrivateRoute>
              }
            />
            <Route
              path="/submissions"
              element={
                <PrivateRoute>
                  <SubmissionList />
                </PrivateRoute>
              }
            />
            <Route
              path="/submissions/new"
              element={
                <PrivateRoute>
                  <CreateSubmission />
                </PrivateRoute>
              }
            />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

function App() {
  return (
    <Provider store={store}>
      <AppContent />
    </Provider>
  );
}

export default App;
