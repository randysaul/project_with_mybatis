package com.project.controllers;

import com.project.entities.Departamento;
import com.project.mappers.DepartamentoMapper;
import com.project.mappers.EmpleadoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/departamento")
public class DepartamentoController {

    @Autowired
    private DepartamentoMapper departamentoMapper;

    @Autowired
    private EmpleadoMapper empleadoMapper;

    @GetMapping("/crear")
    public String crearDepartamento(Model model){
        System.out.println("ok, si entre");
        Departamento dept = new Departamento();
        model.addAttribute("dept", dept);
        return "departamento/crearDept";
    }

    @PostMapping("/crear")
    public String registrarDepartamento(@ModelAttribute Departamento dept){
        System.out.println("ok, 2");
        departamentoMapper.insertarDepartamento(dept);
        return "redirect:/departamento/listar";
    }

    @GetMapping("/listar")
    public String home(Model model){
        List<Departamento> deptos = departamentoMapper.obtenerDepartamentos();
        model.addAttribute("departamentos", deptos);
        return "departamento/home";
    }

    @GetMapping("/editar/{id}")
    public String editarDepartamento(@PathVariable int id, Model model){
        Departamento dept = departamentoMapper.obtenerDepartamentoPorId(id);
        System.out.println(dept.getNombre() + " " + dept.getUbicacion());
        model.addAttribute("dept",dept);
        return "departamento/editar";
    }

    @PostMapping("/editar01")
    public String editarCambiosDept(@ModelAttribute Departamento dept){
        departamentoMapper.modificarDepartamento(dept);
        return "redirect:/departamento/listar";
    }

    @GetMapping("/borrar/{id}")
    public String eliminarDepartamento(@PathVariable int id){
        departamentoMapper.eliminarProyectoEmpleadoPorDepto(id);
        empleadoMapper.eliminarEmpleadosPorDepto(id);
        departamentoMapper.borrarDepartamento(id);
        return "redirect:/departamento/listar";
    }
}
