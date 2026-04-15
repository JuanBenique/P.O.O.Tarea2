package pe.edu.upeu.service;

import pe.edu.upeu.model.Cliente;
import pe.edu.upeu.repository.ClienteRepository;

import java.util.List;

public class ClienteServicelmp extends ClienteRepository implements ClienteService{
    @Override
    public void save(Cliente c) {
        super.save(c);

    }

    @Override
    public List<Cliente> finnAll() {

        return super.finall();
    }

    @Override
    public void uptade(Cliente c, int index) {
        super.update(c, index);

    }

    @Override
    public void delete(int index) {
        super.delete(index);

    }
}
