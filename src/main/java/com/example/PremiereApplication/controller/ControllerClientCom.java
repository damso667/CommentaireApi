package com.example.PremiereApplication.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.PremiereApplication.service.ServiceClientCom;
import com.example.PremiereApplication.model.client;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@CrossOrigin(origins = "http://localhost:4200/client")
@RestController
@RequestMapping(path = "client")
public class ControllerClientCom {
    private ServiceClientCom serviceClientCom;

    public ControllerClientCom(ServiceClientCom serviceClientCom) {
        this.serviceClientCom = serviceClientCom;
    }

    @PostMapping(consumes = "application/json")
    public void postClient(@RequestBody client clien) {
        this.serviceClientCom.PostClient(clien);
    }
    @GetMapping("/{id}")
    public client getClient(@PathVariable Long id) {
        return this.serviceClientCom.getClient(id);

}

   @GetMapping("/all")
   public List<client> getAllClients() {
       return this.serviceClientCom.getAllClients();
   }
   @ResponseStatus(HttpStatus.NO_CONTENT )
   @PutMapping(path = "{id}")
   public void modifier(@PathVariable Long id , @RequestBody client client){
     this.serviceClientCom.Update(id, client);
   }
}
