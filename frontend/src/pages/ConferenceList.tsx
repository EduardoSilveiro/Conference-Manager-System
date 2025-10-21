import React, { useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../store/hooks';
import { fetchConferences } from '../store/slices/conferenceSlice';

const ConferenceList: React.FC = () => {
  const dispatch = useAppDispatch();
  const { conferences, loading } = useAppSelector((state) => state.conferences);

  useEffect(() => {
    dispatch(fetchConferences());
  }, [dispatch]);

  return (
    <div className="container">
      <h1>All Conferences</h1>
      {loading ? (
        <p>Loading...</p>
      ) : (
        <div className="conference-grid">
          {conferences.map((conf) => (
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

export default ConferenceList;
