package com.example.myFirstSpringBootApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ServiceFor {

	@Autowired
	RepositoryFor repositoryFor;

	public Details create(Details details) {

		return repositoryFor.save(details);

	}

	public Details getDetailsById(int id) {

		return repositoryFor.getReferenceById(id);

	}
	
	public void deleteById(int id) {

		repositoryFor.deleteById(id);

	}

	public Page<Details> getDetailsByPage(int page, int size) {
		// TODO Auto-generated method stub
		PageRequest pageable = PageRequest.of(page, size);
		return repositoryFor.findAll(pageable);
	}
	
	
	
}
