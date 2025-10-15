package com.biblioteca.gestion.controller;

import com.biblioteca.gestion.entity.LibraryBranch;
import com.biblioteca.gestion.repository.LibraryBranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library-branches")
@CrossOrigin(origins = "http://localhost:4200") // opcional si pruebas desde Postman o navegador
public class LibraryBranchController {

    @Autowired
    private LibraryBranchRepository libraryBranchRepository;

    // Obtener todas las sucursales
    @GetMapping
    public List<LibraryBranch> getAllBranches() {
        return libraryBranchRepository.findAll();
    }

    // Crear una nueva sucursal
    @PostMapping
    public LibraryBranch createBranch(@RequestBody LibraryBranch branch) {
        return libraryBranchRepository.save(branch);
    }

    // Obtener una sucursal por ID
    @GetMapping("/{id}")
    public LibraryBranch getBranchById(@PathVariable Long id) {
        return libraryBranchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada con ID: " + id));
    }

    // Actualizar una sucursal
    @PutMapping("/{id}")
    public LibraryBranch updateBranch(@PathVariable Long id, @RequestBody LibraryBranch branchDetails) {
        LibraryBranch branch = libraryBranchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada con ID: " + id));

        branch.setName(branchDetails.getName());
        branch.setAddress(branchDetails.getAddress());

        return libraryBranchRepository.save(branch);
    }

    // Eliminar una sucursal
    @DeleteMapping("/{id}")
    public void deleteBranch(@PathVariable Long id) {
        libraryBranchRepository.deleteById(id);
    }
}
