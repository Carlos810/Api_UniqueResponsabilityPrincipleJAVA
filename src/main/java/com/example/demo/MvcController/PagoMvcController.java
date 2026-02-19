package com.example.demo.MvcController;

import com.example.demo.model.Factura;
import com.example.demo.model.Pago;
import com.example.demo.service.FacturaService;
import com.example.demo.service.PagoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/web/pagos")
public class PagoMvcController {

    private final PagoService pagoService;
    private final FacturaService facturaService;

    public PagoMvcController(PagoService pagoService,
                             FacturaService facturaService) {
        this.pagoService = pagoService;
        this.facturaService = facturaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pagos", pagoService.findAll());
        return "pagos/list";
    }

    @GetMapping({"/new", "/edit/{id}"})
    public String formulario(@PathVariable(required = false) Long id,
                             Model model) {

        Pago pago = (id != null)
                ? pagoService.findById(id).orElseThrow()
                : new Pago();

        if (pago.getFactura() == null) {
            pago.setFactura(new Factura());
        }

        model.addAttribute("pago", pago);
        model.addAttribute("facturas", facturaService.findAll());
        model.addAttribute("action", id != null ? "edit" : "new");

        return "pagos/form";
    }

    @PostMapping
    public String save(@ModelAttribute Pago pago) {
        pagoService.save(pago);
        return "redirect:/web/pagos";
    }

    @GetMapping("/inactivar/{id}")
    public String inactivar(@PathVariable Long id) {
        pagoService.inactivar(id);
        return "redirect:/web/pagos";
    }

    @GetMapping("/activar/{id}")
    public String activar(@PathVariable Long id) {
        pagoService.activar(id);
        return "redirect:/web/pagos";
    }
    @GetMapping("/{id}")
    public String show(@PathVariable Long id, Model model) {
        Pago pago = pagoService.findById(id).orElseThrow();
        model.addAttribute("pago", pago);
        return "pagos/show";
    }
//    @GetMapping("/activos")
//    public String listarActivos(Model model) {
//        model.addAttribute("facturas",
//                facturaService.findByActivo(1));
//        return "facturas/list";
//    }
//    @GetMapping("/inactivos")
//    public String listarInactivos(Model model) {
//        model.addAttribute("pagos",
//                pagoService.findByActivo(0));
//        return "pagos/list";
//    }
}
