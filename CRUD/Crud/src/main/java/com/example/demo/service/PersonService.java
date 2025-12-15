package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;



@Service
public class  PersonService {

    @Autowired
    private PersonRepository personRepository;
    
    public void crearPersona(String nombre, String apellido, int edad) {
        Person p = new Person();
        p.setName(nombre);
        p.setSurname(apellido);
        p.setAge(edad);
        personRepository.save(p);
    }

    public Person buscarPersona(int id) {
        return personRepository.findById(id).orElse(null);
    }

    public void actualizarPersona(int id, String nombre, String apellido, int edad) {
        Person p = personRepository.findById(id).orElse(null);
        if (p != null) {
            p.setName(nombre);
            p.setSurname(apellido);
            p.setAge(edad);
            personRepository.save(p);
        }
    }

    public void eliminarPersona(int id) {
        personRepository.deleteById(id);
    }

    
    public List<Person> listarPersonas() {
        return personRepository.findAll();
    }
}