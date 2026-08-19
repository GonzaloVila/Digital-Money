USE cards_db;

CREATE TABLE IF NOT EXISTS `cards` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `account_id` BIGINT NOT NULL,
  `cvv` VARCHAR(255) NULL DEFAULT NULL,
  `date_expired` VARCHAR(255) NOT NULL,
  `dni` BIGINT NOT NULL,
  `company` VARCHAR(255) NULL DEFAULT NULL,
  `number` VARCHAR(255) NULL DEFAULT NULL,
  `type` VARCHAR(255) NULL DEFAULT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb3;

INSERT INTO `cards` (`id`,`account_id`,`cvv`,`date_expired`,`dni`, `company`,`number`,`type`) VALUES (1, 1, '566', '11-2023', 12334536, 'VISA', '12340202392932246', 'debit');