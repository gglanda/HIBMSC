package menus;

import dtos.ArtistaDTO;
import entities.Artistas;
import entities.Canciones;
import myLib.UserMethods;
import repositories.ArtistasRepositorio;
import services.ArtistasServices;
import archivos.LeerYEscribir;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);
    private ArtistasServices artistaServices = new ArtistasServices();

    public void muestraMenu() {
        String opcion;
        do {
            System.out.println("Elige una opcion:");
            System.out.println("1. Listar canciones de un artista.");
            System.out.println("2. Modificar artista.");
            System.out.println("3. Insertar artista.");
            System.out.println("4. Borrar artista.");
            System.out.println("5. Leer XMl y escribir JSON");
            System.out.println("0. Salir");
            opcion = this.pideOpcion();
            this.procesaOpcion(opcion);
            if (!salir && !opcion.equals("5")) {
                this.listaArtistas();
            }
        } while (!salir);
    }

    private String pideOpcion() {
        return this.sc.nextLine();
    }

    private void procesaOpcion(String opcion) {
        ArtistasRepositorio artistasRepositorio= new ArtistasRepositorio();
        UserMethods userMethods = new UserMethods();
        switch (opcion) {
            case "0" -> salir = true;
            case "1" -> {
                listaArtistas();
                String nombreArtista= userMethods.requestString("Introduce el nombre del artista: ");
                try {
                    Artistas artista = artistasRepositorio.selectArtistaPorNombre(nombreArtista);
                    if (artista == null) {
                        userMethods.myPrinter("No existe ningun artista con ese nombre.");
                    } else {
                        List<Canciones> canciones =  artistaServices.getCancionesPorArtista(artista);

                        userMethods.myPrinter("Canciones del artista "+ nombreArtista);
                        for(Canciones cancion : canciones ){
                            userMethods.myPrinter(" * "+ cancion.getTitulo());
                        }
                    }

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            case "2" -> {
                Integer idArtista = this.pideIdArtista(userMethods);
                if (idArtista != null) {
                    ArtistaDTO artistaDTO = new ArtistaDTO();
                    artistaDTO.setId_artista(idArtista);
                    artistaDTO.setNombre(userMethods.requestString("Introduce el nuevo nombre del artista: "));
                    artistaDTO.setPais(userMethods.requestString("Introduce el nuevo pais del artista: "));

                    if (artistaServices.updateArtista(artistaDTO)) {
                        userMethods.myPrinter("Artista modificado correctamente.");
                    } else {
                        userMethods.myPrinter("No se ha podido modificar el artista.");
                    }
                }
            }
            case "3" -> {
                ArtistaDTO artistaDTO = new ArtistaDTO();
                artistaDTO.setNombre(userMethods.requestString("Introduce el nombre del artista: "));
                artistaDTO.setPais(userMethods.requestString("Introduce el pais del artista: "));

                if (artistaServices.insertarArtista(artistaDTO)) {
                    userMethods.myPrinter("Artista insertado correctamente.");
                } else {
                    userMethods.myPrinter("No se ha podido insertar el artista.");
                }
            }
            case "4" -> {
                Integer idArtista = this.pideIdArtista(userMethods);
                if (idArtista != null) {
                    String respuesta = userMethods.requestString("Se borraran el artista y todas sus canciones. Continuar? (S/N): ");
                    if (respuesta.equalsIgnoreCase("S")) {
                        ArtistaDTO artistaDTO = new ArtistaDTO();
                        artistaDTO.setId_artista(idArtista);

                        if (artistaServices.borrarArtista(artistaDTO)) {
                            userMethods.myPrinter("Artista borrado correctamente junto con sus canciones.");
                        } else {
                            userMethods.myPrinter("No se ha podido borrar el artista.");
                        }
                    } else {
                        userMethods.myPrinter("Operacion cancelada.");
                    }
                }
            }
            case "5"->{
                String resultado="";
                userMethods.myPrinter(LeerYEscribir.LeeXMlyEscribeJSON (resultado));

            }
            default -> System.out.println("Opción incorrecta");
        }
    }

    private void listaArtistas() {
        UserMethods userMethods = new UserMethods();
        try {
            List<String> artistas = artistaServices.codArtistas();
            userMethods.myPrinter("Artistas:");
            if (artistas.isEmpty()) {
                userMethods.myPrinter("No hay artistas.");
            } else {
                for (String artista : artistas) {
                    userMethods.myPrinter(artista);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Integer pideIdArtista(UserMethods userMethods) {
        try {
            List<String> artistas = artistaServices.codArtistas();
            if (artistas.isEmpty()) {
                userMethods.myPrinter("No hay artistas disponibles.");
                return null;
            }

            userMethods.myPrinter("Selecciona uno de los siguientes artistas: ");
            for (String artista : artistas) {
                userMethods.myPrinter(artista);
            }

            Integer idArtista = null;
            while (idArtista == null) {
                String idTexto = userMethods.requestString("Introduce el id del artista: ");
                try {
                    Integer id = Integer.valueOf(idTexto);
                    if (artistaServices.selectArtistaPorId(id) == null) {
                        userMethods.myPrinter("No existe un artista con ese id.");
                    } else {
                        idArtista = id;
                    }
                } catch (NumberFormatException e) {
                    userMethods.myPrinter("El id debe ser un numero.");
                }
            }
            return idArtista;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
