import { useEffect, useState } from 'react';
import { useMediaQuery } from '../../../../hooks/useMediaQuery';
import { Menu } from '../Menu';
import { Button } from '../../../Button';
import { HeaderContainer, HeaderLimiter, SrOnly } from './styles';
import { List, X } from 'phosphor-react';
import { Link, useLocation } from 'react-router-dom';
import { imagesPath } from '../../../../contexts/EnviromentContext';

export const Header = () => {
	const [menuIsVisible, setMenuIsVisible] = useState(false);
	const location = useLocation();
	const isDesktop = useMediaQuery('(min-width: 768px)');

	const handleMenuIsVisibility = () => {
		setMenuIsVisible((prevState) => !prevState);
	};

	useEffect(() => {
		setMenuIsVisible(false);
	}, [isDesktop, location]);

	return (
		<HeaderContainer>
			<HeaderLimiter>
				<h2 title='Voltar ao início'>
					<Link to='/home'>
						{isDesktop ? (
							'Futline'
						) : (

							<>
								<img
									src={`${imagesPath}/datasoccer-logo.svg`}
									alt="Bola de futebol com detalhes azuis e brancos"
								/>
								<SrOnly>
                  Futline
								</SrOnly>
							</>
						)}
					</Link>
				</h2>
				<nav>
					{isDesktop || (
						<Button
							title={menuIsVisible ? 'Fechar menu' : 'Abrir menu'}
							variantType='icon'
							onClick={handleMenuIsVisibility}>
							{menuIsVisible ? <X size={30} /> : <List size={30} />}
						</Button>
					)}

					<Menu isVisible={isDesktop || menuIsVisible} isDesktop={isDesktop}/>
				</nav>
			</HeaderLimiter>
		</HeaderContainer>
	);
};
