package com.harborflow.container.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.harborflow.container.dto.YardSlotDTO;

@FeignClient(name = "YARD-SERVICE")
public interface YardClient {

	 @GetMapping("/yard/empty")
	    YardSlotDTO getEmptySlot();
    
    @PutMapping("/yard/{slotId}/assign")
    YardSlotDTO assignContainer(
            @PathVariable Long slotId,
            @RequestParam Long containerId);
}