import React from 'react';
import { Link } from 'react-router-dom';
import { useAppSelector, useAppDispatch } from '../store/hooks';
import { logout } from '../store/slices/authSlice';

const Navigation: React.FC = () => {
  const dispatch = useAppDispatch();
  const { isAuthenticated, user } = useAppSelector((state) => state.auth);

  const handleLogout = () => {
    dispatch(logout());
  };

  return (
    <nav className="navigation">
      <div className="nav-container">
        <Link to="/" className="nav-brand">
          Conference Manager
        </Link>
        <div className="nav-links">
          <Link to="/conferences" className="nav-link">
            Conferences
          </Link>
          {isAuthenticated ? (
            <>
              <Link to="/my-conferences" className="nav-link">
                My Conferences
              </Link>
              <Link to="/submissions" className="nav-link">
                My Submissions
              </Link>
              {user?.capabilities.includes('conference:create') && (
                <Link to="/conferences/new" className="nav-link btn-primary">
                  Create Conference
                </Link>
              )}
              <span className="nav-user">Welcome, {user?.username}</span>
              <button onClick={handleLogout} className="nav-link btn-secondary">
                Logout
              </button>
            </>
          ) : (
            <>
              <Link to="/login" className="nav-link">
                Login
              </Link>
              <Link to="/register" className="nav-link btn-primary">
                Register
              </Link>
            </>
          )}
        </div>
      </div>
    </nav>
  );
};

export default Navigation;
