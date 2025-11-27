package com.hotel.controller;
import com.hotel.model.Item;
import com.hotel.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/items")
public class ItemController {
    @Autowired
    private ItemRepository itemRepository;
    @GetMapping
    public List<Item> getAll(){return itemRepository.findAll();}
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Item add(@RequestBody Item item){return itemRepository.save(item);}
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Item update(@PathVariable Long id,@RequestBody Item it){it.setId(id); return itemRepository.save(it);}
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void delete(@PathVariable Long id){itemRepository.deleteById(id);}
}
