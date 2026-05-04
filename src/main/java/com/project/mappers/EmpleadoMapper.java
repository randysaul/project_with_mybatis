package com.project.mappers;

import com.project.entities.Empleado;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmpleadoMapper {

    @Insert("INSERT INTO empleado(nombre_completo, salario, departamento_id) values (#{nombre_completo}, #{salario}, #{departamento.id})")
    public void insertarEmpleado(Empleado empleado);

    @Select("SELECT e.id, e.nombre_completo, e.salario, " +
            "d.id, d.nombre, d.ubicacion, " +
            "p.id, p.nombre " +
            "FROM empleado e LEFT JOIN departamento d ON e.departamento_id = d.id " +
            "LEFT JOIN proyecto_empleado pe ON e.id = pe.empleado_id " +
            "LEFT JOIN proyecto p ON pe.proyecto_id = p.id WHERE e.id = #{id}")
    public Empleado obtenerEmpleado(int id);

    @Select("SELECT e.id, e.nombre_completo, e.salario, d.id, d.nombre as Nombre_Dept, d.ubicacion " +
            "FROM empleado e LEFT JOIN departamento d ON e.departamento_id = d.id" +
            "WHERE d.id = #{id}")
    public List<Empleado> obtenerEmpleadosPorDept(int id);

    @Update("UPDATE empleado SET nombre_completo = #{nombre_completo}, salario = #{salario}, departamento_id = #{departamento.id} WHERE id = #{id}")
    public void modificarEmpleado(Empleado empleado);

    @Delete("DELETE FROM empleado WHERE id= #{id}")
    public void eliminarEmpleado(int id);

    @Select("SELECT e.id, e.nombre_completo, e.salario, d.id, d.nombre, d.ubicacion " +
            "FROM empleado e LEFT JOIN departamento d ON e.departamento_id = d.id " +
            "LEFT JOIN proyecto_empleado pe ON e.id = pe.empleado_id " +
            "WHERE e.id NOT IN (SELECT DISTINCT empleado_id FROM proyecto_empleado WHERE proyecto_id = #{proyectoId})")
    public List<Empleado> obtenerEmpleadosFueraProyecto(int proyectoId);

    @Select("SELECT e.id, e.nombre_completo, e.salario, e.departamento_id FROM empleado e LEFT JOIN departamento d on e.departamento_id=d.id")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "nombre_completo", column = "nombre_completo"),
            @Result(property = "salario", column = "salario"),
            @Result(property = "departamento.id", column = "departamento_id"),
    })
    public List<Empleado> obtenerEmpleadosCompleto();

    @Select("SELECT e.* FROM empleado e LEFT JOIN proyecto_empleado pe ON e.id=pe.empleado_id WHERE pe.proyecto_id = #{proyectoId}")
    public List<Empleado> obtenerEmpleadosPorProyecto(int proyectoId);

    @Delete("DELETE FROM empleado e WHERE e.departamento_id = #{depto}")
    public void eliminarEmpleadosPorDepto(int depto);

    @Delete("DELETE FROM proyecto_empleado pe LEFT JOIN empleado e ON pe.empleado_id = e.id WHERE e.id = #{empleadoId}")
    public void eliminarProyectoEmpleadoPorEmpleadoId(int empleadoId);

}
