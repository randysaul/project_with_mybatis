package com.project.mappers;

import com.project.entities.Departamento;
import lombok.Data;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartamentoMapper {

    @Insert("INSERT INTO departamento(nombre, ubicacion) values(#{nombre}, #{ubicacion})")
    public void insertarDepartamento(Departamento departamento);

    @Select("SELECT * FROM departamento")
    public List<Departamento> obtenerDepartamentos();

    @Select("SELECT * FROM departamento where id = #{id}")
    public Departamento obtenerDepartamentoPorId(int id);

    @Update("UPDATE departamento SET nombre = #{nombre}, ubicacion = #{ubicacion} WHERE id = #{id}")
    public void modificarDepartamento(Departamento departamento);

    @Delete("DELETE FROM departamento where id = #{id}")
    public void borrarDepartamento(int id);

    @Delete("DELETE FROM proyecto_empleado pe WHERE pe.empleado_id in " +
            "(SELECT e.id FROM empleado e LEFT JOIN departamento d ON e.departamento_id = d.id " +
            "WHERE  d.id = #{depto})")
    public void eliminarProyectoEmpleadoPorDepto(int depto);
}
