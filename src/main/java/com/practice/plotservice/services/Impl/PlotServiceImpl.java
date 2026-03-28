package com.practice.plotservice.services.Impl;

import com.practice.plotservice.dtos.PlotDTO;
import com.practice.plotservice.entity.Plot;
import com.practice.plotservice.exception.ResourceNotFoundException;
import com.practice.plotservice.payload.ApiResponse;
import com.practice.plotservice.repositories.PlotRepo;
import com.practice.plotservice.services.PlotService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlotServiceImpl implements PlotService {

    private final PlotRepo plotRepo;
    private final ModelMapper modelMapper;
    @Override
    public ApiResponse<Plot> savePlot(PlotDTO plotDTO) {
        Plot plot = modelMapper.map(plotDTO, Plot.class);
        plot.setId(UUID.randomUUID().toString());
        plot.setDatetime(LocalDateTime.now().toString());

        Plot plotResponse = plotRepo.save(plot);
        return new ApiResponse<>("SUCCESS", "PLOT DATA CREATED",plotResponse);
    }

    @Override
    public ApiResponse<List<Plot>> getAllPlots() {
        List<Plot> plots = plotRepo.findAll();
        if (plots.isEmpty()) {
            return new ApiResponse<>("SUCCESS", "PLOT DATA NOT FOUND", plots);
        }
        return new ApiResponse<>("SUCCESS", "ALL PLOT DATA FETCHED", plots);
    }

    @Override
    public ApiResponse<Plot> getPlot(String id) {
        Plot plot = plotRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("PLOT NOT FOUND WITH ID: " + id));
        return new ApiResponse<>("SUCCESS", "PLOT FETCHED", plot);
    }
}
