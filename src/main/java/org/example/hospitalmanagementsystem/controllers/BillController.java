package org.example.hospitalmanagementsystem.controllers;

import org.example.hospitalmanagementsystem.models.Bill;
import org.example.hospitalmanagementsystem.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {
    @Autowired
    private BillService billService;
    @GetMapping
    public Page<Bill> getAllBills(@RequestParam(defaultValue = "0")int page,
                                  @RequestParam(defaultValue = "2")int size){
        System.out.println("Fetching all Bills");
        return billService.getAllBills(page,size);
    }
    @PostMapping
    public Bill createBill(@RequestBody Bill bill){
        System.out.println("Creating body");
        return billService.createBill(bill);
    }
    @GetMapping("/{id}")
     public Bill getBillById(@PathVariable Long id){
        System.out.println("Getting bill by Id");
        return billService.getBillById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id){

        System.out.println("Deleting bill");
        billService.deleteBill(id);
    }
    @PutMapping("/{id}")
    public void updateBill(@PathVariable Long id,@RequestBody Bill bill){
billService.updateBill(id,bill);
    }
}
