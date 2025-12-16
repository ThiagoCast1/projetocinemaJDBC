package com.thiago.projetocinema.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thiago.projetocinema.model.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

}
