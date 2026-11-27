package com.dao.factory;

import com.dao.daos.ClienteDaoImpl;
import com.dao.daos.IDao;
import com.dao.daos.VentaDaoImpl;
import com.dao.daos.VideoJuegoDaoImpl;

public class DaoFactory {

    public enum DaoType {
        CLIENTE,
        VENTA,
        VIDEOJUEGO
    }

    public static <T, V> IDao<T, V> getDao(DaoType daoType){
        IDao<T, V> dao = null;

        switch (daoType) {
            case CLIENTE:
                dao = (IDao<T, V>) new ClienteDaoImpl();
                break;

            case VENTA:
                dao = (IDao<T, V>) new VentaDaoImpl();
                break;

            case VIDEOJUEGO:
                dao = (IDao<T, V>) new VideoJuegoDaoImpl();
                break;
        
            default:
                break;
        }
        return dao;
    }
}
