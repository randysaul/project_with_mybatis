package com.project.controllers;

import com.project.entities.Empleado;
import com.project.entities.Proyecto;
import com.project.mappers.EmpleadoMapper;
import com.project.mappers.ProyectoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/proyecto")
public class ProyectoController {

    @Autowired
    ProyectoMapper proyectoMapper;

    @Autowired
    EmpleadoMapper empleadoMapper;

    @GetMapping("/listar")
    public String listarProyectos(Model model){
        List<Proyecto> proyectos = proyectoMapper.obtenerProyectosCompleto();
        model.addAttribute("proyectos", proyectos);
        return "/proyecto/home";
    }

    @GetMapping("/crear")
    public String crearProyecto(Model model){
        Proyecto proyecto = new Proyecto();
        model.addAttribute("proyecto", proyecto);
        return "/proyecto/crear_proyecto";
    }

    @PostMapping("/guardar")
    public String guardarProyecto(@ModelAttribute Proyecto proyecto){
        proyectoMapper.insertarProyecto(proyecto);
        return "redirect:/proyecto/listar";
    }

    @GetMapping("/editar/{id}")
    public String editarProyecto01(@PathVariable int id, Model model){
        Proyecto proyecto = proyectoMapper.obtenerProyectoPorId(id);
        model.addAttribute("proyecto", proyecto);
        return "/proyecto/editar_proyecto";
    }

    @PostMapping("/editar/{id}")
    public String editarProyecto02(@PathVariable int id, @ModelAttribute Proyecto proyecto){
        proyectoMapper.modificarProyecto(proyecto);
        return "redirect:/proyecto/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProyecto(@PathVariable int id){
        proyectoMapper.eliminarProyectoEmpleadoPorProyectoId(id);
        proyectoMapper.eliminarProyecto(id);
        return "redirect:/proyecto/listar";
    }

    @GetMapping("/asignar/{id_proyecto}/empleado/{id_empleado}")
    public String asignarProyectoEmpleado(@PathVariable int id_proyecto, @PathVariable int id_empleado){
        proyectoMapper.asignarEmpleadoAProyecto(id_proyecto, id_empleado);
        return "redirect:/proyecto/consultar/"+ id_proyecto;
    }

    @GetMapping("/desasignar/{id_proyecto}/empleado/{id_empleado}")
    public String desasignarProyectoEmpleado(@PathVariable int id_proyecto, @PathVariable int id_empleado){
        proyectoMapper.designarEmpleadoAProyecto(id_proyecto, id_empleado);
        return "redirect:/proyecto/consultar/"+ id_proyecto;
    }

    @GetMapping("/consultar/{id}")
    public String consultarProyecto(@PathVariable int id, Model model){
        Proyecto proyecto = proyectoMapper.obtenerProyectoPorId(id);
        List<Empleado> empleados_por_proyectoId = empleadoMapper.obtenerEmpleadosPorProyecto(id);
        List<Empleado> empleados_sin_proyectoId = empleadoMapper.obtenerEmpleadosFueraProyecto(id);
        model.addAttribute("proyecto", proyecto);
        model.addAttribute("empleados_dentro_proyecto", empleados_por_proyectoId);
        model.addAttribute("empleados_fuera_proyecto", empleados_sin_proyectoId);
        return "/proyecto/consultar_proyecto";
    }

}
