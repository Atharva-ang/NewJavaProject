package main.repository;

import main.model.Loan;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class LoanRepository {
    private Long loanId;


    private final ConcurrentHashMap<Long, Loan> loanMap = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public Loan save(Loan loan){
        if(loan.getId() == null){
            long newId = idCounter.incrementAndGet();
            loan.setId(newId);
        }

        loanMap.put(loan.getId(), loan);
        return loan;
    }

    //in order to find the loan
    public Optional <Loan> findById(Long loanId){
        return Optional.ofNullable(loanMap.get(loanId));
    }

    public List<Loan> findByPatronId(Long patronId){
        return loanMap.values()
                .stream()
                .filter(loan -> loan.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }

    public List<Loan> findAll() {
        return new ArrayList<>(loanMap.values());
    }
}
