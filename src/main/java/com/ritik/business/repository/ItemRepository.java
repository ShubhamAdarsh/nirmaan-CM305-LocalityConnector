package com.ritik.business.repository;

import com.ritik.business.models.InventoryItem;
import com.ritik.business.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByBusinessId(Long businessId);
}
