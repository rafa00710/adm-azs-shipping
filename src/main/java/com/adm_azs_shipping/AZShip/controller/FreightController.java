package com.adm_azs_shipping.AZShip.controller;

import com.adm_azs_shipping.AZShip.dto.FreightResponseDTO;
import com.adm_azs_shipping.AZShip.dto.PageResponseDTO;
import com.adm_azs_shipping.AZShip.entity.Freight;
import com.adm_azs_shipping.AZShip.service.CustomerService;
import com.adm_azs_shipping.AZShip.service.FreightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/freight")
public class FreightController {

    @Autowired
    private FreightService freightService;

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<Freight> register(@RequestBody Freight freight) {
        return ResponseEntity.ok(freightService.register(freight));
    }


    @GetMapping
    public ResponseEntity<PageResponseDTO<FreightResponseDTO>> search(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(freightService.search(search, pageable));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Freight> update(@PathVariable Long id,
                                          @RequestBody Freight freight) {
        return ResponseEntity.ok(freightService.update(id, freight));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Freight> delete(@PathVariable Long id) {
        freightService.remove(id);
        return ResponseEntity.noContent().build();
    }

}
