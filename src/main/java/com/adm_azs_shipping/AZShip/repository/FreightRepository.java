package com.adm_azs_shipping.AZShip.repository;

import com.adm_azs_shipping.AZShip.entity.Freight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FreightRepository extends JpaRepository<Freight, Long> {

    @Query(value = """
            SELECT f.*
            FROM freight f
            JOIN customers c ON f.customer_id = c.id
            WHERE
                JSON_SEARCH(f.dados, 'all', CONCAT('%', :search, '%')) IS NOT NULL
                OR CAST(f.id AS CHAR) LIKE CONCAT('%', :search, '%')
                OR LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%'))
            """,
            countQuery = """
                    SELECT COUNT(*)
                    FROM freight f
                    JOIN customers c ON f.customer_id = c.id
                    WHERE
                        JSON_SEARCH(f.dados, 'all', CONCAT('%', :search, '%')) IS NOT NULL
                        OR CAST(f.id AS CHAR) LIKE CONCAT('%', :search, '%')
                        OR LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%'))
                    """,
            nativeQuery = true)
    Page<Freight> searchGlobal(@Param("search") String search, Pageable pageable);

}
