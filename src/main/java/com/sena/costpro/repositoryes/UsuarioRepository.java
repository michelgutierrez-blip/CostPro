package com.sena.costpro.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean exisexistsByTipoDocAndNumDoc(TipoDocumento tipoDocumento, String numDoc);
}
