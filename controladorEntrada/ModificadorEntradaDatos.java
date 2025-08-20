package controladorEntrada;

import java.text.Normalizer;

public class ModificadorEntradaDatos {
    private static String normalizarEntradaDatos(String entradaDatos) {
        // Con NFD se separa la letra en cuestión del carácter diacrítico (ejemplo: 'á' pasa a ser 'a' '´')
        String entradaDatosNormalizada = Normalizer.normalize(entradaDatos, Normalizer.Form.NFD);
        // Elimina los caracteres diacríticos (como tildes)
        return entradaDatosNormalizada.replaceAll("\\p{M}", "");
    }
    private static String eliminarEspaciosEntradaDatos(String entradaDatos) {
        // Hacemos que la EntradaDatos solo tenga un espacio para evitar que falle
        String espaciosEliminados = entradaDatos.replaceAll("\\s+", " ");
        return espaciosEliminados;
    }
    public String entradaTextoProcesada(String entradaDatos) {
        // Quitamos a la entrada final de datos los espacios en los extremos, tildes y hacemos todo minúsculas.
        String entradaDatosProcesada = eliminarEspaciosEntradaDatos(normalizarEntradaDatos(entradaDatos.trim().toLowerCase()));
        return entradaDatosProcesada;
    }
    private static String cambiarPuntosPorComas(String entradaDatos) {
        String entradaConComas = entradaDatos.replaceAll("," , ".");
        return entradaConComas;
    }
    private static String reducirEspaciosIntermedios(String entradaDatos){
        // Reducimos los espacios después de la coma a solo uno.
        String entrada = entradaDatos.replaceAll(",\\s+", ",");
        return entrada;
    }
    private static double parseAbsDoubleEntrada(String entradaDatos) {
        // Parseamos la entrada, le cambiamos los puntos por comas y hacemos que siempre sea positivo el double que nos devuelve.
        double entrada = Math.abs(Double.parseDouble(cambiarPuntosPorComas(reducirEspaciosIntermedios(entradaDatos))));
        return entrada;
    }
    public static double entradaNumericaProcesada(String entradaDatos) {
        double entradaNumUE = parseAbsDoubleEntrada(entradaDatos);
        return entradaNumUE;
    }
}