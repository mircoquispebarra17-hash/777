
    // Clase base
    static class Persona {
        private String nombre;
        private String apellidoPaterno;
        private String apellidoMaterno;

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getApellidoPaterno() {
            return apellidoPaterno;
        }

        public void setApellidoPaterno(String apellidoPaterno) {
            this.apellidoPaterno = apellidoPaterno;
        }

        public String getApellidoMaterno() {
            return apellidoMaterno;
        }

        public void setApellidoMaterno(String apellidoMaterno) {
            this.apellidoMaterno = apellidoMaterno;
        }
    }

    // Clase derivada
    static class Cliente extends Persona {
        private int numeroDeCliente;

        public int getNumeroDeCliente() {
            return numeroDeCliente;
        }

        public void setNumeroDeCliente(int numeroDeCliente) {
            this.numeroDeCliente = numeroDeCliente;
        }

        public void imprimirCampos() {
            System.out.println("Cliente:");
            System.out.println("nombre = " + getNombre());
            System.out.println("apellidoPaterno = " + getApellidoPaterno());
            System.out.println("apellidoMaterno = " + getApellidoMaterno());
            System.out.println("numeroDeCliente = " + numeroDeCliente);
        }
    }

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente();

        cliente1.setNombre("Carlos");
        cliente1.setApellidoPaterno("Cadena");
        cliente1.setApellidoMaterno("Castillo");
        cliente1.setNumeroDeCliente(2001);

        cliente1.imprimirCampos();
    }
}