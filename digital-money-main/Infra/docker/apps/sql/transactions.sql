USE transactions_db;

CREATE TABLE IF NOT EXISTS `transferences` (
    `id` BIGINT NOT NULL, 
    `origin_account` VARCHAR(22) NOT NULL,
    `destiny_account` VARCHAR(22) NOT NULL,
    `date` DATETIME NOT NULL,
    `description` VARCHAR(250) NOT NULL,
    `amount` DECIMAL(20,2) NOT NULL,
    `user_id` VARCHAR(45) NOT NULL,
    PRIMARY KEY (`id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS `debins` (
    `id` BIGINT NOT NULL,
    `debit_card_number` BIGINT NOT NULL,
    `destiny_account` VARCHAR(22) NOT NULL,
    `date` DATETIME NOT NULL,
    `description` VARCHAR(250) NOT NULL,
    `amount` DECIMAL(20,2) NOT NULL,
    `user_id` VARCHAR(45) NOT NULL,
    PRIMARY KEY (`id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;

INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025396, '8403857375940353830475', '2738439378273047582047', '2022-12-01 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025391, '8403857375940353830475', '2738439378273047582047', '2022-12-01 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025392, '8403857375940353830475', '2738439378273047582047', '2022-12-02 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025393, '8403857375940353830475', '2738439378273047582047', '2022-12-03 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025394, '8403857375940353830475', '2738439378273047582047', '2022-12-04 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025395, '8403857375940353830475', '2738439378273047582047', '2022-12-05 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025397, '8403857375940353830475', '2738439378273047582047', '2022-12-06 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025398, '8403857375940353830475', '2738439378273047582047', '2022-12-07 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `transferences` (`id`, `origin_account`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025399, '8403857375940353830475', '2738439378273047582047', '2022-12-09 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025396, 8237492930374, '2738439378273047582047', '202-12-08 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025397, 8237492930374, '2738439378273047582047', '202-11-08 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025398, 8237492930374, '2738439378273047582047', '202-11-09 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025399, 8237492930374, '2738439378273047582047', '202-11-18 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025390, 8237492930374, '2738439378273047582047', '202-11-19 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 
INSERT INTO `debins` (`id`, `debit_card_number`,`destiny_account`,`date`,`description`,`amount`, `user_id`) VALUES (6901726822950025391, 8237492930374, '2738439378273047582047', '202-11-20 13:17:17', 'test transferences', '50.00', '34869d1e-4f17-4760-aabb-fedeac3265b7'); 