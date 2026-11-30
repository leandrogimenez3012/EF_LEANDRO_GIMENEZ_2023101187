package com.proyecto2.servicio;

import com.proyecto2.modelo.Producto;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private List<Producto> lista = new ArrayList<>();

    public List<Producto> obtenerTodos() {
        return lista;
    }

    public Producto guardar(Producto p) {
        lista.add(p);
        return p;
    }
}
