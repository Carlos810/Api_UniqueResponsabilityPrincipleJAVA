package com.example.demo.MvcController;

import com.example.demo.model.Factura;
import com.example.demo.service.ClienteService;
import com.example.demo.service.FacturaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/web/facturas")
public class FacturaMvcController {

    private final FacturaService facturaService;
    private final ClienteService clienteService;

    public FacturaMvcController(FacturaService facturaService,
                                ClienteService clienteService) {
        this.facturaService = facturaService;
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("facturas", facturaService.findAll());
        return "facturas/list";
    }

    @GetMapping({"/new", "/edit/{id}"})
    public String formulario(@PathVariable(required = false) Long id,
                             Model model) {

        Factura factura = (id != null)
                ? facturaService.findById(id).orElseThrow()
                : new Factura();

        model.addAttribute("factura", factura);
        model.addAttribute("clientes", clienteService.findAll());
        model.addAttribute("action", id != null ? "edit" : "new");

        return "facturas/form";
    }

    @PostMapping
    public String save(@ModelAttribute Factura factura) {
        facturaService.save(factura);
        return "redirect:/web/facturas";
    }

    @GetMapping("/inactivar/{id}")
    public String inactivar(@PathVariable Long id) {
        facturaService.inactivar(id);
        return "redirect:/web/facturas";
    }

    @GetMapping("/activar/{id}")
    public String activar(@PathVariable Long id) {
        facturaService.activar(id);
        return "redirect:/web/facturas";
    }
    @GetMapping("/{id}")
    public String show(@PathVariable Long id, Model model) {
        Factura factura = facturaService.findById(id).orElseThrow();
        model.addAttribute("factura", factura);
        return "facturas/show";
    }

}
