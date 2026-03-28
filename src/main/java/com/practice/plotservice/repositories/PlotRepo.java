package com.practice.plotservice.repositories;

import com.practice.plotservice.entity.Plot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlotRepo extends JpaRepository<Plot, String> {
}
