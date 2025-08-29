DROP TABLE IF EXISTS menu;
CREATE TABLE menu (
    menuId INT NOT NULL AUTO_INCREMENT,
    itemName varchar(255) NOT NULL,
    itemPrice decimal(7, 2) NOT NULL,
    itemType varchar(31) NOT NULL,
    itemDesc varchar(255),
    PRIMARY KEY(menuId)
);

insert into menu (itemName, itemPrice, itemType, itemDesc) values ("Nacho Average Nachos", 15.99, "Main", "Waffle fries, topped with cheese, bacon, tomato, and green onion, served with a sweet chili sour cream dip");