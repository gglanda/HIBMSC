package archivos;


import jakarta.xml.bind.JAXBException;
import myLib.UserMethods;
import tools.jackson.databind.ObjectMapper;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;

public class LeerYEscribir{




    public static String LeeXMlyEscribeJSON(String result) {

        // 1. Leer XML con Jakarta XML (JAXB)
        UserMethods userMethods = new UserMethods();
        Path p = userMethods.fileToRead("Introduce the path to the file to be read with JAXB: ");
        Usuario newArchivo = new Usuario();
        try {

            //la librería trabaja creando un JAXBContext que es el que utiliza el mapeo de las etiquetas
            JAXBContext jaxbContext = JAXBContext.newInstance(Usuario.class);
            //Para traer a mis clases java la info del xml hago un unmarshall
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            //el unmarshaller nos deja volcar en nuestra variable de clase la del contexto el contenido del xml
            newArchivo = (Usuario) jaxbUnmarshaller.unmarshal(p.toFile());

             userMethods.myPrinter("Data loaded.");
        } catch (JAXBException e) {
            userMethods.myPrinter("The XML File does not match the requirements.");
        }

        // 2. Escribir JSON con Jackson (con formato legible)
        ObjectMapper mapper = JsonMapper.builder().build();

        File salidaJson = new File("src/main/resources/archivo.json");
        mapper.writerWithDefaultPrettyPrinter().writeValue(salidaJson, newArchivo);



        // También lo mostramos por consola
        result = "JSON generado en " + salidaJson.getAbsolutePath() + ":" + (mapper.writerWithDefaultPrettyPrinter().writeValueAsString(newArchivo));


        return result;
    }
}