-- phpMyAdmin SQL Dump
-- version 4.6.6deb5
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Tempo de geração: 09/05/2019 às 20:20
-- Versão do servidor: 5.7.25-0ubuntu0.18.04.2
-- Versão do PHP: 7.2.15-0ubuntu0.18.04.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `agenda`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `pessoas`
--

CREATE TABLE `pessoas` (
  `ID_Pessoa` int(11) NOT NULL,
  `nome` varchar(200) NOT NULL,
  `sexo` char(1) NOT NULL,
  `dataNasc` date NOT NULL,
  `nacionalidade` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Fazendo dump de dados para tabela `pessoas`
--

INSERT INTO `pessoas` (`ID_Pessoa`, `nome`, `sexo`, `dataNasc`, `nacionalidade`) VALUES
(1, 'Antonio Munes', 'M', '1985-03-14', 'brasileiro'),
(2, 'Carla Pereira', 'F', '1995-08-16', 'brasileira'),
(3, 'Carlos Chagas', 'M', '1994-10-12', 'argentina'),
(4, 'Lucas Silva', 'M', '2014-04-20', 'brasileiro'),
(6, 'Maria', 'F', '1991-03-20', 'alemã'),
(7, 'Fabiano', 'M', '1990-08-23', 'brasileiro'),
(8, 'Gabriel', 'M', '2000-05-20', 'Brasileiro'),
(9, 'bruno', 'm', '1996-03-07', 'brasileiro'),
(10, 'Augusto Oliveira dos Santos', 'm', '1997-03-31', 'Brasileiro'),
(11, 'Gabriel Quadros', 'm', '1997-12-16', 'brasileiro'),
(12, 'Rodrigo Serrano', 'm', '1995-08-04', 'brasileiro'),
(13, 'Jailson Mendes', 'm', '1978-08-16', 'Brasileiro'),
(14, 'Claudio', 'm', '1997-02-26', 'Brasileira'),
(15, 'mateus', 'm', '1999-03-30', 'brasileiro'),
(16, 'Marcus', 'M', '1998-07-11', 'Brasileiro');

-- --------------------------------------------------------

--
-- Estrutura para tabela `telefones`
--

CREATE TABLE `telefones` (
  `ID_contato` int(11) NOT NULL,
  `Fone` varchar(20) NOT NULL,
  `ID_Pessoa` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Fazendo dump de dados para tabela `telefones`
--

INSERT INTO `telefones` (`ID_contato`, `Fone`, `ID_Pessoa`) VALUES
(1, '1234567', 2),
(2, '656489838', 2),
(3, '7864678456', 3),
(4, '45645656', 4),
(5, '987654321', 4),
(6, '456756757', 1),
(7, '456456456', 6),
(9, '81154751', 10),
(16, '56896589', 9),
(23, '555', 14),
(24, '111', 8);

--
-- Índices de tabelas apagadas
--

--
-- Índices de tabela `pessoas`
--
ALTER TABLE `pessoas`
  ADD PRIMARY KEY (`ID_Pessoa`);

--
-- Índices de tabela `telefones`
--
ALTER TABLE `telefones`
  ADD PRIMARY KEY (`ID_contato`),
  ADD KEY `ID_Pessoa` (`ID_Pessoa`);

--
-- AUTO_INCREMENT de tabelas apagadas
--

--
-- AUTO_INCREMENT de tabela `pessoas`
--
ALTER TABLE `pessoas`
  MODIFY `ID_Pessoa` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;
--
-- AUTO_INCREMENT de tabela `telefones`
--
ALTER TABLE `telefones`
  MODIFY `ID_contato` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;
--
-- Restrições para dumps de tabelas
--

--
-- Restrições para tabelas `telefones`
--
ALTER TABLE `telefones`
  ADD CONSTRAINT `Telefones_ibfk_1` FOREIGN KEY (`ID_Pessoa`) REFERENCES `pessoas` (`ID_Pessoa`) ON DELETE CASCADE ON UPDATE CASCADE;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
