package ClasesArrays;

import java.util.ArrayList;

public class ejemploArRAYLisT {
    static void main(String[] args) {
        ArrayList<String> pacientes = new ArrayList<>();

        pacientes.add("Nuevo Paciente");
        pacientes.add("Viejo Paciente");

        pacientes.set(1, "Dario");

    }
}
