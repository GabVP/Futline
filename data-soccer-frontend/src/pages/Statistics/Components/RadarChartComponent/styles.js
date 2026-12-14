import styled from 'styled-components';

export const GraphicContainer = styled.div`
  min-width: 0;
  width: 100%;
  padding: 2rem 0;
  border-radius: 15px;
  background-color: ${(props) => props.theme['gray-100']};
  font-size: .8rem;

  .title {
    padding: 0 0.5rem;
    font-size: .7rem;
    text-align: center;
  }

  .graphic-responsive {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(min(100%, 440px), 1fr));
    gap: 2rem;

    .chart {
      min-width: 0;
      display: flex;
      flex-direction: column;
      gap: 1rem;
      font-weight: 400;
    }
  }
`;
