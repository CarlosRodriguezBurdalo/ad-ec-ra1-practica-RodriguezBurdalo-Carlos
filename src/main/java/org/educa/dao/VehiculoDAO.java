package org.educa.dao;

import org.educa.entity.VehiculoEntity;

import java.util.List;

public interface VehiculoDAO {
    List<VehiculoEntity> readFile(String fileXml);
}
