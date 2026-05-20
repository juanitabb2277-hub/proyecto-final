package org.example;

import org.example.dao.preguntasDAOimpl;
import org.example.dao.preguntasseleccionmultipleDAOimpl;
import org.example.dao.usuariosDAOimpl;
import org.example.model.preguntas;
import org.example.model.preguntasseleccionmultiple;
import org.example.model.usuarios;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        usuariosDAOimpl usuarioDAO = new usuariosDAOimpl();
        preguntasDAOimpl preguntaDAO = new preguntasDAOimpl();
        preguntasseleccionmultipleDAOimpl preguntaSMDAO = new preguntasseleccionmultipleDAOimpl();

        int opcion;

        do {

            System.out.println("\n===== MENÚ =====");
            System.out.println("1. listar usuarios");
            System.out.println("2. actualizar usuario");
            System.out.println("3. eliminar usuario");
            System.out.println("4. ingresar con documento");
            System.out.println("5. salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    List<usuarios> lista = usuarioDAO.listarUsuarios();

                    for (usuarios u : lista) {

                        System.out.println("----------------------------");
                        System.out.println("id: " + u.getId_usuario());
                        System.out.println("nombre: " + u.getNombre());
                        System.out.println("apellido1: " + u.getApellido1());
                        System.out.println("apellido2: " + u.getApellido2());
                        System.out.println("documento: " + u.getDocumento());
                        System.out.println("correo: " + u.getCorreo());
                    }

                    break;

                case 2:

                    usuarios usuarioActualizar = new usuarios();

                    System.out.println("id del usuario:");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();

                    System.out.println("nuevo nombre:");
                    String nombre = sc.nextLine();

                    System.out.println("nuevo apellido1:");
                    String apellido1 = sc.nextLine();

                    System.out.println("nuevo apellido2:");
                    String apellido2 = sc.nextLine();

                    System.out.println("nuevo documento:");
                    String documento = sc.nextLine();

                    System.out.println("nuevo correo:");
                    String correo = sc.nextLine();

                    System.out.println("nueva contraseña:");
                    String contrasea = sc.nextLine();

                    usuarioActualizar.setId_usuario(idActualizar);
                    usuarioActualizar.setNombre(nombre);
                    usuarioActualizar.setApellido1(apellido1);
                    usuarioActualizar.setApellido2(apellido2);
                    usuarioActualizar.setDocumento(documento);
                    usuarioActualizar.setCorreo(correo);
                    usuarioActualizar.setContrasea(contrasea);

                    usuarioDAO.actualizarUsuario(usuarioActualizar);

                    break;

                case 3:

                    System.out.println("id del usuario a eliminar:");
                    int idEliminar = sc.nextInt();

                    usuarioDAO.eliminarUsuario(idEliminar);

                    break;

                case 4:

                    System.out.println("ingrese documento:");
                    String doc = sc.nextLine();

                    usuarios usuarioEncontrado = null;

                    List<usuarios> usuariosLista = usuarioDAO.listarUsuarios();

                    for (usuarios u : usuariosLista) {

                        if (u.getDocumento().equals(doc)) {

                            usuarioEncontrado = u;
                            break;
                        }
                    }

                    if (usuarioEncontrado != null) {

                        System.out.println("bienvenido " + usuarioEncontrado.getNombre());

                        int correctas = 0;
                        int incorrectas = 0;

                        List<preguntas> preguntasLista = preguntaDAO.listarPreguntas();

                        for (preguntas p : preguntasLista) {

                            System.out.println("\n" + p.getPregunta());

                            String respuestaUsuario = sc.nextLine();

                            if (respuestaUsuario.equalsIgnoreCase(p.getRespuesta_correcta())) {

                                System.out.println("correcto");
                                correctas++;

                            } else {

                                System.out.println("incorrecto");
                                System.out.println("justificación: " + p.getJustificacion());
                                incorrectas++;
                            }
                        }

                        List<preguntasseleccionmultiple> preguntasSM = preguntaSMDAO.listarPreguntasSM();

                        for (preguntasseleccionmultiple psm : preguntasSM) {

                            System.out.println("\npregunta selección múltiple");
                            System.out.println("a. " + psm.getOpcion_a());
                            System.out.println("b. " + psm.getOpcion_b());
                            System.out.println("c. " + psm.getOpcion_c());
                            System.out.println("d. " + psm.getOpcion_d());

                            System.out.println("respuesta:");
                            String respuesta = sc.nextLine();

                            if (respuesta.equalsIgnoreCase(psm.getRespuesta_correcta())) {

                                System.out.println("correcto");
                                correctas++;

                            } else {

                                System.out.println("incorrecto");
                                System.out.println("justificación: " + psm.getJustificacion());
                                incorrectas++;
                            }
                        }

                        int total = correctas + incorrectas;

                        double nota = (double) correctas / total * 5.0;

                        System.out.println("\n===== RESULTADOS =====");
                        System.out.println("correctas: " + correctas);
                        System.out.println("incorrectas: " + incorrectas);
                        System.out.println("nota final: " + nota);

                    } else {

                        System.out.println("usuario no encontrado");
                    }

                    break;

                case 5:

                    System.out.println("saliendo...");
                    break;

                default:

                    System.out.println("opción inválida");
            }

        } while (opcion != 5);
    }
}