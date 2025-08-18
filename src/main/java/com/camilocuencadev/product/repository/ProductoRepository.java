package com.camilocuencadev.product.repository;

import com.camilocuencadev.product.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
