public class Saludo {
    public String generarSaludo(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return "¡Hola, Invitado!";
        }
        return "¡Hola, " + nombre + "!";
    }

    public String generarSaludo(String nombre, String idioma) {
        String destinatario = (nombre == null || nombre.isEmpty()) ? "Invitado" : nombre;
        String codigo = (idioma == null) ? "es" : idioma.toLowerCase();
        switch (codigo) {
            case "es":
                return "¡Hola, " + destinatario + "!";
            case "en":
                return "Hello, " + destinatario + "!";
            case "fr":
                return "Bonjour, " + destinatario + "!";
            default:
                return "¡Hola, " + destinatario + "!";
        }
    }
}