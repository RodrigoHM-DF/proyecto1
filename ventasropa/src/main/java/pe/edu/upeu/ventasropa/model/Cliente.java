package pe.edu.upeu.ventasropa.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.ventasropa.enums.Estado;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Cliente {
    private StringProperty dni;
    private StringProperty nombres;
    private StringProperty apellidos;
    private StringProperty telefono;
    private StringProperty email;
    private StringProperty direccion;
    private Estado estado;

    public Cliente(String dni, String nombres, String apellidos, String telefono,
                   String email, String direccion, Estado estado) {
        this.dni = new SimpleStringProperty(dni);
        this.nombres = new SimpleStringProperty(nombres);
        this.apellidos = new SimpleStringProperty(apellidos);
        this.telefono = new SimpleStringProperty(telefono);
        this.email = new SimpleStringProperty(email);
        this.direccion = new SimpleStringProperty(direccion);
        this.estado = estado;
    }

    public String getNombreCompleto() {
        return nombres.getValue() + " " + apellidos.getValue();
    }
}