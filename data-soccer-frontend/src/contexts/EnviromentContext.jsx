import { createContext } from 'react';

export const EnviromentContext = createContext({});

export const imagesPath = import.meta.env.VITE_IMAGES_PATH || '/images';

export const EnviromentContextProvider = ({ children }) => {
	return (
		<EnviromentContext.Provider value={{ imagesPath }}>
			{children}
		</EnviromentContext.Provider>
	);
};
