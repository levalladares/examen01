package com.programacion.distribuida.repo;

import com.programacion.distribuida.db.Prestamo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PrestamoRepository implements PanacheRepositoryBase<Prestamo, Integer> {
}
