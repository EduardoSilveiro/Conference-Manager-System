import React from 'react';
import { Link } from 'react-router-dom';
import { useAppSelector } from '../store/hooks';

const Home: React.FC = () => {
  const { isAuthenticated, user } = useAppSelector((state) => state.auth);

  return (
    <div className="home-container">
      <div className="hero">
        <h1>Conference Manager System</h1>
        <p>Manage conferences, submissions, and reviews all in one place</p>
        {!isAuthenticated ? (
          <div className="hero-actions">
            <Link to="/register" className="btn btn-primary btn-lg">
              Get Started
            </Link>
            <Link to="/login" className="btn btn-secondary btn-lg">
              Login
            </Link>
          </div>
        ) : (
          <div className="hero-actions">
            <Link to="/conferences" className="btn btn-primary btn-lg">
              Browse Conferences
            </Link>
            {user?.capabilities.includes('conference:create') && (
              <Link to="/conferences/new" className="btn btn-secondary btn-lg">
                Create Conference
              </Link>
            )}
          </div>
        )}
      </div>

      <div className="features">
        <h2>Features</h2>
        <div className="feature-grid">
          <div className="feature-card">
            <h3>🎯 Conference Management</h3>
            <p>Create and manage conferences with detailed information, dates, and locations</p>
          </div>
          <div className="feature-card">
            <h3>📄 Paper Submissions</h3>
            <p>Submit papers, track status, and manage revisions</p>
          </div>
          <div className="feature-card">
            <h3>👥 Role-Based Access</h3>
            <p>Different capabilities for admins, organizers, reviewers, and authors</p>
          </div>
          <div className="feature-card">
            <h3>🔒 Secure Authentication</h3>
            <p>JWT-based authentication with distributed access control</p>
          </div>
          <div className="feature-card">
            <h3>🖼️ Media Storage</h3>
            <p>Upload conference logos and paper files stored securely</p>
          </div>
          <div className="feature-card">
            <h3>📊 Review System</h3>
            <p>Comprehensive review workflow for paper evaluation</p>
          </div>
        </div>
      </div>

      <div className="info-section">
        <h2>Technology Stack</h2>
        <div className="tech-stack">
          <div className="tech-item">
            <h4>Backend</h4>
            <p>Spring Boot + Kotlin</p>
            <p>Microservices Architecture</p>
            <p>H2 In-Memory Database</p>
            <p>JWT Authentication</p>
          </div>
          <div className="tech-item">
            <h4>Frontend</h4>
            <p>React + TypeScript</p>
            <p>Redux Toolkit</p>
            <p>Vite Build Tool</p>
            <p>OpenAPI Integration</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Home;
