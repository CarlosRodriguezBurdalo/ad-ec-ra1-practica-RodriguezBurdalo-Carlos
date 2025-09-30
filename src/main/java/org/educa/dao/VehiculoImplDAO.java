package org.educa.dao;

import generated.Vehiculo;
import generated.Vehiculos;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.educa.entity.VehiculoEntity;
import org.educa.event.GestorEventos;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.validation.SchemaFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class VehiculoImplDAO implements VehiculoDAO{
    @Override
    public List<VehiculoEntity> readFile(String fileXml) {
        List<VehiculoEntity> vehiculoEntityList = new ArrayList<>();
        try{
            JAXBContext contextoClientes = JAXBContext.newInstance(Vehiculos.class);
            Unmarshaller unmarshaller = contextoClientes.createUnmarshaller();
            unmarshaller.setSchema(
                    SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(new File("src\\main\\resources\\clientes.xsd")));
            unmarshaller.setEventHandler(new GestorEventos());
            Vehiculos vehiculos = (Vehiculos) unmarshaller.unmarshal(new File(fileXml));

            for(Vehiculo vehiculo : vehiculos.getVehiculo()){
                VehiculoEntity vehiculoEntity = new VehiculoEntity();
                vehiculoEntity.setVehiculo(vehiculo);
                vehiculoEntityList.add(vehiculoEntity);
            }
        } catch (JAXBException | SAXException e) {
            throw new RuntimeException(e);
        }
        return vehiculoEntityList;
    }
}
