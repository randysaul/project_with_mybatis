package com.project.entities;

// Recordemos que no ocupamos la directiva @Entity, debido a que usamos my batis, y ello
/*
    Hace el mapeo, con las dependencias que tenemos en MAVEN, tampoco se requieren
    anotaciones en los atributos o propiedades, a lo mejor solo los Constraints de Thymeleaf
* */

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Proyecto {

    public int id;
    public String nombre;
    public List<Empleado> empleados_asignados;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Empleado> getEmpleados_asignados() {
        return empleados_asignados;
    }

    public void setEmpleados_asignados(List<Empleado> empleados_asignados) {
        this.empleados_asignados = empleados_asignados;
    }
}
