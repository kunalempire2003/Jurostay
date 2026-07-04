package com.devilprojects.projects.jurostay.repository;

import com.devilprojects.projects.jurostay.entity.Inventory;
import com.devilprojects.projects.jurostay.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
