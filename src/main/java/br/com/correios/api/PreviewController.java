package br.com.correios.api;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Expõe explicitamente a página inicial da aplicação para os ambientes de
 * preview, mantendo o conteúdo no recurso estático versionado.
 */
@Controller
public class PreviewController {

    @GetMapping(value = "/", produces = "text/html")
    public Resource index() {
        return new ClassPathResource("static/index.html");
    }
}