package pe.edu.upeu.repository;

import pe.edu.upeu.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {
    private static ClienteRepository instace=new ClienteRepository();

    public static ClienteRepository getInstance(){
        if (instace==null){
            instace=new ClienteRepository();

        }
        return instace;
    }
    List<Cliente> clientes=new ArrayList<>();
//create
    public void save(Cliente cliente){
        clientes.add(cliente);
    }
    //report
    public List<Cliente> finall(){
        return clientes;
    }
    //uptade
    public void update(Cliente c,int index){
        clientes.set(index, c);
    }
    //delete
    public void  delete(int index){
        clientes.remove(index);
    }
}
