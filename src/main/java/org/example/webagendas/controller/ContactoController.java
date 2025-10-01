package org.example.webagendas.controller;

import org.example.webagendas.model.Contacto;
import org.example.webagendas.repository.ContactoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contactos")
public class ContactoController {

    private final ContactoRepository contactoRepository;

    public ContactoController(ContactoRepository contactoRepository) {
        this.contactoRepository = contactoRepository;
    }

    @GetMapping
    public List<Contacto> getAllContactos() {
        return contactoRepository.findAll();
    }

    @PostMapping
    public Contacto agregarContacto(@RequestBody Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    @DeleteMapping("/{id}")
    public void eliminarContacto(@PathVariable Integer id) {
        contactoRepository.deleteById(id);
    }
}
