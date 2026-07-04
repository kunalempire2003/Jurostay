package com.devilprojects.projects.jurostay.repository;

import com.devilprojects.projects.jurostay.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

// No need to add @Repository as interface
// already in Jpa repository

public interface HotelRepository  extends JpaRepository<Hotel,Long> {

}
