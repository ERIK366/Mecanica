-- Execute no banco Railway antes de publicar a versão v5 da aplicação.
-- Corrige o nome da coluna que foi criada com um espaço no início.
USE `railway`;

ALTER TABLE `tbl_pagamento`
CHANGE COLUMN ` acrescimo` `acrescimo` DOUBLE DEFAULT NULL;
