package cz.czechitas.java2webapps.lekce8.service;

import cz.czechitas.java2webapps.lekce8.entity.Osoba;
import cz.czechitas.java2webapps.lekce8.repository.OsobaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OsobaService {

    private OsobaRepository osobaRepository;

    @Autowired
    public OsobaService(OsobaRepository osobaRepository) {
        this.osobaRepository = osobaRepository;
    }

    public Osoba nova()    {
        return new Osoba();
    }

    public Osoba pridat(Osoba osoba)    {
        osoba.setId(null);
        osobaRepository.save(osoba);
        return osoba;
    }

    public Osoba upravit(Osoba osoba)    {
        osobaRepository.save(osoba);
        return osoba;
    }

    public void smazat(long id) {
        osobaRepository.deleteById(id);
    }

    public Osoba detail(long id) {
        return osobaRepository.getById(id);
    }

    public Iterable<Osoba> seznamVsech() {
        return osobaRepository.findAll();
    }
}
