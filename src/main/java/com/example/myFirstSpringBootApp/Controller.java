package com.example.myFirstSpringBootApp;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/job/")
@Slf4j
public class Controller {


	@Autowired
	ServiceFor serviceFor;
	
	@Autowired
	RepositoryFor repositoryFor;
	
    private static final Logger logger = LoggerFactory.getLogger(Controller.class);
	
	// Get http method simple example. /api/job/byId
	@GetMapping("byId")
	public String getById() {
		return "Hey, hi!!!";
	}

	/*
	 * Get http method with @PathVariable PathVariable is used when the user passes
	 * an input in the API call.
	 * 
	 * Eg: http://localhost:8080/api/job/byName/Mothi {name} = Mothi
	 * 
	 */
	@GetMapping("byName/{name}")
	public String getByName(@PathVariable String name) {
		return "Hi " + name + " as PathVariable ";
	}

	/*
	 * Get http method with @RequestParam
	 * 
	 * @RequestParam is used when the user passes an input in the API call as part
	 * of the query string. If more than one input needs to be passed then "&" symbol
	 * is used. eg: ?id=112&name=Mothi
	 * 
	 * Eg 1: http://localhost:8080/api/job/byIdAsReqParam?id=112 id = 112 Pretty
	 * Straight Forward.
	 * 
	 * Eg 2: http://localhost:8080/api/job/byIdAsReqParam?empId=112 here in the REST
	 * API call, we have used empId as the field name while in the code below we
	 * have used "id" as the parameter. So, the mapping of the field passed in the
	 * URL and the argument passed can be done by mentioning...
	 * 
	 * @RequestParam("fieldName used in the URL") or like this way too
	 * 
	 * @RequestParam(name="fieldName used in the URL")
	 */
	
	@GetMapping("byIdAsReqParam")
	public String getIdReqParam(@RequestParam("empId") int id) {
		return "Hi " + id + " as RequestParam ";
	}
	
	@PostMapping("createDeatilsEntry") //ResponseEntity<Details>
	public ResponseEntity<Details> postIdMethod(@RequestBody Details details) throws RuntimeException {

		details=serviceFor.create(details);
		logger.info("Inside postIdMethod... ");
		try {
		return new ResponseEntity<>(serviceFor.create(details),HttpStatus.CREATED); //201
		}
		catch(RuntimeException e) {
			return new ResponseEntity<>((Details) null, HttpStatus.NOT_IMPLEMENTED); //501
		}
	}
	
	
	@GetMapping("getDetails/{id}")
	public ResponseEntity<Details> getDetails(@PathVariable int id) throws RuntimeException {
		
		logger.info("Id from the user is "+id+" for getDetails Method");
		try {
		return new ResponseEntity<>(serviceFor.getDetailsById(id),HttpStatus.OK); //302 
		}
		catch(RuntimeException e) {
			return new ResponseEntity<>((Details) null, HttpStatus.NOT_FOUND); //404

		}
	}

	@PutMapping("updatePartOfDetails")
	public ResponseEntity<Details> updatePartOfDetails(@RequestBody Details details) throws RuntimeException {
		
		logger.info("updatePartOfDetails ");
		try {
		return new ResponseEntity<>(serviceFor.create(details),HttpStatus.ACCEPTED); //202 
		}
		catch(RuntimeException e) {
			return new ResponseEntity<>((Details) null, HttpStatus.NOT_IMPLEMENTED); //501

		}
	}
	
	@DeleteMapping("deleteDetails")
	public void deleteDetails(@RequestParam("idToDelete") int id) throws RuntimeException {
		
		logger.info("deleteDetails ");
		try {
			serviceFor.deleteById(id); //202 
		}
		catch(RuntimeException e) {
			logger.error("Error while deleting "+e.getMessage());

		}
	}
	
	@GetMapping("getDetails/byPage")
	public ResponseEntity<Page<Details>> getDetailsbyPage(@RequestParam int page,@RequestParam int size) {
		
		logger.info("Giving page vice record for page "+page+" and size "+size);
		try {
		return new ResponseEntity<>(serviceFor.getDetailsByPage(page,size),HttpStatus.OK); //302 
		}
		catch(RuntimeException e) {
			return new ResponseEntity<>((Page<Details>) null, HttpStatus.NOT_FOUND); //404

		}
	}
}
