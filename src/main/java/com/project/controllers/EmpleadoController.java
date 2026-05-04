package com.project.controllers;

import com.project.entities.Departamento;
import com.project.entities.Empleado;
import com.project.mappers.DepartamentoMapper;
import com.project.mappers.EmpleadoMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {

    @Autowired
    EmpleadoMapper empleadoMapper;

    @Autowired
    DepartamentoMapper departamentoMapper;

    @GetMapping("/listar")
    public String home(Model model){
        List<Empleado> empleados = empleadoMapper.obtenerEmpleadosCompleto();
        empleados.forEach(empleado ->{
            System.out.println(empleado.getDepartamento().getId());
        });
        model.addAttribute("empleados", empleados);
        return "/empleado/home_empleado";
    }

    @GetMapping("/crear")
    public String crearEmpleado(Model model){
        Empleado empleado = new Empleado();
        List<Departamento> departamentos = departamentoMapper.obtenerDepartamentos();
        model.addAttribute("empleado", empleado);
        model.addAttribute("departamentos",departamentos);
        return "/empleado/crear_empleado";
    }

    @PostMapping("/crear")
    public String crearEmpleado01(@ModelAttribute Empleado empleado){
        empleadoMapper.insertarEmpleado(empleado);
        return "redirect:/empleado/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEmpleado(@PathVariable("id") int id){
        empleadoMapper.eliminarProyectoEmpleadoPorEmpleadoId(id);
        empleadoMapper.eliminarEmpleado(id);
        return "redirect:/empleado/listar";
    }

    @GetMapping("/editar/{id}")
    public String editarEmpleado(@PathVariable("id") int id, Model model){
        Empleado empleado = empleadoMapper.obtenerEmpleado(id);
        List<Departamento> deptos = departamentoMapper.obtenerDepartamentos();
        model.addAttribute("empleado", empleado);
        model.addAttribute("departamentos", deptos);
        return "/empleado/editar";
    }

    @PostMapping("/guardar_cambios")
    public String guardarCambiosEmpleado(@ModelAttribute Empleado empleado){
        empleadoMapper.modificarEmpleado(empleado);
        return "redirect:/empleado/listar";
    }

}
