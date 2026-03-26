package com.negozio.italia.cliente;

import at.favre.lib.crypto.bcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*")
@RequestMapping("/client")
public class ClienteController {

    @Autowired
    private IClienteRepository clienteRepository;

//    @GetMapping("/teste")
//   public String getMethodName() {
//       return "teste";
//   }

    @GetMapping
    public List<ClienteModel> ListCliente (){
        return(List<ClienteModel>) clienteRepository.findAll();

    }

    @PostMapping
    public ResponseEntity<ClienteModel> newUser(@RequestBody ClienteModel cliente){
       ClienteModel newCliente = clienteRepository.save(cliente);

        var passwordHashred = BCrypt.withDefaults()
                .hashToString(12, cliente.getSenha().toCharArray());

        cliente.setSenha(passwordHashred);

        var emailHash = BCrypt.withDefaults()
                .hashToString(12, cliente.getEmailClient().toCharArray());

        cliente.setEmailClient(emailHash);
        var userteste = this.clienteRepository.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(userteste);




    }


    @PutMapping
    public ClienteModel modifyCliente(@RequestBody ClienteModel cliente){
        ClienteModel newCliente = clienteRepository.save(cliente);
        return newCliente;
    }



    @DeleteMapping("/{id}")
    public Optional<ClienteModel> deleteCliente(@PathVariable Integer id){
        Optional<ClienteModel> cliente= clienteRepository.findById(id);
        clienteRepository.deleteById(id);
        return cliente;
    }


}
