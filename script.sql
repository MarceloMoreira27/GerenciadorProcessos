/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  Marcelo e Ritthy
 * Created: 1 de jul. de 2026
 */

CREATE DATABASE IF NOT EXISTS gerenciadorProcessos;

 -- drOP DATABASE gerenciador_processos;

USE gerenciadorProcessos;

CREATE TABLE usuario (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE, 
    senha VARCHAR(100) NOT NULL,
    cargoEnum VARCHAR(30) NOT NULL    
);

-- Agora os nomes das colunas batem perfeitamente!
INSERT INTO usuario (nome, email, senha, cargoEnum) VALUES
('Carlos Ferreira', 'ferreira@Tec', '123', 'TECNICO'),
('Lucas Costa', 'costa@Proj', '123', 'PROJETISTA'),
('Marcelo Moreira', 'moreira@Ferram', '123', 'FERRAMENTEIRO');


CREATE TABLE ordem(
	 id INT NOT NULL AUTO_INCREMENT PRIMARY key,
	 numeroOrdem VARCHAR(150) UNIQUE NOT NULL,
     nomeProjeto VARCHAR(150) NOT NULL,
     dataInicio DATE,
	 statusOrdemEum VARCHAR(30)
);


CREATE TABLE operacao(
	 id INT NOT NULL PRIMARY key AUTO_INCREMENT,
     opNumero VARCHAR(100) not null, 
     txtBreve VARCHAR(100) not null,
     statusOperacaoEnum  VARCHAR(30) not null,
     dataFinal DATE,
     ordemId int not null,
     FOREIGN KEY( ordemId) REFERENCES ordem(id) ON DELETE CASCADE
     
);

-- =========================================================================
-- 1. INSERIRINDO 3 ORDENS
-- =========================================================================
INSERT INTO ordem ( numeroOrdem , nomeProjeto, dataInicio, statusOrdemEum) VALUES 
('8800011654', 'Suporte de Carga Prensa 03', '2026-06-06', 'ANDAMENTO'),
('7000011655', 'Eixo Central Misturador', '2026-06-07', 'CANCELADO'),
('9200015656', 'Carenagem de Segurança NR12', '2026-06-05', 'CONCLUIDO');


-- 1. Operações da Ordem 1 (ordemId = 1) -> Status da ordem é 'ANDAMENTO'
-- (Aqui as operações podem ter status variados pois o projeto está rolando)
INSERT INTO operacao (opNumero,txtBreve, statusOperacaoEnum, dataFinal, ordemId) VALUES 
('1','Corte de vigas U de 6 polegadas', 'CONCLUIDO', '2026-06-06', 1),
('2','Furação da base para parafusos', 'ANDAMENTO', NULL, 1),
('3','Soldagem MIG dos reforços', 'ANDAMENTO', NULL, 1),
('4','Pintura eletrostática', 'ANDAMENTO', NULL, 1);
 

-- 2. Operações da Ordem 2 (ordemId = 2) -> Status da ordem é 'CANCELADO'
-- (SE a ordem for canselada as operações também são)
INSERT INTO operacao (opNumero,txtBreve, statusOperacaoEnum, dataFinal, ordemId) VALUES 
('1','Torneamento bruto do tarugo', 'CANCELADO', '2026-06-07', 2),
('2','Fresa de rasgos de chaveta', 'CANCELADO', '2026-06-07', 2),
('3','Tratamento térmico', 'CANCELADO', '2026-06-07', 2),
('4','Retífica de precisão', 'CANCELADO', '2026-06-07', 2);

-- 3. Operações da Ordem 3 (ordemId = 3) -> Status da ordem é 'CONCLUIDO'
-- (Pode ter operações canceladas no meio do processo)
INSERT INTO operacao (opNumero,txtBreve, statusOperacaoEnum, dataFinal, ordemId) VALUES 
('1','Corte a laser de chapas', 'CONCLUIDO', '2026-06-05', 3),
('2','Dobra em prensa CNC', 'CANCELADO', '2026-06-05', 3),
('3','Montagem dos trincos', 'CONCLUIDO', '2026-06-06', 3);


SELECT 
	o.numeroOrdem , 
    o.nomeProjeto , 
    op.opNumero ,
    op.txtBreve,
    op.dataFinal,
    op.statusOperacaoEnum AS Status
FROM operacao op
INNER JOIN ordem o ON op.ordemId = o.id
WHERE o.numeroOrdem = '8800011654'
ORDER BY op.opNumero ASC; 





