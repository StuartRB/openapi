package com.stuart.fnol.repository;

import com.stuart.fnol.model.LossEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public interface LossRepository extends JpaRepository<LossEntity, String> {

}
