import React, { useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../store/hooks';
import { fetchMyConferences } from '../store/slices/conferenceSlice';

const MyConferences: React.FC = () => {
  const dispatch = useAppDispatch();
  const { myConferences, loading } = useAppSelector((state) => state.conferences);

  useEffect(() => {
    dispatch(fetchMyConferences());
  }, [dispatch]);

  return (
    <div className="container">
      <div className="page-header">
        <h1>My Conferences</h1>
        <Link to="/conferences/new" className="btn btn-primary">
          Create New Conference
        </Link>
      </div>

      {loading ? (
        <p>Loading...</p>
      ) : myConferences.length === 0 ? (
        <div className="empty-state">
          <p>You haven't created any conferences yet.</p>
          <Link to="/conferences/new" className="btn btn-primary">
            Create Your First Conference
          </Link>
        </div>
      ) : (
        <div className="conference-grid">
          {myConferences.map((conf) => (
            <Link to={`/conferences/${conf.id}`} key={conf.id} className="conference-card">
              <h3>{conf.name}</h3>
              <p>{conf.description}</p>
              <p className="conference-meta">
                📍 {conf.location} | 📅 {conf.startDate} - {conf.endDate}
              </p>
              <span className={`status-badge status-${conf.status.toLowerCase()}`}>{conf.status}</span>
            </Link>
          ))}
        </div>
      )}
    </div>
  );
};

export default MyConferences;
