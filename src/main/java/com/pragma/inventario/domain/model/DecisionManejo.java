package com.pragma.inventario.domain.model;

/**
 * Decisión tipada que resume el desenlace del procesamiento de un producto.
 *
 * <p>El uso de este enum evita comparar cadenas libres para decidir si un
 * producto puede persistirse, si debe informarse una condición especial o si la
 * operación fue rechazada. Cada valor tiene un significado estable para la
 * aplicación, la consola y las pruebas.</p>
 */
public enum DecisionManejo {

    /**
     * El producto superó las validaciones y conserva todos sus valores de
     * entrada, por lo que puede continuar hacia la operación solicitada.
     */
    ACEPTADO,

    /**
     * El producto es válido, pero alguno de sus valores fue llevado a una forma
     * canónica, como una categoría recortada y convertida a mayúsculas.
     */
    NORMALIZADO,

    /**
     * El producto es válido, pero su stock es cero; se informa la condición y
     * se actualiza su estado comercial según las reglas del dominio.
     */
    SIN_STOCK,

    /**
     * La lectura, la validación o una regla de unicidad impidió completar la
     * operación. Un producto rechazado nunca debe llegar al repositorio.
     */
    RECHAZADO
}