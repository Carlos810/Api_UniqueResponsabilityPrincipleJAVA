package com.example.demo.MvcController;

import com.example.demo.model.Cliente;
import com.example.demo.model.Telefono;
import com.example.demo.service.ClienteService;
import com.example.demo.service.TelefonoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/web/telefonos")
public class TelefonoMvcController {
    private final TelefonoService _telefonoService;
    private final ClienteService _clienteService;

    public TelefonoMvcController(TelefonoService telefonoService, ClienteService clienteService){
        _telefonoService = telefonoService;
        _clienteService = clienteService;
    }

    //1.Listar todos
    @GetMapping
    public String ListarTelefonos(Model model)
    {
        List<Telefono> telefonos = _telefonoService.findAll();
        model.addAttribute("telefonos",telefonos);
        return "telefonos/list";
    }

    //2.Mostrar formulario de crear/editar
    @GetMapping({"/new","/edit/{id}"})
    public String ShowFormulaioTelefono(@PathVariable(required=false)Long id,Model model)
    {
        Telefono telefono = (id!= null)
                ? _telefonoService.findById(id).orElseThrow( () -> new IllegalArgumentException("ID de telefono invalido: "+id))
                : new Telefono();

        // Inicializar cliente para evitar null
        if (telefono.getCliente() == null) {
            telefono.setCliente(new Cliente());
        }
        model.addAttribute("telefono",telefono);
        model.addAttribute("clientes", _clienteService.findAll());
        model.addAttribute("action",id != null ? "edit":"new");
        return "telefonos/form";
    }

    //3. Procesar Guardar
    @PostMapping
    public String saveTelfono(@ModelAttribute Telefono telefono){
        _telefonoService.save(telefono);
        return "redirect:/web/telefonos";
    }

    //4.Mostrar detalles (opcional, sino se usa la lista de ver detalles)
    @GetMapping("/{id}")
    public String showDetallesTelefono(@PathVariable Long id, Model model){
        Telefono telefono = _telefonoService.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Id de telefono inválido: "+id)
        );

        model.addAttribute("telefono", telefono);
        return "telefonos/details";
    }

    //5.Eliminar
//    @GetMapping("/delete/{id}")
//    public String deleteTelefono(@PathVariable Long id){
//        _telefonoService.deleteById(id);
//        return "redirect:/web/telefonos";
//    }

//    GetMapping("/inactivar/{id}")
//        public String inactivarTelefono( @PathVariable Long id ){
//        _telefonoService.
//                return "redirect:/web/clientes";
//    }

}
