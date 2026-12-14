import { FooterContainer } from './styles';

export const Footer = ({ textColor, bgColor }) => {
	return (
		<FooterContainer textColor={textColor} bgColor={bgColor}>
      &copy; Futline | 2025
		</FooterContainer>
	);
};
