package pe.edu.upeu.ventasropa.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum Talla {
    XS("Extra Small"),
    S("Small"),
    M("Medium"),
    L("Large"),
    XL("Extra Large"),
    XXL("Double Extra Large"),
    UNICA("Talla Única");

    private String descripcion;

    @Override
    public String toString() {
        return this.name() + " - " + descripcion;
    }
}