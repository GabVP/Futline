import styled from 'styled-components';
import { TeamCrest } from '../../../../components/TeamCrest';


export const RoundContainer = styled.li`
  width: 100%;
  list-style: none;
`;


export const RoundHeader = styled.div`
  width: 100%;
  display: inline-flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.2rem;
  padding: 0.5rem;
  cursor: pointer;
  border-radius: ${(props) => props.isCollapsed ? '15px 15px 0 0' : '15px'};
  background-color: ${(props) => props.theme['gray-100']};


  h3 {
    font-size: 1rem;
    font-weight: 600;
    color: ${(props) => props.theme['gray-600']};
  }
`;


export const MatchesList = styled.ol`
  width: 100%;
  display: ${(props) => props.isCollapsed ? 'flex' : 'none'};
  flex-direction: column;
  gap: 0.2rem;
  list-style: none;
  overflow-x: auto;
`;


export const MatchContainer = styled.li`
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between; /* Distribute space between main blocks */
  padding: 0.5rem 1rem;
  background-color: ${(props) => props.theme['gray-200']};

  @media (max-width: 540px) {
    padding: 0.75rem 0.25rem;
  }

  &:last-child {
    border-radius: 0 0 15px 15px;
  }
`;


export const TeamInfo = styled.div`
  display: flex;
  align-items: center;
  gap: 0.5rem;
  flex: 1;
  min-width: 0;
  justify-content: ${(props) => props.align};

  @media (max-width: 540px) {
    flex-direction: ${(props) => props.align === 'start' ? 'column' : 'column-reverse'};
    text-align: center;
  }
`;


export const Crest = styled(TeamCrest)`
  width: 25px;
  height: 25px;
  flex-shrink: 0;
`;


export const TeamName = styled.span`
  font-size: clamp(0.8rem, 2.5vw, 1rem);
  color: ${(props) => props.theme['blue-700']};
  overflow-wrap: anywhere;
`;


export const ScoreBoardWrap = styled.div`
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 32%;
  text-align: center;
`;


export const ScoreBoard = styled.div`
  line-height: 100%;
  font-weight: 600;
  font-size: 1.5rem;
  color: ${(props) => props.theme['green-300']};


  span {
    font-size: 1.3rem;
    font-weight: 500;
    margin: 0 0.2rem;
    color: ${(props) => props.theme['blue-700']};
  };
`;
