package com.crm.dao;

import com.crm.models.CustomerBean;
import jakarta.validation.Valid;

public interface IRegisterDao {
	boolean  saveCustomer(com.crm.models.@Valid CustomerBean customerBean);

}
