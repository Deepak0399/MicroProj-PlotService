package com.practice.plotservice.controller;

import com.practice.plotservice.dtos.PlotDTO;
import com.practice.plotservice.entity.Plot;
import com.practice.plotservice.payload.ApiResponse;
import com.practice.plotservice.services.PlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/plots")
public class PlotController {

   private final PlotService plotService;

    @PostMapping
    public ResponseEntity<ApiResponse<Plot>> savePlot(@Valid @RequestBody PlotDTO plotDTO) {
        ApiResponse<Plot> plotApiResponse = plotService.savePlot(plotDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(plotApiResponse);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Plot>>>getAllPlots() {
        ApiResponse<List<Plot>> plots = plotService.getAllPlots();
        return ResponseEntity.status(HttpStatus.OK).body(plots);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Plot>> getEmployeeById(@PathVariable String id) {
        ApiResponse<Plot> plot = plotService.getPlot(id);
        return ResponseEntity.status(HttpStatus.OK).body(plot);
    }
}
