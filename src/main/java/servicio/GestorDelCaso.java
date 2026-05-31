package servicio;


import modelo.TramiteNotarial;
import java.util.*;
import java.util.stream.Collectors;

public class GestorDelCaso {

    private final List<TramiteNotarial> elementos = new ArrayList<>();
    private final Queue<TramiteNotarial> pendientes = new LinkedList<>();
    private final Deque<TramiteNotarial> historial = new ArrayDeque<>();
    private final Map<String, TramiteNotarial> indicePorCodigo = new HashMap<>();

    public void registrarTramite(TramiteNotarial tramite) {

        if (indicePorCodigo.containsKey(tramite.getNumeroTramite())) {
            throw new IllegalArgumentException("Error: Ya existe un trámite con el número: " + tramite.getNumeroTramite());
        }

        tramite.setEstado("PENDIENTE");

        elementos.add(tramite);
        pendientes.offer(tramite);
        indicePorCodigo.put(tramite.getNumeroTramite(), tramite);
    }



    public void procesarSiguiente() {
        // Principio FIFO: extrae usando poll()
        TramiteNotarial siguiente = pendientes.poll();
        if (siguiente == null) {
            throw new IllegalStateException("Error: No hay trámites pendientes en la cola.");
        }

        siguiente.setEstado("PROCESADO");
        historial.push(siguiente); // Principio LIFO: guarda en la pila usando push()
    }


    public TramiteNotarial verSiguientePendiente() {
        return pendientes.peek(); // Queue: peek()
    }


    public Optional<TramiteNotarial> buscarEnListaPorCliente(String nombreCliente) {
        return elementos.stream()
                .filter(e -> e.getCliente().equalsIgnoreCase(nombreCliente))
                .findFirst(); // Stream: filter() y findFirst()
    }


    public TramiteNotarial buscarPorNumeroRapido(String numeroTramite) {
        return indicePorCodigo.get(numeroTramite); // Map: get() - Eficiencia O(1)
    }


    public List<TramiteNotarial> obtenerTramitesPendientes() {
        return elementos.stream()
                .filter(e -> e.getEstado().equalsIgnoreCase("PENDIENTE"))
                .toList(); // Stream: filter() y toList()
    }


    public List<TramiteNotarial> obtenerOrdenadosPorCliente() {
        return elementos.stream()
                .sorted(Comparator.comparing(TramiteNotarial::getCliente))
                .toList(); // Stream: sorted()
    }


    public Map<String, List<TramiteNotarial>> agruparPorTipo() {
        return elementos.stream()
                .collect(Collectors.groupingBy(TramiteNotarial::getTipoTramite)); // groupingBy()
    }


    public Map<String, Long> generarEstadisticas() {
        return elementos.stream()
                .collect(Collectors.groupingBy(
                        TramiteNotarial::getEstado,
                        Collectors.counting() // Collectors.counting()
                ));
    }


    public void cancelarTramite(String numeroTramite) {
        TramiteNotarial tramite = indicePorCodigo.get(numeroTramite);
        if (tramite == null) {
            throw new IllegalArgumentException("Error: El trámite no existe.");
        }
        if (!tramite.getEstado().equalsIgnoreCase("PENDIENTE")) {
            throw new IllegalStateException("Error: Solo se pueden cancelar trámites PENDIENTES.");
        }

        tramite.setEstado("CANCELADO");


        pendientes.removeIf(e -> e.getNumeroTramite().equals(numeroTramite));


    }


    public void deshacerUltimoProcesamiento() {
        if (historial.isEmpty()) {
            throw new IllegalStateException("Error: El historial está vacío, no hay nada que deshacer.");
        }


        TramiteNotarial ultimoProcesado = historial.pop();
        ultimoProcesado.setEstado("PENDIENTE");


        pendientes.offer(ultimoProcesado);
    }


    public void mostrarReportesBasicos() {
        System.out.println("\n=== REGISTRO GENERAL (LIST) ===");
        elementos.forEach(System.out::println); // List: forEach()

        System.out.println("\n=== VISTA DE MAPA (MAP KEYS & VALUES) ===");
        // Demostración de uso obligatorio de keySet() y values() del documento
        System.out.println("Claves registradas: " + indicePorCodigo.keySet());
        indicePorCodigo.values().forEach(v -> System.out.println("Valor indexado -> " + v));
    }


    public void demostracionMetodosStreamObligatorios() {
        boolean existePendiente = elementos.stream().anyMatch(e -> e.getEstado().equalsIgnoreCase("PENDIENTE"));
        boolean todosTienenCodigo = elementos.stream().allMatch(e -> e.getNumeroTramite() != null && !e.getNumeroTramite().isBlank());
        boolean noHayCancelados = elementos.stream().noneMatch(e -> e.getEstado().equalsIgnoreCase("CANCELADO"));

        System.out.println("\n--- VERIFICACIONES DE CONDICIÓN (STREAM) ---");
        System.out.println("¿Existe al menos un trámite pendiente? (anyMatch): " + existePendiente);
        System.out.println("¿Todos los trámites poseen número? (allMatch): " + todosTienenCodigo);
        System.out.println("¿No hay ningún trámite cancelado? (noneMatch): " + noHayCancelados);


        Map<String, TramiteNotarial> mapaReconstruido = elementos.stream()
                .collect(Collectors.toMap(
                        TramiteNotarial::getNumeroTramite,
                        e -> e,
                        (existente, repetido) -> existente // Manejo de colisión
                ));
        System.out.println("Mapa reconstruido dinámicamente con toMap(). Tamaño: " + mapaReconstruido.size());
    }


    public boolean verificarEstructurasVacias() {
        return elementos.isEmpty() && pendientes.isEmpty() && historial.isEmpty() && indicePorCodigo.isEmpty();
    }


}
