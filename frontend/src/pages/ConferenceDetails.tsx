import React, { useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../store/hooks';
import { fetchConferenceById } from '../store/slices/conferenceSlice';
import { conferenceApi } from '../services/conferenceService';

const ConferenceDetails: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const dispatch = useAppDispatch();
  const { selectedConference } = useAppSelector((state) => state.conferences);

  useEffect(() => {
    if (id) {
      dispatch(fetchConferenceById(Number(id)));
    }
  }, [id, dispatch]);

  if (!selectedConference) {
    return <div className="container"><p>Loading...</p></div>;
  }

  return (
    <div className="container">
      <div className="conference-details">
        <div className="conference-header">
          {selectedConference.hasLogo && (
            <img
              src={conferenceApi.getLogoUrl(selectedConference.id)}
              alt={selectedConference.name}
              className="conference-logo"
            />
          )}
          <div>
            <h1>{selectedConference.name}</h1>
            <span className={`status-badge status-${selectedConference.status.toLowerCase()}`}>
              {selectedConference.status}
            </span>
          </div>
        </div>

        <div className="conference-info">
          <div className="info-item">
            <strong>Description:</strong>
            <p>{selectedConference.description || 'No description provided'}</p>
          </div>
          <div className="info-item">
            <strong>Location:</strong>
            <p>{selectedConference.location || 'TBA'}</p>
          </div>
          <div className="info-item">
            <strong>Dates:</strong>
            <p>
              {selectedConference.startDate} to {selectedConference.endDate}
            </p>
          </div>
          {selectedConference.website && (
            <div className="info-item">
              <strong>Website:</strong>
              <p>
                <a href={selectedConference.website} target="_blank" rel="noopener noreferrer">
                  {selectedConference.website}
                </a>
              </p>
            </div>
          )}
          <div className="info-item">
            <strong>Organizer:</strong>
            <p>{selectedConference.organizerUsername}</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ConferenceDetails;
