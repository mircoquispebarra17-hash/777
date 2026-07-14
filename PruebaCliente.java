public class PruebaCliente {

    static class Cliente {

        private String nombre;
        private String apellidoPaterno;
        private String apellidoMaterno;
        private int numeroDeCliente;

        public Cliente() {
            nombre = "";
            apellidoPaterno = "";
            apellidoMaterno = "";
            numeroDeCliente = 0;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setApellidoPaterno(String apellidoPaterno) {
            this.apellidoPaterno = apellidoPaterno;
        }

        public void setApellidoMaterno(String apellidoMaterno) {
            this.apellidoMaterno = apellidoMaterno;
        }

        public void setNumeroDeCliente(int numeroDeCliente) {
            this.numeroDeCliente = numeroDeCliente;
        }

        public void imprimirCampos() {
            System.out.println("Cliente:");
            System.out.println("nombre = " + nombre);
            System.out.println("apellidoPaterno = " + apellidoPaterno);
            System.out.println("apellidoMaterno = " + apellidoMaterno);
            System.out.println("numeroDeCliente = " + numeroDeCliente);
        }
    }

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();

        cliente1.setNombre("Alberto");
        cliente1.setApellidoPaterno("Arenas");
        cliente1.setApellidoMaterno("Aguirre");
        cliente1.setNumeroDeCliente(1001);

        cliente1.imprimirCampos();
    }
}