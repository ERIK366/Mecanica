-- --------------------------------------------------------
-- Servidor:                     127.0.0.1
-- Versão do servidor:           10.4.32-MariaDB - mariadb.org binary distribution
-- OS do Servidor:               Win64
-- HeidiSQL Versão:              12.20.0.7320
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Copiando estrutura do banco de dados para railway
USE `railway`;

-- Copiando estrutura para procedure railway.proc_alteraAgendamento
DROP PROCEDURE IF EXISTS `proc_alteraAgendamento`;
DELIMITER //
CREATE PROCEDURE `proc_alteraAgendamento`(
	IN `codAlterar` INT,
	IN `status1` VARCHAR(300),
	IN `obs` VARCHAR(300)
)
BEGIN
	SELECT COUNT(*) INTO @existe FROM tbl_agendamento
	WHERE codAgendamento = codAlterar;
 
	if (@existe)
		then 	UPDATE tbl_agendamento SET STATUS = status1, observacoesAgendamento = obs
		WHERE codAgendamento = codAlterar;
	else
		SELECT ("Esse código de agendamento não existe!") AS ERRO;
	END if;
	SELECT * FROM tbl_agendamento;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraCargo
DROP PROCEDURE IF EXISTS `proc_alteraCargo`;
DELIMITER //
CREATE PROCEDURE `proc_alteraCargo`(
    IN codAlterar INT,
    IN descricaoAlterar VARCHAR(300)
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_cargo
    WHERE codCargo = codAlterar;

    if (@existe)
        then     UPDATE tbl_cargo SET descricaoCargo = descricaoAlterar
                WHERE codCargo = codAlterar;
        else
                SELECT ("Esse código de cargo não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_cargo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraCliente
DROP PROCEDURE IF EXISTS `proc_alteraCliente`;
DELIMITER //
CREATE PROCEDURE `proc_alteraCliente`(
	IN `codAlterar` INT,
	IN `enderecoClienteAlterar` VARCHAR(300),
	IN `emailClienteAlterar` VARCHAR(1500),
	IN `bairroClienteAlterar` VARCHAR(150),
	IN `cidadeClienteAlterar` VARCHAR(150),
	IN `cepAlterar` VARCHAR(50),
	IN `ufAlterar` CHAR(2)
)
BEGIN
	SELECT COUNT(*) INTO @existe FROM tbl_cliente
	WHERE codCliente = codAlterar;
 
	if (@existe)
		then 	UPDATE tbl_cliente SET enderecoCliente = enderecoClienteAlterar, emailCliente = emailClienteAlterar,
		bairroCliente = bairroClienteAlterar, cidadeCliente = cidadeClienteAlterar,  cep = cepAlterar,
		uf = ufAlterar
		WHERE codCliente = codAlterar;
	else
		SELECT ("Esse código de cliente não existe!") AS ERRO;
	END if;
	SELECT * FROM tbl_cliente;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraFuncionario
DROP PROCEDURE IF EXISTS `proc_alteraFuncionario`;
DELIMITER //
CREATE PROCEDURE `proc_alteraFuncionario`(
    IN codAlterar INT,
    IN emailAlterar VARCHAR(300),
    IN bairroAlterar VARCHAR(150),
    IN cidadeAlterar VARCHAR(150),
    IN enderecoAlterar VARCHAR(300),
    IN dataDemissaoAlterar DATE,
    IN salarioAlterar FLOAT
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_funcionario
    WHERE codFuncionario = codAlterar;

    if (@existe)
        then     UPDATE tbl_funcionario SET emailFuncionario = emailAlterar, bairroFuncionario = bairroAlterar,
                cidade = cidadeAlterar, enderecoFuncionario = enderecoAlterar, data_Demissao = dataDemissaoAlterar,
                salario_Atual = salarioAlterar
                WHERE codFuncionario = codAlterar;
        else
                SELECT ("Esse código de funcionario não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_funcionario;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraOficina
DROP PROCEDURE IF EXISTS `proc_alteraOficina`;
DELIMITER //
CREATE PROCEDURE `proc_alteraOficina`(
    IN codAlterar INT,
    IN cnpjAlterar VARCHAR(30),
    IN telefoneOficinaAlterar VARCHAR(50),
    IN emailOficinaAlterar VARCHAR(150),
    IN data_fundacaoAlterar DATE
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_oficina
    WHERE codOficina = codAlterar;

    if (@existe)
        then     UPDATE tbl_oficina SET cnpj = cnpjAlterar, telefoneOficina = telefoneOficinaAlterar, emailOficina = emailOficinaAlterar, data_fundacao = data_fundacaoAlterar
                WHERE codOficina = codAlterar;
        else
                SELECT ("Esse código de oficina não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_oficina;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraOrdemServico
DROP PROCEDURE IF EXISTS `proc_alteraOrdemServico`;
DELIMITER //
CREATE PROCEDURE `proc_alteraOrdemServico`(
    IN codAlterar INT,
    IN data_fechamentoAlterar DATE,
    IN prioridadeAlterar VARCHAR(150),
    IN observacoesAlterar VARCHAR(300),
    IN valorTotalAlterar DECIMAL(10,0),
    IN garantia_diasAlterar DATE
)
BEGIN
        SELECT COUNT(*) INTO @existe FROM tbl_ordemservico
    WHERE codOrdemServico = codAlterar;

    if (@existe)
        then     UPDATE tbl_ordemservico SET data_fechamento = data_fechamentoAlterar, prioridade = prioridadeAlterar, observacoes = observacoesAlterar, valorTotal = valorTotalAlterar, garantia_dias = garantia_diasAlterar
                WHERE codOrdemServico = codAlterar;
        else
                SELECT ("Esse código de ordem de serviço não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_ordemservico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraPeca
DROP PROCEDURE IF EXISTS `proc_alteraPeca`;
DELIMITER //
CREATE PROCEDURE `proc_alteraPeca`(
    IN codAlterar INT,
    IN fabricanteAlterar VARCHAR(150),
    IN garantiaAlterar DATE,
    IN validadeAlterar DATE
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_peca
    WHERE codPeca = codAlterar;

    if (@existe)
        then     UPDATE tbl_peca SET fabricante = fabricanteAlterar, garantia = garantiaAlterar, validade = validadeAlterar
                WHERE codPeca = codAlterar;
        else
                SELECT ("Esse código de peça não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_peca;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraServico
DROP PROCEDURE IF EXISTS `proc_alteraServico`;
DELIMITER //
CREATE PROCEDURE `proc_alteraServico`(
    IN codAlterar INT,
    IN categoriaAlterar VARCHAR(50),
    IN tempo_estimadoAlterar TIME
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_servico WHERE codServico = codAlterar;

    if (@existe)
        then     UPDATE tbl_servico SET categoriaServico = categoriaAlterar, tempo_estimado = tempo_estimadoAlterar
                WHERE codServico = codAlterar;
        else
                SELECT ("Esse código de serviço não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_servico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_alteraVeiculo
DROP PROCEDURE IF EXISTS `proc_alteraVeiculo`;
DELIMITER //
CREATE PROCEDURE `proc_alteraVeiculo`(
    IN codAlterar INT,
    IN corAlterar VARCHAR(20),
    IN chassiAlterar VARCHAR(50),
    IN combustivelAlterar VARCHAR(50),
    IN data_revisaoAlterar DATE
)
BEGIN
    SELECT COUNT(*) INTO @existe FROM tbl_veiculo WHERE codVeiculo = codAlterar;

    if (@existe)
        then     UPDATE tbl_veiculo SET cor = corAlterar, chassi = chassiAlterar, 
                combustivel = combustivelAlterar, data_ultima_revisao = data_revisaoAlterar
                WHERE codVeiculo = codAlterar;
        else
                SELECT ("Esse código de veiculo não existe!") AS ERRO;
    END if;
    SELECT * FROM tbl_veiculo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaAgendamento
DROP PROCEDURE IF EXISTS `proc_apagaAgendamento`;
DELIMITER //
CREATE PROCEDURE `proc_apagaAgendamento`(IN codApagar INT)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_agendamento WHERE codAgendamento = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_agendamento WHERE codAgendamento = codApagar;
            SELECT "Agendamento apagada com sucesso!" AS mensagem;
        else
            SELECT "Agendamento não encontrado." AS ERRO;
    END if;
    SELECT * FROM tbl_agendamento;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaCargo
DROP PROCEDURE IF EXISTS `proc_apagaCargo`;
DELIMITER //
CREATE PROCEDURE `proc_apagaCargo`(IN codApagar INT)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_cargo WHERE codCargo = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_cargo WHERE codCargo = codApagar;
            SELECT "Cargo apagado com sucesso!" AS mensagem;
        else
            SELECT "Cargo não encontrado." AS ERRO;
    END if;
    SELECT * FROM tbl_cargo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaFuncionario
DROP PROCEDURE IF EXISTS `proc_apagaFuncionario`;
DELIMITER //
CREATE PROCEDURE `proc_apagaFuncionario`(
    IN codApagar INT
)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_funcionario WHERE codFuncionario = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_funcionario WHERE codFuncionario = codApagar;
            SELECT "Funcionario apagado com sucesso!" AS mensagem;
        else
            SELECT "Funcionario não encontrado." AS ERRO;
    END if;
    SELECT * FROM tbl_funcionario;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaOficina
DROP PROCEDURE IF EXISTS `proc_apagaOficina`;
DELIMITER //
CREATE PROCEDURE `proc_apagaOficina`(
    IN codApagar INT
)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_oficina WHERE codOficina = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_oficina WHERE codOficina = codApagar;
            SELECT "Oficina apagada com sucesso!" AS mensagem;
        else
            SELECT "Oficina não encontrada." AS ERRO;
    END if;
    SELECT * FROM tbl_oficina;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaPeca
DROP PROCEDURE IF EXISTS `proc_apagaPeca`;
DELIMITER //
CREATE PROCEDURE `proc_apagaPeca`(
    IN codApagar INT
)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_peca WHERE codPeca = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_peca WHERE codPeca = codApagar;
            SELECT "Peça apagada com sucesso!" AS mensagem;
        else
            SELECT "Peça não encontrada." AS ERRO;
    END if;
    SELECT * FROM tbl_peca;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaServico
DROP PROCEDURE IF EXISTS `proc_apagaServico`;
DELIMITER //
CREATE PROCEDURE `proc_apagaServico`(
    IN codApagar INT
)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_servico WHERE codServico = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_servico WHERE codServico = codApagar;
            SELECT "Servico apagada com sucesso!" AS mensagem;
        else
            SELECT "Servico não encontrada." AS ERRO;
    END if;
    SELECT * FROM tbl_servico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_apagaVeiculo
DROP PROCEDURE IF EXISTS `proc_apagaVeiculo`;
DELIMITER //
CREATE PROCEDURE `proc_apagaVeiculo`(
    IN codApagar INT
)
BEGIN
    SELECT COUNT(*) INTO @contador FROM tbl_veiculo WHERE codVeiculo = codApagar;
    if (@contador = 1)
        then
            DELETE FROM tbl_veiculo WHERE codVeiculo = codApagar;
            SELECT "Veiculo apagada com sucesso!" AS mensagem;
        else
            SELECT "Veiculo não encontrada." AS ERRO;
    END if;
    SELECT * FROM tbl_veiculo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereAgendamento
DROP PROCEDURE IF EXISTS `proc_insereAgendamento`;
DELIMITER //
CREATE PROCEDURE `proc_insereAgendamento`(
	IN `dataAnovo` DATE,
	IN `hora` DATETIME,
	IN `codVeiculo` INT
)
BEGIN
        INSERT INTO tbl_agendamento(dataAgendamento,horaAgendamento,veiculo_codVeiculo) 
        VALUES (dataAnovo,hora,codVeiculo);
    SELECT * FROM tbl_agendamento;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereCargo
DROP PROCEDURE IF EXISTS `proc_insereCargo`;
DELIMITER //
CREATE PROCEDURE `proc_insereCargo`(
	IN `nomeNovo` VARCHAR(300),
	IN `salario_Novo` FLOAT
)
BEGIN
	INSERT INTO tbl_cargo(nomeCargo,salario_inicial) VALUES (nomeNovo,salario_Novo);
	SELECT * FROM tbl_cargo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereCliente
DROP PROCEDURE IF EXISTS `proc_insereCliente`;
DELIMITER //
CREATE PROCEDURE `proc_insereCliente`(
	IN `nome` VARCHAR(300),
	IN `cpf` VARCHAR(50),
	IN `telefone` VARCHAR(50),
	IN `dataC` DATE
)
BEGIN
	INSERT INTO tbl_cliente(nomeCliente, cpfCliente, telefoneCliente, data_cadastro) 
	VALUES (nome,cpf,telefone,dataC);
	SELECT * FROM tbl_cliente;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereFuncionario
DROP PROCEDURE IF EXISTS `proc_insereFuncionario`;
DELIMITER //
CREATE PROCEDURE `proc_insereFuncionario`(
    IN nomeNovo VARCHAR(300),
    IN cpfNovo VARCHAR(20),
    IN data_ContratacaoNovo DATE,
    IN telefoneNovo VARCHAR(20),
    IN codOficinaNovo INT,
    IN codCargoNovo INT
)
BEGIN
    INSERT INTO tbl_funcionario(nomeFuncionario,cpfFuncionario,data_Contratacao,telefone,oficina_codOficina,cargo_codCargo)
    VALUES (nomeNovo,cpfNovo,data_ContratacaoNovo,telefoneNovo,codOficinaNovo,codCargoNovo);
    SELECT * FROM tbl_funcionario;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereOficina
DROP PROCEDURE IF EXISTS `proc_insereOficina`;
DELIMITER //
CREATE PROCEDURE `proc_insereOficina`(
	IN `nome` VARCHAR(150),
	IN `endereco` VARCHAR(300),
	IN `responsavel1` VARCHAR(300)
)
BEGIN
    INSERT INTO tbl_oficina(nomeOficina, enderecooficina, responsavel) VALUES(nome, endereco, responsavel1);
    SELECT * FROM tbl_oficina;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereOrdemServico
DROP PROCEDURE IF EXISTS `proc_insereOrdemServico`;
DELIMITER //
CREATE PROCEDURE `proc_insereOrdemServico`(
	IN `data_da_abertura` DATE,
	IN `descricao_do_problema` VARCHAR(300),
	IN `status1` VARCHAR(150),
	IN `veiculo_cod_Veiculo` INT
)
BEGIN
            INSERT INTO tbl_ordemservico(data_abertura, descricao_problema, status, veiculo_codVeiculo)
            VALUES(data_da_abertura, descricao_do_problema, status1, veiculo_cod_Veiculo);
        	SELECT * FROM tbl_ordemservico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_inserePagamento
DROP PROCEDURE IF EXISTS `proc_inserePagamento`;
DELIMITER //
CREATE PROCEDURE `proc_inserePagamento`(
	IN `valori` DECIMAL,
	IN `statrus` VARCHAR(50),
	IN `cod_ordemServico` INT
)
BEGIN
	INSERT INTO tbl_pagamento(valor, statusPagamento, ordemServico_codOrdemServico) 
	VALUES (valori,statrus,cod_ordemServico);
	SELECT * FROM tbl_pagamento;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_inserePeca
DROP PROCEDURE IF EXISTS `proc_inserePeca`;
DELIMITER //
CREATE PROCEDURE `proc_inserePeca`(
	IN `nome` VARCHAR(300),
	IN `Valor` DECIMAL(20,6),
	IN `quant` INT
)
BEGIN
		INSERT INTO tbl_peca(nomePeca, ValorPeca, quantEstoque) VALUES(nome, Valor, quant);
		SELECT * FROM tbl_peca;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_inserePecasServico
DROP PROCEDURE IF EXISTS `proc_inserePecasServico`;
DELIMITER //
CREATE PROCEDURE `proc_inserePecasServico`(
	IN `codServico` INT,
	IN `codPeca` INT,
	IN `quantidadep` INT
)
BEGIN
	INSERT INTO tbl_pecasservico(servico_codServico, peca_codPeca, quantidade) 
	VALUES(codServico,codPeca,quantidadep);
	SELECT * FROM tbl_pecasservico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereServico
DROP PROCEDURE IF EXISTS `proc_insereServico`;
DELIMITER //
CREATE PROCEDURE `proc_insereServico`(
    IN descricaoServicoNovo VARCHAR(300),
    IN valorServicoNovo DECIMAL(9,2)
)
BEGIN
    INSERT INTO tbl_servico(descricaoServico,valorServico) VALUES(descricaoServicoNovo,valorServicoNovo);
    SELECT * FROM tbl_servico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereServicosOrdem
DROP PROCEDURE IF EXISTS `proc_insereServicosOrdem`;
DELIMITER //
CREATE PROCEDURE `proc_insereServicosOrdem`(
	IN `codServico` INT,
	IN `codOrdem` INT,
	IN `quantidadeso` INT,
	IN `obs` VARCHAR(300)
)
BEGIN
 	INSERT INTO tbl_servicosordemservico(servico_codServico, ordemServico_codOrdemServico, quantidade, observacoes) 
	VALUES(codServico, codOrdem, quantidadeso, obs);
	SELECT * FROM tbl_servicosordemservico;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_insereVeiculo
DROP PROCEDURE IF EXISTS `proc_insereVeiculo`;
DELIMITER //
CREATE PROCEDURE `proc_insereVeiculo`(
	IN `marcav` VARCHAR(50),
	IN `placav` VARCHAR(50),
	IN `modelov` VARCHAR(50),
	IN `tipo` VARCHAR(50),
	IN `anov` DATE,
	IN `codCliente` INT
)
BEGIN
	INSERT INTO tbl_veiculo(marca, placa, modelo, tipoDoVeiculo, ano, cliente_CodCliente)
	VALUES(marcav, placav, modelov, tipo, anov, codCliente);
	SELECT * FROM tbl_veiculo;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_relatoriosCliente
DROP PROCEDURE IF EXISTS `proc_relatoriosCliente`;
DELIMITER //
CREATE PROCEDURE `proc_relatoriosCliente`(
	IN `tipoRelatorio` INT
)
BEGIN
	if (tipoRelatorio = '1')
		then SELECT COUNT(*) AS "Total de Clientes" FROM tbl_cliente;
		ELSE if (tipoRelatorio = '2')
					then SELECT c.nomeCliente, v.modelo, v.tipoDoVeiculo 
					FROM tbl_cliente AS c
					INNER JOIN tbl_veiculo AS v ON 
					c.codCliente = v.cliente_codCliente;
		ELSE if (tipoRelatorio = '3')
					then SELECT nomeCliente FROM tbl_cliente ORDER BY nomeCliente ASC;	
					ELSE SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = "Relatório inexistente";
							END if;
				END if;
	end if;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_relatoriosFuncionario
DROP PROCEDURE IF EXISTS `proc_relatoriosFuncionario`;
DELIMITER //
CREATE PROCEDURE `proc_relatoriosFuncionario`(
    IN tipoRelatorio INT
)
BEGIN
        if (tipoRelatorio = '1')
        then SELECT COUNT(*) AS "Total de funcionários" FROM tbl_funcionario;
        ELSE if (tipoRelatorio = '2')
                    then SELECT nomeFuncionário,cidade FROM tbl_funcionario WHERE cidade = "Machado";
                    ELSE if (tipoRelatorio = '3')
                                then SELECT nomeFuncionario FROM tbl_funcionario ORDER BY nomeFuncionario DESC;
                                
                                ELSE SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = "Número de Relatório inexistente";
                            END if;
                END if;
    end if;
END//
DELIMITER ;

-- Copiando estrutura para procedure railway.proc_relatoriosPagamento
DROP PROCEDURE IF EXISTS `proc_relatoriosPagamento`;
DELIMITER //
CREATE PROCEDURE `proc_relatoriosPagamento`(
	IN `tipoRelatorio` INT
)
BEGIN
	 	if (tipoRelatorio = '1')
		then SELECT valor, dataPagamento FROM  tbl_pagamento ORDER BY valor ASC;
		ELSE if (tipoRelatorio = '2')
					then  SELECT nomeCliente , p.valor, p.dataPagamento FROM tbl_pagamento AS p
					INNER JOIN tbl_ordemservico AS o INNER JOIN tbl_veiculo AS v 
					INNER  JOIN tbl_cliente AS c  ON 
					p.ordemServico_codOrdemServico = o.codOrdemServico AND 
					o.veiculo_codVeiculo = v.codVeiculo AND
					v.cliente_codCliente = c.codCliente;
		ELSE if (tipoRelatorio = '3')
					then SELECT valor, dataPagamento FROM tbl_pagamento ORDER BY dataPagamento DESC;	
					ELSE SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = "Relatório inexistente";
							END if;
				END if;
	end if;
END//
DELIMITER ;

-- Copiando estrutura para tabela railway.tbl_agendamento
DROP TABLE IF EXISTS `tbl_agendamento`;
CREATE TABLE IF NOT EXISTS `tbl_agendamento` (
  `codAgendamento` int(11) NOT NULL AUTO_INCREMENT,
  `dataAgendamento` date NOT NULL,
  `horaAgendamento` varchar(50) NOT NULL DEFAULT '',
  `status` varchar(100) DEFAULT NULL,
  `observacoesAgendamento` varchar(300) DEFAULT NULL,
  `veiculo_codVeiculo` int(11) NOT NULL,
  PRIMARY KEY (`codAgendamento`,`veiculo_codVeiculo`),
  KEY `fk_tbl_agendamento_tbl_veiculo1_idx` (`veiculo_codVeiculo`),
  CONSTRAINT `FK1_veiculo` FOREIGN KEY (`veiculo_codVeiculo`) REFERENCES `tbl_veiculo` (`codVeiculo`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_agendamento: ~1 rows (aproximadamente)
INSERT INTO `tbl_agendamento` (`codAgendamento`, `dataAgendamento`, `horaAgendamento`, `status`, `observacoesAgendamento`, `veiculo_codVeiculo`) VALUES
	(2, '2026-07-01', '23:05', '', 'ff', 1);

-- Copiando estrutura para tabela railway.tbl_auditoria
DROP TABLE IF EXISTS `tbl_auditoria`;
CREATE TABLE IF NOT EXISTS `tbl_auditoria` (
  `codAuditoria` int(11) NOT NULL AUTO_INCREMENT,
  `acao` varchar(150) NOT NULL,
  `dataHora` datetime NOT NULL,
  `tabela` varchar(150) NOT NULL,
  `usuario` varchar(150) NOT NULL,
  PRIMARY KEY (`codAuditoria`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_auditoria: ~6 rows (aproximadamente)
INSERT INTO `tbl_auditoria` (`codAuditoria`, `acao`, `dataHora`, `tabela`, `usuario`) VALUES
	(1, 'Cliente excluído: Erik Peron', '2025-10-30 16:05:37', 'cliente', 'root@localhost'),
	(2, 'Nova peça foi inserida: Pastilha de freio', '2025-10-30 16:08:27', 'peca', 'root@localhost'),
	(3, 'Peça usada: Pastilha de freio - Quantidade: 2', '2025-10-30 16:16:23', 'tbl_pecasservico', 'root@localhost'),
	(4, 'Fechamento mde ordem de serviço.', '2025-10-30 16:21:44', 'ordemservico', 'root@localhost'),
	(5, 'Cliente excluído: Erik Peron', '2025-10-30 16:26:37', 'cliente', 'root@localhost'),
	(6, 'Novo serviço foi inserido: Trocar Vela', '2025-10-30 16:32:23', 'peca', 'root@localhost');

-- Copiando estrutura para tabela railway.tbl_cargo
DROP TABLE IF EXISTS `tbl_cargo`;
CREATE TABLE IF NOT EXISTS `tbl_cargo` (
  `codCargo` int(11) NOT NULL AUTO_INCREMENT,
  `nomeCargo` varchar(150) NOT NULL,
  `salario_inicial` double NOT NULL DEFAULT 0,
  `descricaoCargo` varchar(300) DEFAULT NULL,
  PRIMARY KEY (`codCargo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_cargo: ~1 rows (aproximadamente)
INSERT INTO `tbl_cargo` (`codCargo`, `nomeCargo`, `salario_inicial`, `descricaoCargo`) VALUES
	(1, 'torneiro', 2500, '');

-- Copiando estrutura para tabela railway.tbl_cliente
DROP TABLE IF EXISTS `tbl_cliente`;
CREATE TABLE IF NOT EXISTS `tbl_cliente` (
  `codCliente` int(11) NOT NULL AUTO_INCREMENT,
  `nomeCliente` varchar(150) NOT NULL,
  `cpfCliente` varchar(20) NOT NULL,
  `telefoneCliente` varchar(30) NOT NULL,
  `data_cadastro` varchar(50) NOT NULL DEFAULT '',
  `enderecoCliente` varchar(300) DEFAULT NULL,
  `emailCliente` varchar(150) DEFAULT NULL,
  `bairroCliente` varchar(150) DEFAULT NULL,
  `cidadeCliente` varchar(150) DEFAULT NULL,
  `uf` varchar(50) DEFAULT NULL,
  `cep` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`codCliente`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_cliente: ~2 rows (aproximadamente)
INSERT INTO `tbl_cliente` (`codCliente`, `nomeCliente`, `cpfCliente`, `telefoneCliente`, `data_cadastro`, `enderecoCliente`, `emailCliente`, `bairroCliente`, `cidadeCliente`, `uf`, `cep`) VALUES
	(2, 'eriki', '11122334', '2323334', '30022024', 'eee', '', '', '', '', ''),
	(3, 'luiz', '122333', '334444', '20022024', '', '', '', '', '', '');

-- Copiando estrutura para tabela railway.tbl_funcionario
DROP TABLE IF EXISTS `tbl_funcionario`;
CREATE TABLE IF NOT EXISTS `tbl_funcionario` (
  `codFuncionario` int(11) NOT NULL AUTO_INCREMENT,
  `nomeFuncionario` varchar(300) NOT NULL,
  `cpfFuncionario` varchar(20) NOT NULL,
  `data_Contratacao` date NOT NULL,
  `telefone` varchar(20) NOT NULL,
  `emailFuncionario` varchar(300) DEFAULT NULL,
  `bairroFuncionario` varchar(150) DEFAULT NULL,
  `cidade` varchar(150) DEFAULT NULL,
  `enderecoFuncionario` varchar(300) DEFAULT NULL,
  `data_Demissao` date DEFAULT NULL,
  `salario_Atual` double DEFAULT NULL,
  `oficina_codOficina` int(11) NOT NULL,
  `cargo_codCargo` int(11) NOT NULL,
  PRIMARY KEY (`codFuncionario`,`oficina_codOficina`,`cargo_codCargo`),
  KEY `fk_tbl_funcionario_tbl_oficina1_idx` (`oficina_codOficina`),
  KEY `fk_tbl_funcionario_tbl_cargo1_idx` (`cargo_codCargo`),
  CONSTRAINT `fk_tbl_funcionario_tbl_cargo1` FOREIGN KEY (`cargo_codCargo`) REFERENCES `tbl_cargo` (`codCargo`),
  CONSTRAINT `fk_tbl_funcionario_tbl_oficina1` FOREIGN KEY (`oficina_codOficina`) REFERENCES `tbl_oficina` (`codOficina`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_funcionario: ~1 rows (aproximadamente)
INSERT INTO `tbl_funcionario` (`codFuncionario`, `nomeFuncionario`, `cpfFuncionario`, `data_Contratacao`, `telefone`, `emailFuncionario`, `bairroFuncionario`, `cidade`, `enderecoFuncionario`, `data_Demissao`, `salario_Atual`, `oficina_codOficina`, `cargo_codCargo`) VALUES
	(1, 'Pedro Henrique', '2322323434', '2025-10-30', '35 9898989', NULL, NULL, NULL, NULL, NULL, NULL, 1, 1);

-- Copiando estrutura para tabela railway.tbl_oficina
DROP TABLE IF EXISTS `tbl_oficina`;
CREATE TABLE IF NOT EXISTS `tbl_oficina` (
  `codOficina` int(11) NOT NULL AUTO_INCREMENT,
  `nomeOficina` varchar(150) NOT NULL,
  `enderecooficina` varchar(300) NOT NULL,
  `responsavel` varchar(300) NOT NULL,
  `cnpj` varchar(30) DEFAULT NULL,
  `telefoneOficina` varchar(50) DEFAULT NULL,
  `emailOficina` varchar(150) DEFAULT NULL,
  `data_fundacao` date DEFAULT NULL,
  PRIMARY KEY (`codOficina`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_oficina: ~1 rows (aproximadamente)
INSERT INTO `tbl_oficina` (`codOficina`, `nomeOficina`, `enderecooficina`, `responsavel`, `cnpj`, `telefoneOficina`, `emailOficina`, `data_fundacao`) VALUES
	(1, 'Sidão', 'Rua Jose pau Silveira', 'Pedro Augusto', NULL, NULL, NULL, NULL);

-- Copiando estrutura para tabela railway.tbl_ordemservico
DROP TABLE IF EXISTS `tbl_ordemservico`;
CREATE TABLE IF NOT EXISTS `tbl_ordemservico` (
  `codOrdemServico` int(11) NOT NULL AUTO_INCREMENT,
  `data_abertura` date NOT NULL,
  `descricao_problema` varchar(300) NOT NULL,
  `status` varchar(150) NOT NULL,
  `data_fechamento` date DEFAULT NULL,
  `prioridade` varchar(150) DEFAULT NULL,
  `observacoes` varchar(300) DEFAULT NULL,
  `valorTotal` double DEFAULT NULL,
  `garantia_dias` date DEFAULT NULL,
  `veiculo_codVeiculo` int(11) NOT NULL,
  PRIMARY KEY (`codOrdemServico`,`veiculo_codVeiculo`),
  KEY `fk_tbl_ordemServico_tbl_veiculo1_idx` (`veiculo_codVeiculo`),
  CONSTRAINT `FK1_veiculo_ordem` FOREIGN KEY (`veiculo_codVeiculo`) REFERENCES `tbl_veiculo` (`codVeiculo`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_ordemservico: ~0 rows (aproximadamente)
INSERT INTO `tbl_ordemservico` (`codOrdemServico`, `data_abertura`, `descricao_problema`, `status`, `data_fechamento`, `prioridade`, `observacoes`, `valorTotal`, `garantia_dias`, `veiculo_codVeiculo`) VALUES
	(2, '2026-07-01', 'dddd', 'dddd', NULL, NULL, NULL, 200, NULL, 1);

-- Copiando estrutura para tabela railway.tbl_pagamento
DROP TABLE IF EXISTS `tbl_pagamento`;
CREATE TABLE IF NOT EXISTS `tbl_pagamento` (
  `codPagamento` int(11) NOT NULL AUTO_INCREMENT,
  `valor` double NOT NULL,
  `forma_pagamento` varchar(50) DEFAULT NULL,
  `dataPagamento` date DEFAULT NULL,
  `numero_parcelas` int(11) DEFAULT NULL,
  `desconto` double DEFAULT NULL,
  ` acrescimo` double DEFAULT NULL,
  `comprovante` varchar(500) DEFAULT NULL,
  `statusPagamento` varchar(150) NOT NULL,
  `ordemServico_codOrdemServico` int(11) NOT NULL,
  PRIMARY KEY (`codPagamento`,`ordemServico_codOrdemServico`),
  KEY `fk_tbl_pagamento_tbl_ordemServico1_idx` (`ordemServico_codOrdemServico`),
  CONSTRAINT `fk_tbl_pagamento_tbl_ordemServico1` FOREIGN KEY (`ordemServico_codOrdemServico`) REFERENCES `tbl_ordemservico` (`codOrdemServico`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_pagamento: ~0 rows (aproximadamente)

-- Copiando estrutura para tabela railway.tbl_peca
DROP TABLE IF EXISTS `tbl_peca`;
CREATE TABLE IF NOT EXISTS `tbl_peca` (
  `codPeca` int(11) NOT NULL AUTO_INCREMENT,
  `nomePeca` varchar(150) NOT NULL,
  `ValorPeca` double NOT NULL,
  `quantEstoque` int(11) NOT NULL,
  `fabricante` varchar(150) DEFAULT NULL,
  `garantia` date DEFAULT NULL,
  `validade` date DEFAULT NULL,
  PRIMARY KEY (`codPeca`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_peca: ~0 rows (aproximadamente)
INSERT INTO `tbl_peca` (`codPeca`, `nomePeca`, `ValorPeca`, `quantEstoque`, `fabricante`, `garantia`, `validade`) VALUES
	(1, 'Pastilha de freio', 100, 4, NULL, NULL, NULL);

-- Copiando estrutura para tabela railway.tbl_pecasservico
DROP TABLE IF EXISTS `tbl_pecasservico`;
CREATE TABLE IF NOT EXISTS `tbl_pecasservico` (
  `cod_PecasServico` int(11) NOT NULL AUTO_INCREMENT,
  `servico_codServico` int(11) NOT NULL,
  `peca_codPeca` int(11) NOT NULL,
  `quantidade` int(11) NOT NULL,
  PRIMARY KEY (`cod_PecasServico`,`peca_codPeca`,`servico_codServico`),
  KEY `fk_tbl_servico_has_tbl_peca_tbl_peca1_idx` (`peca_codPeca`),
  KEY `fk_tbl_servico_has_tbl_peca_tbl_servico1_idx` (`servico_codServico`),
  CONSTRAINT `fk_tbl_servico_has_tbl_peca_tbl_peca1` FOREIGN KEY (`peca_codPeca`) REFERENCES `tbl_peca` (`codPeca`),
  CONSTRAINT `fk_tbl_servico_has_tbl_peca_tbl_servico1` FOREIGN KEY (`servico_codServico`) REFERENCES `tbl_servico` (`codServico`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_pecasservico: ~0 rows (aproximadamente)
INSERT INTO `tbl_pecasservico` (`cod_PecasServico`, `servico_codServico`, `peca_codPeca`, `quantidade`) VALUES
	(1, 1, 1, 4);

-- Copiando estrutura para tabela railway.tbl_servico
DROP TABLE IF EXISTS `tbl_servico`;
CREATE TABLE IF NOT EXISTS `tbl_servico` (
  `codServico` int(11) NOT NULL AUTO_INCREMENT,
  `descricaoServico` varchar(300) NOT NULL,
  `valorServico` double NOT NULL,
  `categoriaServico` varchar(50) DEFAULT NULL,
  `tempo_estimado` time DEFAULT NULL,
  PRIMARY KEY (`codServico`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_servico: ~2 rows (aproximadamente)
INSERT INTO `tbl_servico` (`codServico`, `descricaoServico`, `valorServico`, `categoriaServico`, `tempo_estimado`) VALUES
	(1, 'Trocar pastilha de freio', 50, NULL, NULL),
	(2, 'Trocar Vela', 25, NULL, NULL);

-- Copiando estrutura para tabela railway.tbl_servicosordemservico
DROP TABLE IF EXISTS `tbl_servicosordemservico`;
CREATE TABLE IF NOT EXISTS `tbl_servicosordemservico` (
  `codServicosOrdemServicocol` int(11) NOT NULL AUTO_INCREMENT,
  `servico_codServico` int(11) NOT NULL,
  `ordemServico_codOrdemServico` int(11) NOT NULL,
  `quantidade` int(11) NOT NULL,
  `observacoes` varchar(300) DEFAULT NULL,
  PRIMARY KEY (`codServicosOrdemServicocol`,`servico_codServico`,`ordemServico_codOrdemServico`),
  KEY `fk_tbl_servico_has_tbl_ordemServico_tbl_ordemServico1_idx` (`ordemServico_codOrdemServico`),
  KEY `fk_tbl_servico_has_tbl_ordemServico_tbl_servico1_idx` (`servico_codServico`),
  CONSTRAINT `fk_tbl_servico_has_tbl_ordemServico_tbl_ordemServico1` FOREIGN KEY (`ordemServico_codOrdemServico`) REFERENCES `tbl_ordemservico` (`codOrdemServico`) ON DELETE CASCADE,
  CONSTRAINT `fk_tbl_servico_has_tbl_ordemServico_tbl_servico1` FOREIGN KEY (`servico_codServico`) REFERENCES `tbl_servico` (`codServico`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_servicosordemservico: ~0 rows (aproximadamente)

-- Copiando estrutura para tabela railway.tbl_veiculo
DROP TABLE IF EXISTS `tbl_veiculo`;
CREATE TABLE IF NOT EXISTS `tbl_veiculo` (
  `codVeiculo` int(11) NOT NULL AUTO_INCREMENT,
  `marca` varchar(50) NOT NULL DEFAULT '',
  `placa` varchar(50) NOT NULL DEFAULT '',
  `modelo` varchar(50) NOT NULL DEFAULT '',
  `tipoDoVeiculo` varchar(50) NOT NULL DEFAULT '',
  `ano` date NOT NULL,
  `cor` varchar(50) DEFAULT NULL,
  `chassi` varchar(50) DEFAULT NULL,
  `combustivel` varchar(50) DEFAULT NULL,
  `data_ultima_revisao` date DEFAULT NULL,
  `cliente_codCliente` int(11) NOT NULL,
  PRIMARY KEY (`codVeiculo`),
  KEY `cliente_codCliente` (`cliente_codCliente`),
  CONSTRAINT `cliente_codCliente` FOREIGN KEY (`cliente_codCliente`) REFERENCES `tbl_cliente` (`codCliente`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.tbl_veiculo: ~2 rows (aproximadamente)
INSERT INTO `tbl_veiculo` (`codVeiculo`, `marca`, `placa`, `modelo`, `tipoDoVeiculo`, `ano`, `cor`, `chassi`, `combustivel`, `data_ultima_revisao`, `cliente_codCliente`) VALUES
	(1, 'wolks', '', 'fox', 'carro', '2026-06-29', 'dd', '444', '44', '2026-06-30', 2),
	(2, 'wolks', '', 'gol', 'carro', '2026-06-29', 'dd', '444', '44', '2026-06-30', 3);

-- Copiando estrutura para tabela railway.token_recuperacao
DROP TABLE IF EXISTS `token_recuperacao`;
CREATE TABLE IF NOT EXISTS `token_recuperacao` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `usuario_id` int(11) NOT NULL,
  `token_hash` char(64) NOT NULL,
  `expira_em` datetime NOT NULL,
  `usado` tinyint(1) NOT NULL DEFAULT 0,
  `criado_em` datetime NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `token_hash` (`token_hash`),
  KEY `fk_token_usuario` (`usuario_id`),
  CONSTRAINT `fk_token_usuario` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.token_recuperacao: ~0 rows (aproximadamente)

-- Copiando estrutura para tabela railway.usuario
DROP TABLE IF EXISTS `usuario`;
CREATE TABLE IF NOT EXISTS `usuario` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nomeusuario` varchar(255) NOT NULL,
  `senhahash` varchar(60) NOT NULL,
  `email` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nomeusuario` (`nomeusuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- Copiando dados para a tabela railway.usuario: ~0 rows (aproximadamente)

-- Copiando estrutura para view railway.vi_clientes_veiculos
DROP VIEW IF EXISTS `vi_clientes_veiculos`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_clientes_veiculos` (
	`nomeCliente` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`cpfCliente` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`marca` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`modelo` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`placa` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`tipoDoVeiculo` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`ano` INT(4) NULL
);

-- Copiando estrutura para view railway.vi_controle_pecas_os
DROP VIEW IF EXISTS `vi_controle_pecas_os`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_controle_pecas_os` (
	`codOrdemServico` INT(11) NOT NULL,
	`nomeCliente` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`data_abertura` DATE NOT NULL,
	`valorTotalPecas` VARCHAR(1) NULL COLLATE 'utf8mb4_general_ci'
);

-- Copiando estrutura para view railway.vi_faturamento_mensal
DROP VIEW IF EXISTS `vi_faturamento_mensal`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_faturamento_mensal` (
	`mes_ano` VARCHAR(1) NULL COLLATE 'utf8mb4_general_ci',
	`totalFaturado` DOUBLE NULL,
	`qtdPagamentos` BIGINT(21) NOT NULL
);

-- Copiando estrutura para view railway.vi_pagamentos_pendentes
DROP VIEW IF EXISTS `vi_pagamentos_pendentes`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_pagamentos_pendentes` (
	`codOrdemServico` INT(11) NOT NULL,
	`nomeCliente` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`valor` DOUBLE NOT NULL,
	`forma_pagamento` VARCHAR(1) NULL COLLATE 'utf8_general_ci',
	`statusPagamento` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`dataPagamento` DATE NULL
);

-- Copiando estrutura para view railway.vi_pecas_estoque_baixo
DROP VIEW IF EXISTS `vi_pecas_estoque_baixo`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_pecas_estoque_baixo` (
	`nomePeca` VARCHAR(1) NOT NULL COLLATE 'utf8_general_ci',
	`quantEstoque` INT(11) NOT NULL,
	`ValorPeca` DOUBLE NOT NULL
);

-- Copiando estrutura para view railway.vi_total_clientes
DROP VIEW IF EXISTS `vi_total_clientes`;
-- Criando tabela temporária para evitar erros de dependência de VIEW
CREATE TABLE `vi_total_clientes` (
	`totalClientes` BIGINT(21) NOT NULL
);

-- Copiando estrutura para trigger railway.tri_ajustaEstoquePeca
DROP TRIGGER IF EXISTS `tri_ajustaEstoquePeca`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_ajustaEstoquePeca` AFTER UPDATE ON `tbl_pecasservico` FOR EACH ROW BEGIN
    IF (NEW.quantidade > OLD.quantidade) THEN
        UPDATE tbl_peca 
        SET quantEstoque = quantEstoque - (NEW.quantidade - OLD.quantidade)
        WHERE codPeca = NEW.peca_codPeca;
    ELSEIF (NEW.quantidade < OLD.quantidade) THEN
        UPDATE tbl_peca 
        SET quantEstoque = quantEstoque + (OLD.quantidade - NEW.quantidade)
        WHERE codPeca = NEW.peca_codPeca;
    END IF;
END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Copiando estrutura para trigger railway.tri_alteraDataFechamento
DROP TRIGGER IF EXISTS `tri_alteraDataFechamento`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_alteraDataFechamento` BEFORE UPDATE ON `tbl_ordemservico` FOR EACH ROW BEGIN
  if NEW.status = 'Concluído' AND OLD.status <> 'Concluído' 
  then SET NEW.data_fechamento = NOW();
  
   INSERT INTO tbl_auditoria (codAuditoria, acao, dataHora, tabela ,usuario)
   VALUES (NULL,"Fechamento de ordem de serviço.",NOW(),"ordemservico", USER());
  END IF;
END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Copiando estrutura para trigger railway.tri_apagaCliente
DROP TRIGGER IF EXISTS `tri_apagaCliente`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_apagaCliente` BEFORE DELETE ON `tbl_cliente` FOR EACH ROW BEGIN

DELETE FROM tbl_veiculo WHERE cliente_codCliente = OLD.codCliente;

SET @mensagem = CONCAT("Cliente excluído: ", OLD.nomeCliente);
INSERT INTO tbl_auditoria VALUES(NULL, @mensagem, NOW(),"cliente", USER());

END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Copiando estrutura para trigger railway.tri_baixaEstoque
DROP TRIGGER IF EXISTS `tri_baixaEstoque`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_baixaEstoque` BEFORE INSERT ON `tbl_pecasservico` FOR EACH ROW BEGIN

SELECT quantEstoque INTO @estoque FROM tbl_peca WHERE
codPeca = NEW.peca_codPeca;

if (@estoque < NEW.quantidade)
then SET @erro = CONCAT("Estoque insuficiente. Temos: ", @estoque);
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = @erro;
else

SELECT nomePeca INTO @nomePeca FROM tbl_peca WHERE codPeca = NEW.peca_codPeca;

SET @mensagem = CONCAT("Peça usada: ", @nomePeca, " - Quantidade: ", NEW.quantidade);

INSERT INTO tbl_auditoria VALUES(NULL, @mensagem, NOW(),"tbl_pecasservico", USER());

UPDATE tbl_peca SET quantEstoque = (quantEstoque - NEW.quantidade)
WHERE codPeca = NEW.peca_codPeca;
END if;

END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Copiando estrutura para trigger railway.tri_inserePeca
DROP TRIGGER IF EXISTS `tri_inserePeca`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_inserePeca` BEFORE INSERT ON `tbl_peca` FOR EACH ROW BEGIN

SET @mensagem = CONCAT("Nova peça foi inserida: ", NEW.nomePeca);

INSERT INTO tbl_auditoria VALUES(NULL, @mensagem, NOW(), "peca", USER());

END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Copiando estrutura para trigger railway.tri_insereServico
DROP TRIGGER IF EXISTS `tri_insereServico`;
SET @OLDTMP_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
DELIMITER //
CREATE TRIGGER `tri_insereServico` BEFORE INSERT ON `tbl_servico` FOR EACH ROW BEGIN
    SET @mensagem = CONCAT("Novo serviço foi inserido: ", NEW.descricaoServico);

INSERT INTO tbl_auditoria VALUES(NULL, @mensagem, NOW(), "servico", USER());
    
END//
DELIMITER ;
SET SQL_MODE=@OLDTMP_SQL_MODE;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_clientes_veiculos`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_clientes_veiculos` AS select `c`.`nomeCliente` AS `nomeCliente`,`c`.`cpfCliente` AS `cpfCliente`,`v`.`marca` AS `marca`,`v`.`modelo` AS `modelo`,`v`.`placa` AS `placa`,`v`.`tipoDoVeiculo` AS `tipoDoVeiculo`,year(`v`.`ano`) AS `ano` from (`tbl_cliente` `c` join `tbl_veiculo` `v` on((`c`.`codCliente` = `v`.`cliente_codCliente`))) 
;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_controle_pecas_os`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_controle_pecas_os` AS select `os`.`codOrdemServico` AS `codOrdemServico`,`c`.`nomeCliente` AS `nomeCliente`,`os`.`data_abertura` AS `data_abertura`,format(sum((`p`.`ValorPeca` * `ps`.`quantidade`)),2) AS `valorTotalPecas` from (((((`tbl_ordemservico` `os` join `tbl_veiculo` `v`) join `tbl_cliente` `c`) join `tbl_servicosordemservico` `sos`) join `tbl_pecasservico` `ps`) join `tbl_peca` `p` on(((`sos`.`servico_codServico` = `ps`.`servico_codServico`) and (`os`.`codOrdemServico` = `sos`.`ordemServico_codOrdemServico`) and (`os`.`veiculo_codVeiculo` = `v`.`codVeiculo`) and (`v`.`cliente_codCliente` = `c`.`codCliente`) and (`ps`.`peca_codPeca` = `p`.`codPeca`)))) group by `os`.`codOrdemServico`,`c`.`nomeCliente`,`os`.`data_abertura` 
;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_faturamento_mensal`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_faturamento_mensal` AS select date_format(`p`.`dataPagamento`,'%m-%y') AS `mes_ano`,sum(`p`.`valor`) AS `totalFaturado`,count(`p`.`codPagamento`) AS `qtdPagamentos` from `tbl_pagamento` `p` where (`p`.`statusPagamento` = 'Pago') group by date_format(`p`.`dataPagamento`,'%m-%y') order by `mes_ano` desc 
;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_pagamentos_pendentes`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_pagamentos_pendentes` AS select `os`.`codOrdemServico` AS `codOrdemServico`,`c`.`nomeCliente` AS `nomeCliente`,`p`.`valor` AS `valor`,`p`.`forma_pagamento` AS `forma_pagamento`,`p`.`statusPagamento` AS `statusPagamento`,`p`.`dataPagamento` AS `dataPagamento` from (((`tbl_ordemservico` `os` join `tbl_pagamento` `p`) join `tbl_veiculo` `v`) join `tbl_cliente` `c` on(((`os`.`veiculo_codVeiculo` = `v`.`codVeiculo`) and (`os`.`codOrdemServico` = `p`.`ordemServico_codOrdemServico`) and (`v`.`cliente_codCliente` = `c`.`codCliente`)))) where (`p`.`statusPagamento` <> 'Pago') 
;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_pecas_estoque_baixo`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_pecas_estoque_baixo` AS select `tbl_peca`.`nomePeca` AS `nomePeca`,`tbl_peca`.`quantEstoque` AS `quantEstoque`,`tbl_peca`.`ValorPeca` AS `ValorPeca` from `tbl_peca` where (`tbl_peca`.`quantEstoque` < 5) 
;

-- Removendo tabela temporária e criando a estrutura VIEW final
DROP TABLE IF EXISTS `vi_total_clientes`;
CREATE ALGORITHM=UNDEFINED SQL SECURITY DEFINER VIEW `vi_total_clientes` AS select count(0) AS `totalClientes` from `tbl_cliente` 
;

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
