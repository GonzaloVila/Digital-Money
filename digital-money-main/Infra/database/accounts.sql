CREATE TABLE IF NOT EXISTS `dh_money`.`accounts` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `alias` VARCHAR(45) NOT NULL,
    `cvu` VARCHAR(23) NOT NULL,
    `available_amount` DECIMAL(20,2) NOT NULL,
    `user_id` INT NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE INDEX `alias_UNIQUE` (`alias` ASC) VISIBLE,
    UNIQUE INDEX `cvu_UNIQUE` (`cvu` ASC) VISIBLE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS `dh_money`.`transactions` (
    `account_id` INT NOT NULL,
    `amount` DECIMAL(20,2) NOT NULL,
    `date` DATETIME NOT NULL,
    `description` VARCHAR(100) NULL DEFAULT NULL,
    `destination` VARCHAR(23) NOT NULL,
    `id` INT NOT NULL AUTO_INCREMENT,
    `origin` VARCHAR(23) NOT NULL,
    `type` VARCHAR(15) NOT NULL,
    PRIMARY KEY (`id`),
    INDEX `account_id_idx` (`account_id` ASC) VISIBLE,
    CONSTRAINT `account_id`
    FOREIGN KEY (`account_id`)
    REFERENCES `dh_money`.`accounts` (`id`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS  `random_words` (
    `id` int NOT NULL AUTO_INCREMENT,
    `word` varchar(45) DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `id_UNIQUE` (`id`),
    UNIQUE KEY `word_UNIQUE` (`word`)
) ENGINE=InnoDB AUTO_INCREMENT=102 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `dh_money`.`accounts` (`alias`, `cvu`, `available_amount`, `user_id`) VALUES ('alias1', 'cvu1', '100.00', '1');
INSERT INTO `dh_money`.`accounts` (`alias`, `cvu`, `available_amount`, `user_id`) VALUES ('alias2', 'cvu2', '200.00', '2');

INSERT INTO `dh_money`.`transactions` (`account_id`, `amount`, `date`, `description`, `destination`, `origin`, `type`) VALUES ('1', '50.00', '2022-11-03', 'desc1', 'cvu2', 'cvu1', 'ingreso');
INSERT INTO `dh_money`.`transactions` (`account_id`, `amount`, `date`, `description`, `destination`, `origin`, `type`) VALUES ('2', '20.0', '2022-10-04', 'desc2', 'cvu1', 'cvu2', 'egreso');

INSERT INTO `dh_money`.`random_words` (`word`) VALUES("house");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("tree");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("bee");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("table");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("paper");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("orange");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("cat");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("bottle");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("hammer");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("chair");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("headphone");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("telephone");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("glass");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("almond");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("umbrella");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("toy");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("plastic");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("mouse");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("motorcycle");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("pant");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("ash");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("person");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("leg");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("bone");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("field");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("music");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("light");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("water");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("horse");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("fruit");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("hat");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("rice");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("day");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("week");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("night");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("space");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("planet");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("thunder");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("cloud");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("rain");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("sky");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("ice");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("salt");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("sugar");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("heart");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("market");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("ticket");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("hotel");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("building");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("park");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("window");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("nail");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("screw");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("needle");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("bag");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("camera");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("key");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("framework");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("mirror");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("gold");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("silver");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("scarf");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("watermelon");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("shoe");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("route");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("train");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("card");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("leave");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("color");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("violet");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("blue");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("coffee");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("school");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("figure");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("element");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("science");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("history");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("ball");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("four");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("hand");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("belt");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("wheel");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("bicycle");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("handle");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("sword");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("fork");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("cookie");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("cow");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("sock");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("banana");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("screen");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("potato");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("mattress");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("duck");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("plant");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("sand");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("column");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("scissor");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("piano");
INSERT INTO `dh_money`.`random_words` (`word`) VALUES("seven");