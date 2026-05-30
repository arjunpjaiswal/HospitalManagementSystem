package org.example.hospitalmanagementsystem.service;

import org.example.hospitalmanagementsystem.models.Bill;
import org.example.hospitalmanagementsystem.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private static final Logger logger =
            LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepository billRepository;

    public Page<Bill> getAllBills(int page, int size) {

        logger.info("Fetching all bills");

        try {

            logger.debug("Inside service layer for fetching all bills");

            Pageable pageable = PageRequest.of(page, size);

            Page<Bill> result = billRepository.findAll(pageable);

            logger.info("Successfully fetched all bills");

            return result;

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching all bills: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Bill getBillById(Long id) {

        logger.info("Fetching bill with id: {}", id);

        try {

            Optional<Bill> bill = billRepository.findById(id);

            logger.info("Successfully fetched bill with id: {}", id);

            return bill.orElse(null);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching bill with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Bill createBill(Bill bill) {

        logger.info("Creating new bill");

        try {

            Bill savedBill = billRepository.save(bill);

            logger.info("Bill created successfully");

            logger.debug("Created bill details: {}", bill);

            return bill;

        } catch (Exception e) {

            logger.error(
                    "An error occurred while creating bill: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public void deleteBill(Long id) {

        logger.info("Deleting bill with id: {}", id);

        try {

            billRepository.deleteById(id);

            logger.info("Successfully deleted bill with id: {}", id);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while deleting bill with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );
        }
    }

    public Bill updateBill(Long id, Bill updateBill) {

        logger.info("Updating bill with id: {}", id);

        try {

            Optional<Bill> existingBill = billRepository.findById(id);

            if (existingBill.isPresent()) {

                Bill b = existingBill.get();

                b.setAmount(updateBill.getAmount());
                b.setPatientId(updateBill.getPatientId());
                b.setStatus(updateBill.getStatus());

                billRepository.save(b);

                logger.info("Successfully updated bill with id: {}", id);

                return updateBill;

            } else {

                logger.error("Bill with the ID {} not found ", id);

                return null;
            }

        } catch (Exception e) {

            logger.error(
                    "An error occurred while updating bill with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }
}