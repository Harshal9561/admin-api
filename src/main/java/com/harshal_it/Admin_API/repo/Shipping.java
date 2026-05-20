package com.harshal_it.Admin_API.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Shipping extends JpaRepository<Shipping,Long> {
}
