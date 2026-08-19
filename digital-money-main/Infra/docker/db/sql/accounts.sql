USE accounts_db;

CREATE TABLE IF NOT EXISTS `accounts` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `alias` VARCHAR(45) NOT NULL,
    `cvu` VARCHAR(23) NOT NULL,
    `available_amount` DECIMAL(20,2) NOT NULL,
    `user_id` VARCHAR(150) NOT NULL,
    `status` VARCHAR(20) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE INDEX `alias_UNIQUE` (`alias` ASC) VISIBLE,
    UNIQUE INDEX `cvu_UNIQUE` (`cvu` ASC) VISIBLE)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8mb4
    COLLATE = utf8mb4_0900_ai_ci;

CREATE TABLE IF NOT EXISTS  `random_words` (
    `id` int NOT NULL AUTO_INCREMENT,
    `word` varchar(45) DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `id_UNIQUE` (`id`),
    UNIQUE KEY `word_UNIQUE` (`word`)) 
    ENGINE=InnoDB 
    DEFAULT CHARSET=utf8mb4 
    COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO `accounts` (`alias`, `cvu`, `available_amount`, `user_id`, `status`) VALUES ('cisco.weave.dunt', '8403857375940353830475', '100.00', '0a36da13-e7d6-44d6-9066-83608e52689e', 'active');
INSERT INTO `accounts` (`alias`, `cvu`, `available_amount`, `user_id`, `status`) VALUES ('cat.bottle.pant', '2738439378273047582047', '200.00', '255a8bb2-ff8f-4364-9a40-72561040af60', 'active');

INSERT INTO `random_words` (`word`) VALUES("house");
INSERT INTO `random_words` (`word`) VALUES("tree");
INSERT INTO `random_words` (`word`) VALUES("bee");
INSERT INTO `random_words` (`word`) VALUES("table");
INSERT INTO `random_words` (`word`) VALUES("paper");
INSERT INTO `random_words` (`word`) VALUES("orange");
INSERT INTO `random_words` (`word`) VALUES("cat");
INSERT INTO `random_words` (`word`) VALUES("bottle");
INSERT INTO `random_words` (`word`) VALUES("hammer");
INSERT INTO `random_words` (`word`) VALUES("chair");
INSERT INTO `random_words` (`word`) VALUES("headphone");
INSERT INTO `random_words` (`word`) VALUES("telephone");
INSERT INTO `random_words` (`word`) VALUES("glass");
INSERT INTO `random_words` (`word`) VALUES("almond");
INSERT INTO `random_words` (`word`) VALUES("umbrella");
INSERT INTO `random_words` (`word`) VALUES("toy");
INSERT INTO `random_words` (`word`) VALUES("plastic");
INSERT INTO `random_words` (`word`) VALUES("mouse");
INSERT INTO `random_words` (`word`) VALUES("motorcycle");
INSERT INTO `random_words` (`word`) VALUES("pant");
INSERT INTO `random_words` (`word`) VALUES("ash");
INSERT INTO `random_words` (`word`) VALUES("person");
INSERT INTO `random_words` (`word`) VALUES("leg");
INSERT INTO `random_words` (`word`) VALUES("bone");
INSERT INTO `random_words` (`word`) VALUES("field");
INSERT INTO `random_words` (`word`) VALUES("music");
INSERT INTO `random_words` (`word`) VALUES("light");
INSERT INTO `random_words` (`word`) VALUES("water");
INSERT INTO `random_words` (`word`) VALUES("horse");
INSERT INTO `random_words` (`word`) VALUES("fruit");
INSERT INTO `random_words` (`word`) VALUES("hat");
INSERT INTO `random_words` (`word`) VALUES("rice");
INSERT INTO `random_words` (`word`) VALUES("day");
INSERT INTO `random_words` (`word`) VALUES("week");
INSERT INTO `random_words` (`word`) VALUES("night");
INSERT INTO `random_words` (`word`) VALUES("space");
INSERT INTO `random_words` (`word`) VALUES("planet");
INSERT INTO `random_words` (`word`) VALUES("thunder");
INSERT INTO `random_words` (`word`) VALUES("cloud");
INSERT INTO `random_words` (`word`) VALUES("rain");
INSERT INTO `random_words` (`word`) VALUES("sky");
INSERT INTO `random_words` (`word`) VALUES("ice");
INSERT INTO `random_words` (`word`) VALUES("salt");
INSERT INTO `random_words` (`word`) VALUES("sugar");
INSERT INTO `random_words` (`word`) VALUES("heart");
INSERT INTO `random_words` (`word`) VALUES("market");
INSERT INTO `random_words` (`word`) VALUES("ticket");
INSERT INTO `random_words` (`word`) VALUES("hotel");
INSERT INTO `random_words` (`word`) VALUES("building");
INSERT INTO `random_words` (`word`) VALUES("park");
INSERT INTO `random_words` (`word`) VALUES("window");
INSERT INTO `random_words` (`word`) VALUES("nail");
INSERT INTO `random_words` (`word`) VALUES("screw");
INSERT INTO `random_words` (`word`) VALUES("needle");
INSERT INTO `random_words` (`word`) VALUES("bag");
INSERT INTO `random_words` (`word`) VALUES("camera");
INSERT INTO `random_words` (`word`) VALUES("key");
INSERT INTO `random_words` (`word`) VALUES("framework");
INSERT INTO `random_words` (`word`) VALUES("mirror");
INSERT INTO `random_words` (`word`) VALUES("gold");
INSERT INTO `random_words` (`word`) VALUES("silver");
INSERT INTO `random_words` (`word`) VALUES("scarf");
INSERT INTO `random_words` (`word`) VALUES("watermelon");
INSERT INTO `random_words` (`word`) VALUES("shoe");
INSERT INTO `random_words` (`word`) VALUES("route");
INSERT INTO `random_words` (`word`) VALUES("train");
INSERT INTO `random_words` (`word`) VALUES("card");
INSERT INTO `random_words` (`word`) VALUES("leave");
INSERT INTO `random_words` (`word`) VALUES("color");
INSERT INTO `random_words` (`word`) VALUES("violet");
INSERT INTO `random_words` (`word`) VALUES("blue");
INSERT INTO `random_words` (`word`) VALUES("coffee");
INSERT INTO `random_words` (`word`) VALUES("school");
INSERT INTO `random_words` (`word`) VALUES("figure");
INSERT INTO `random_words` (`word`) VALUES("element");
INSERT INTO `random_words` (`word`) VALUES("science");
INSERT INTO `random_words` (`word`) VALUES("history");
INSERT INTO `random_words` (`word`) VALUES("ball");
INSERT INTO `random_words` (`word`) VALUES("four");
INSERT INTO `random_words` (`word`) VALUES("hand");
INSERT INTO `random_words` (`word`) VALUES("belt");
INSERT INTO `random_words` (`word`) VALUES("wheel");
INSERT INTO `random_words` (`word`) VALUES("bicycle");
INSERT INTO `random_words` (`word`) VALUES("handle");
INSERT INTO `random_words` (`word`) VALUES("sword");
INSERT INTO `random_words` (`word`) VALUES("fork");
INSERT INTO `random_words` (`word`) VALUES("cookie");
INSERT INTO `random_words` (`word`) VALUES("cow");
INSERT INTO `random_words` (`word`) VALUES("sock");
INSERT INTO `random_words` (`word`) VALUES("banana");
INSERT INTO `random_words` (`word`) VALUES("screen");
INSERT INTO `random_words` (`word`) VALUES("potato");
INSERT INTO `random_words` (`word`) VALUES("mattress");
INSERT INTO `random_words` (`word`) VALUES("duck");
INSERT INTO `random_words` (`word`) VALUES("plant");
INSERT INTO `random_words` (`word`) VALUES("sand");
INSERT INTO `random_words` (`word`) VALUES("column");
INSERT INTO `random_words` (`word`) VALUES("scissor");
INSERT INTO `random_words` (`word`) VALUES("piano");
INSERT INTO `random_words` (`word`) VALUES("seven");