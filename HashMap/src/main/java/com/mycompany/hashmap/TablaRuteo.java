package com.mycompany.hashmap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Tabla de ruteo implementada con HashMap personalizado.
*/
public class TablaRuteo {
    private TablaHash<String, Ruta> tabla;
    private int consultasExitosas;
    private int consultasFallidas;

    public TablaRuteo() {
        this.tabla = new TablaHash<>();
        this.consultasExitosas = 0;
        this.consultasFallidas = 0;
    }

    /*
    Agrega o actualiza una ruta en la tabla
    Aplica logica de menor metrica (mejor ruta)
    */
    public void agregarRuta(Ruta ruta) {
        String clave = ruta.getRedDestino();

        if (tabla.containsKey(clave)) {
            Ruta rutaExistente = tabla.get(clave);
            if (ruta.getMetrica() < rutaExistente.getMetrica()) {
                tabla.put(clave, ruta);
                System.out.println("[UPDATE] Ruta mejorada: " + clave);
            }
        } else {
            tabla.put(clave, ruta);
            System.out.println("[ADD] Nueva ruta: " + clave);
        }
    }

    /*
    Busca la ruta apropiada para una IP destino
    Simplificado: busca por prefijo comun
    */
    public Ruta buscarRuta(String ipDestino) {
        for (String red : obtenerRedesOrdenadas()) {
            if (ipPerteneceARedSimplificado(ipDestino, red)) {
                consultasExitosas++;
                return tabla.get(red);
            }
        }

        if (tabla.containsKey("0.0.0.0/0")) {
            consultasExitosas++;
            return tabla.get("0.0.0.0/0");
        }

        consultasFallidas++;
        return null;
    }

    
    //Elimina una ruta de la tabla
    
    public boolean eliminarRuta(String redDestino) {
        if (tabla.containsKey(redDestino)) {
            tabla.remove(redDestino);
            System.out.println("[DELETE] Ruta eliminada: " + redDestino);
            return true;
        }
        return false;
    }

    
    //Devuelve las redes ordenadas por longitud de prefijo
    
    private List<String> obtenerRedesOrdenadas() {
        List<String> redes = new ArrayList<>();
        for (int i = 0; i < tabla.size(); i++) {
            // En esta version simplificada solo devolvemos las claves
            // En una implementacion real se ordenaria por longitud de prefijo
        }
        redes.addAll(tablaKeys());
        Collections.sort(redes, (a, b) -> b.length() - a.length());
        return redes;
    }

    private List<String> tablaKeys() {
        List<String> keys = new ArrayList<>();
        // Recorremos buckets de la TablaHash
        // En esta version simplificada asumimos que tenemos acceso a las claves
        // Puedes extender TablaHash para devolver un listado de claves
        return keys;
    }

    /*
    Metodo simplificado para verificar si una IP pertenece a una red
    Aqui solo se compara si empieza con el mismo prefijo
    */
    private boolean ipPerteneceARedSimplificado(String ip, String red) {
        return ip.startsWith(red.split("\\.")[0]);
    }

    
    //Imprime estadisticas de la tabla de ruteo
    
    public void imprimirEstadisticas() {
        System.out.println("========================================");
        System.out.println("ESTADISTICAS DE LA TABLA DE RUTEO:");
        System.out.println("- Total de rutas activas: " + tabla.size());
        System.out.println("- Consultas exitosas: " + consultasExitosas);
        System.out.println("- Consultas fallidas: " + consultasFallidas);
        double tasaExito = consultasExitosas + consultasFallidas == 0 ? 0 :
                (consultasExitosas * 100.0) / (consultasExitosas + consultasFallidas);
        System.out.println("- Tasa de exito: " + tasaExito + " %");
        System.out.println("========================================");
    }
    
    
    
}