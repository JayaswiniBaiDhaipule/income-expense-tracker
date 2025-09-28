package com.jayaswini.Expense.Tracker.services.income;

import com.jayaswini.Expense.Tracker.dto.IncomeDTO;
import com.jayaswini.Expense.Tracker.entity.Expense;
import com.jayaswini.Expense.Tracker.entity.Income;
import com.jayaswini.Expense.Tracker.repository.IncomeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IncomeServicesImpl implements IncomeService{

    private final IncomeRepository incomeRepository;

    @PostMapping
    public Income postIncome(IncomeDTO incomeDTO){
        return saveOrUpdateIncome(new Income(),incomeDTO);
    }

    private Income saveOrUpdateIncome(Income income, IncomeDTO incomeDTO){
        income.setTitle(incomeDTO.getTitle());
        income.setCategory(incomeDTO.getCategory());
        income.setDate(incomeDTO.getDate());
        income.setAmount(incomeDTO.getAmount());
        income.setDesciption(incomeDTO.getDesciption());

        return incomeRepository.save(income);
    }

    public List<IncomeDTO> getAllIncome(){
        return incomeRepository.findAll()
                .stream().sorted(Comparator.comparing(Income::getDate).reversed())
                .map(Income ::getIncomeDto)
                .collect(Collectors.toList());
    }

    public Income updateIncome(Long id, IncomeDTO incomeDTO){
        Optional<Income> optionalIncome = incomeRepository.findById(id);

        if (optionalIncome.isPresent()){
            return saveOrUpdateIncome(optionalIncome.get(), incomeDTO );
        }else{
            throw new EntityNotFoundException("Income is not present with id : " + id);
        }
    }

    public Income getIncomeById(Long id){
        Optional<Income> optionalIncome = incomeRepository.findById(id);

        if (optionalIncome.isPresent()){
            return optionalIncome.get();
        }else{
            throw new EntityNotFoundException("Expense is not present with id : "+ id);
        }
    }

    public void deleteIncome(Long id){
        Optional<Income> optionalIncome = incomeRepository.findById(id);

        if (optionalIncome.isPresent()){
            incomeRepository.deleteById(id);
        }else{
            throw new EntityNotFoundException("Income is not present with id : "+ id);
        }
    }
}
