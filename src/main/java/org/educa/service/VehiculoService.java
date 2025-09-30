package org.educa.service;

import generated.Vehiculo;
import jakarta.xml.bind.JAXBException;
import org.educa.dao.VehiculoDAO;
import org.educa.dao.VehiculoImplDAO;
import org.educa.entity.VehiculoEntity;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;

public class VehiculoService {

    VehiculoDAO vehiculoDAO = new VehiculoImplDAO();

    public List<VehiculoEntity> readFile(String fileXml) throws JAXBException {
        List<VehiculoEntity> vehiculoEntityList = vehiculoDAO.readFile(fileXml);
        for(VehiculoEntity vehiculo : vehiculoEntityList){
            Vehiculo v = vehiculo.getVehiculo();
            BigDecimal precio = v.getPrecio();
            BigDecimal costesDirectos = v.getCostes().getCostesDirectos();
            BigDecimal costesIndirectos = v.getCostes().getCostesIndirectos();
        }

        return null;
    }

    public List<VehiculoEntity> readFile(File file) throws JAXBException {
        //TODO: Implementar
        return null;
    }

    public void exportSummary(String path, String fileXml) throws JAXBException, IOException {
        //TODO: Implementar

    }

    public void exportExcel(String path, String fileXml) throws JAXBException, IOException, ParseException {
        //TODO: Implementar
    }
}
