package pe.edu.upeu.ventasropa.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public enum Categoria {
    CAMISAS("Camisas"),
    PANTALONES("Pantalones"),
    VESTIDOS("Vestidos"),
    ZAPATOS("Zapatos"),
    ACCESORIOS("Accesorios"),
    ROPA_INTERIOR("Ropa Interior"),
    DEPORTIVA("Ropa Deportiva"),
    CASUAL("Ropa Casual"),
    FORMAL("Ropa Formal");

    private String descripcion;

    @Override
    public String toString() {
        return descripcion;
    }
}