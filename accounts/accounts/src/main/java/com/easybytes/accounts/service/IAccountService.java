package com.easybytes.accounts.service;

import com.easybytes.accounts.dto.CustomerDto;

public interface IAccountService {

    void createAccount(CustomerDto customerDto);

   CustomerDto fetchAccount(String mobileNumber);

   boolean updateAccount(CustomerDto customerDyo);

   boolean deleteAccount(String mobileNumber);
}
