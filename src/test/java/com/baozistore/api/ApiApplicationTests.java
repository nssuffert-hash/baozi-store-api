package com.baozistore.api;

import com.baozistore.api.model.Cliente;
import com.baozistore.api.model.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ApiApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void produtoContemCamposObrigatoriosDoTrabalho() {
		Produto produto = new Produto();
		BigDecimal preco = new BigDecimal("12.50");

		produto.setNome("Baozi");
		produto.setPreco(preco);
		produto.setEstoque(true);

		assertThat(produto.getNome()).isEqualTo("Baozi");
		assertThat(produto.getPreco()).isEqualTo(preco);
		assertThat(produto.getEstoque()).isTrue();
	}

	@Test
	void clienteContemClienteDesde() {
		Cliente cliente = new Cliente();
		LocalDate clienteDesde = LocalDate.of(2026, 5, 11);

		cliente.setNome("Nicolas123456");
		cliente.setClienteDesde(clienteDesde);

		assertThat(cliente.getNome()).isEqualTo("Nicolas123456");
		assertThat(cliente.getClienteDesde()).isEqualTo(clienteDesde);
	}

}
