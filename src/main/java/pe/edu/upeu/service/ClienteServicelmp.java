package pe.edu.upeu.service;

import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.repository.ClienteRepository;

import java.util.List;

public class ClienteServicelmp implements ClienteService{
    ClienteRepository cr=ClienteRepository.getInstance();
    private static  ClienteService instance=new ClienteServicelmp();

    public static ClienteService getInstance(){
        if (instance==null){
            instance=new ClienteServicelmp();
        }
        return instance;



    }

    @Override
    public void save(Cliente c) {

    }

    @Override
    public List<Cliente> finnAll() {
        if (cr.finall().isEmpty());
            return cr.finall();
    }

    @Override
    public void uptade(Cliente c, int index) {
        cr.update(c, index);

    }

    @Override
    public void delete(int index) {
        cr.delete(index);

    }
}
