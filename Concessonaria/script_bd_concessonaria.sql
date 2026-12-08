-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema bd_concessionaria
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema bd_concessionaria
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `bd_concessionaria` DEFAULT CHARACTER SET utf8 ;
USE `bd_concessionaria` ;

-- -----------------------------------------------------
-- Table `bd_concessionaria`.`marca`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_concessionaria`.`marca` (
  `id_marca` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NULL,
  PRIMARY KEY (`id_marca`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `bd_concessionaria`.`categoria`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_concessionaria`.`categoria` (
  `id_categoria` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NULL,
  PRIMARY KEY (`id_categoria`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `bd_concessionaria`.`carro`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_concessionaria`.`carro` (
  `id_carro` INT NOT NULL AUTO_INCREMENT,
  `ano` INT NULL,
  `valor` DECIMAL(7,2) NULL,
  `modelo` VARCHAR(45) NULL,
  `id_marca` INT NOT NULL,
  `id_categoria` INT NOT NULL,
  PRIMARY KEY (`id_carro`),
  INDEX `fk_carro_concessionaria1_idx` (`id_marca` ASC) VISIBLE,
  INDEX `fk_carro_categoria1_idx` (`id_categoria` ASC) VISIBLE,
  CONSTRAINT `fk_carro_concessionaria1`
    FOREIGN KEY (`id_marca`)
    REFERENCES `bd_concessionaria`.`marca` (`id_marca`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_carro_categoria1`
    FOREIGN KEY (`id_categoria`)
    REFERENCES `bd_concessionaria`.`categoria` (`id_categoria`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `bd_concessionaria`.`acessorio`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_concessionaria`.`acessorio` (
  `id_acessorio` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NULL,
  `valor` DECIMAL(4,2) NULL,
  PRIMARY KEY (`id_acessorio`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `bd_concessionaria`.`acessorio_carro`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_concessionaria`.`acessorio_carro` (
  `id_acessorio` INT NOT NULL,
  `id_carro` INT NOT NULL,
  PRIMARY KEY (`id_acessorio`, `id_carro`),
  INDEX `fk_acessorio_has_carro_carro1_idx` (`id_carro` ASC) VISIBLE,
  INDEX `fk_acessorio_has_carro_acessorio_idx` (`id_acessorio` ASC) VISIBLE,
  CONSTRAINT `fk_acessorio_has_carro_acessorio`
    FOREIGN KEY (`id_acessorio`)
    REFERENCES `bd_concessionaria`.`acessorio` (`id_acessorio`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_acessorio_has_carro_carro1`
    FOREIGN KEY (`id_carro`)
    REFERENCES `bd_concessionaria`.`carro` (`id_carro`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
