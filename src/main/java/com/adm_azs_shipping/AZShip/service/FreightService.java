package com.adm_azs_shipping.AZShip.service;

import com.adm_azs_shipping.AZShip.dto.FreightResponseDTO;
import com.adm_azs_shipping.AZShip.dto.PageResponseDTO;
import com.adm_azs_shipping.AZShip.entity.Customer;
import com.adm_azs_shipping.AZShip.entity.Freight;
import com.adm_azs_shipping.AZShip.repository.CustomerRepository;
import com.adm_azs_shipping.AZShip.repository.FreightRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Data
public class FreightService {

    @Autowired
    private FreightRepository freightRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Freight register(Freight freight) {

        Long customerId = freight.getCustomer().getId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        freight.setCustomer(customer);

        return freightRepository.save(freight);
    }


    public PageResponseDTO<FreightResponseDTO> search(String search, Pageable pageable) {

        Page<Freight> page =
                (search == null || search.isBlank())
                        ? freightRepository.findAll(pageable)
                        : freightRepository.searchGlobal(search, pageable);

        Page<FreightResponseDTO> dtoPage = page.map(f ->
                new FreightResponseDTO(
                        f.getId(),
                        f.getCustomer().getName(),
                        f.getCustomer().getEmail(),
                        f.getDados(),
                        f.getCreatedAt()
                )
        );

        return new PageResponseDTO<>(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                dtoPage.getTotalElements(),
                dtoPage.getTotalPages()
        );
    }


    public Freight update(Long id, Freight freightUpdate) {
        Freight freight = freightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Freight not found"));

        freight.setDados(freightUpdate.getDados());

        return freightRepository.save(freight);
    }

    public void remove(Long id) {
        freightRepository.deleteById(id);
    }

}
