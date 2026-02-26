package com.easybytes.accounts.repository;

import com.easybytes.accounts.entity.Accounts;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts,Long>
{
   Optional<Accounts> findByCustomerId(Long customerId);

   @Transactional //It is used to manage database transactions automatically in Spring.
   @Modifying  //@Modifying is used in Spring Data JPA to tell Spring that a query will modify data in the database
   void deleteByCustomerId(Long customerId);
}
