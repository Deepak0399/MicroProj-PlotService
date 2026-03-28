package com.practice.plotservice.services;

import com.practice.plotservice.dtos.PlotDTO;
import com.practice.plotservice.entity.Plot;
import com.practice.plotservice.payload.ApiResponse;

import java.util.List;

public interface PlotService {
    ApiResponse<Plot> savePlot(PlotDTO plotDTO);
    ApiResponse<List<Plot>> getAllPlots();
    ApiResponse<Plot> getPlot(String id);

}
