package com.sistemalocal.baul_de_los_sentimientos.usuarios.service;


import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.Rol;
import com.sistemalocal.baul_de_los_sentimientos.usuarios.entities.TipoRol;

public interface RolService {

    Rol buscarPorTipoRol(TipoRol tipoRol);

}
