import modelo.TramiteNotarial;
import servicio.GestorDelCaso;

import java.util.List;
import java.util.Map;
import java.util.Optional;1
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorDelCaso gestor = new GestorDelCaso();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {

            System.out.println("     sistema de gestion Notaria 20 Jhon carlos arrieta profesor e  ingeniero de software  ");

            System.out.println("1. Registrar nuevo tramite ");
            System.out.println("2. Ver siguiente tramite pendiente");
            System.out.println("3. Procesar siguiente trámite ");
            System.out.println("4. Buscar por cliente en lista ");
            System.out.println("5. Buscar rapido por número ");
            System.out.println("6. Filtrar tramites pendientes ");
            System.out.println("7. Mostrar ordenados por cliente ");
            System.out.println("8. Agrupar trámites por tipo ");
            System.out.println("9. Generar estadísticas por estado");
            System.out.println("10. Cancelar un trámite pendiente ");
            System.out.println("11. Deshacer último procesamiento");
            System.out.println("12. Mostrar reportes básicos");
            System.out.println("13. Verificaciones de condición ");
            System.out.println("14. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese número de trámite: ");
                        String num = scanner.nextLine();
                        System.out.print("Ingrese nombre del cliente: ");
                        String cliente = scanner.nextLine();
                        System.out.print("Ingrese tipo de trámite (Escritura/Sucesion/Hipoteca): ");
                        String tipo = scanner.nextLine();
                        System.out.print("Ingrese descripción: ");
                        String desc = scanner.nextLine();

                        TramiteNotarial nuevo = new TramiteNotarial(num, cliente, tipo, desc, "PENDIENTE");
                        gestor.registrarTramite(nuevo);
                        System.out.println("¡Trámite registrado con éxito!");
                        break;

                    case 2:
                        TramiteNotarial sig = gestor.verSiguientePendiente();
                        if (sig != null) {
                            System.out.println("El próximo trámite a procesar es: " + sig);
                        } else {
                            System.out.println("No hay trámites pendientes.");
                        }
                        break;

                    case 3:
                        gestor.procesarSiguiente();
                        System.out.println("¡Trámite procesado correctamente e ingresado al historial!");
                        break;

                    case 4:
                        System.out.print("Ingrese el nombre del cliente a buscar: ");
                        String nomBuscar = scanner.nextLine();
                        Optional<TramiteNotarial> encontradoStream = gestor.buscarEnListaPorCliente(nomBuscar);
                        if (encontradoStream.isPresent()) {
                            System.out.println("Encontrado en Lista: " + encontradoStream.get());
                        } else {
                            System.out.println("No se encontró ningún trámite para ese cliente.");
                        }
                        break;

                    case 5:
                        System.out.print("Ingrese el número de trámite a buscar: ");
                        String numBuscar = scanner.nextLine();
                        TramiteNotarial encMap = gestor.buscarPorNumeroRapido(numBuscar);
                        if (encMap != null) {
                            System.out.println("Encontrado rápidamente en Map: " + encMap);
                        } else {
                            System.out.println("El número de trámite no existe.");
                        }
                        break;

                    case 6:
                        List<TramiteNotarial> pends = gestor.obtenerTramitesPendientes();
                        System.out.println("--- Trámites Pendientes ---");
                        pends.forEach(System.out::println);
                        break;

                    case 7:
                        List<TramiteNotarial> ordenados = gestor.obtenerOrdenadosPorCliente();
                        System.out.println("--- Trámites Ordenados por Cliente ---");
                        ordenados.forEach(System.out::println);
                        break;

                    case 8:
                        Map<String, List<TramiteNotarial>> agrupados = gestor.agruparPorTipo();
                        agrupados.forEach((tipoT, lista) -> {
                            System.out.println("\nTipo: " + tipoT);
                            lista.forEach(t -> System.out.println("  -> " + t));
                        });
                        break;

                    case 9:
                        Map<String, Long> estadisticas = gestor.generarEstadisticas();
                        System.out.println("--- Cantidad de trámites por Estado ---");
                        estadisticas.forEach((estado, total) -> System.out.println(estado + ": " + total));
                        break;

                    case 10:
                        System.out.print("Ingrese el número del trámite pendiente a cancelar: ");
                        String numCanc = scanner.nextLine();
                        gestor.cancelarTramite(numCanc);
                        System.out.println("¡Trámite cancelado con éxito!");
                        break;

                    case 11:
                        gestor.deshacerUltimoProcesamiento();
                        System.out.println("¡Último procesamiento deshecho! El trámite regresó a la cola de espera.");
                        break;

                    case 12:
                        gestor.mostrarReportesBasicos();
                        break;

                    case 13:
                        gestor.demostracionMetodosStreamObligatorios();
                        break;

                    case 14:
                        System.out.println("Saliendo del sistema... ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (opcion != 14);

        scanner.close();gestor.demostracionMetodosStreamObligatorios();
    }
}