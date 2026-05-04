package com.project.mappers;

import com.project.entities.Proyecto;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProyectoMapper {

    @Insert("INSERT INTO proyecto(nombre) VALUES (#{nombre})")
    public void insertarProyecto(Proyecto proyecto);

    @Select("SELECT DISTINCT p.id, p.nombre FROM proyecto p LEFT JOIN proyecto_empleado pe ON p.id=pe.proyecto_id")
    public List<Proyecto> obtenerProyectosCompleto();

    @Select("SELECT * FROM proyecto WHERE id = #{id}")
    public Proyecto obtenerProyectoPorId(int id);

    @Update("UPDATE proyecto SET nombre= #{nombre} WHERE id = #{id}")
    public void modificarProyecto(Proyecto proyecto);

    @Delete("DELETE FROM proyecto where id = #{id}")
    public void eliminarProyecto(int id);

    @Insert("INSERT INTO proyecto_empleado(proyecto_id, empleado_id) VALUES (#{id_proyecto}, #{id_empleado})")
    public void asignarEmpleadoAProyecto(@Param("id_proyecto") int id_proyecto, @Param("id_empleado") int id_empleado);

    @Delete("DELETE FROM proyecto_empleado WHERE proyecto_id = #{id_proyecto} AND empleado_id= #{id_empleado}")
    public void designarEmpleadoAProyecto(@Param("id_proyecto") int id_proyecto, @Param("id_empleado") int id_empleado);

    @Delete("DELETE FROM proyecto_empleado WHERE proyecto_id = #{proyecto_id}")
    public void eliminarProyectoEmpleadoPorProyectoId(int proyecto_id);

}
