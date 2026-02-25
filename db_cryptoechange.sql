DROP DATABASE IF EXISTS db_cryptoexchange;
CREATE DATABASE db_cryptoexchange;
USE db_cryptoexchange;

CREATE TABLE Cliente (
  cf CHAR(16) NOT NULL,
  nome VARCHAR(30) NOT NULL,
  cognome VARCHAR(30) NOT NULL,
  telefono VARCHAR(10) NOT NULL,
  PRIMARY KEY (cf)
  );
  
CREATE TABLE UserAccount (
  email VARCHAR(30) NOT NULL,
  pswrd VARCHAR(16) NOT NULL,
  cliente CHAR(16) NOT NULL,
  PRIMARY KEY (email),
  FOREIGN KEY (cliente) REFERENCES cliente(cf) ON UPDATE cascade ON DELETE cascade
);
  
CREATE TABLE CryptoWallet (
  id_wallet VARCHAR(8) NOT NULL,
  walletOwner CHAR(16) NOT NULL,
  PRIMARY KEY (id_wallet, walletOwner),
  FOREIGN KEY (walletOwner) REFERENCES cliente(cf) ON UPDATE cascade ON DELETE cascade
);
  
CREATE TABLE Carta (
  id_carta VARCHAR(16) NOT NULL,
  cardOwner CHAR(16) NOT NULL,
  saldo DOUBLE NOT NULL,
  cashback INT NOT NULL,
  cvv INT NOT NULL,
  dataScadenza DATE NOT NULL,
  nTransazioni INT NOT NULL,
  PRIMARY KEY (id_carta, cardOwner),
  FOREIGN KEY (cardOwner) REFERENCES cliente(cf) ON UPDATE cascade ON DELETE cascade
);

CREATE TABLE Transazione (
  id_transazione VARCHAR(7) NOT NULL,
  importo DOUBLE NOT NULL,
  tipo VARCHAR(16) NOT NULL,
  dataTransazione DATE NOT NULL,
  transactionMaker CHAR(16) NOT NULL,
  PRIMARY KEY (id_transazione),
  FOREIGN KEY (TransactionMaker) REFERENCES carta(id_Carta) ON UPDATE cascade ON DELETE cascade
);

CREATE TABLE Token (
  nome VARCHAR(25) NOT NULL,
  valore DOUBLE NOT NULL,
  circulationSupply BIGINT NOT NULL,
  capitalizzazione BIGINT NOT NULL,
  PRIMARY KEY (nome)
);

CREATE TABLE TransazioneCrypto (
  id_transazioneCrypto VARCHAR(7) NOT NULL,
  quantita DOUBLE NOT NULL,
  prezzoAcquisto DOUBLE NOT NULL,
  token VARCHAR(25) NOT NULL,
  wallet VARCHAR(8) NOT NULL,
  tipo VARCHAR(10) NOT NULL,
  PRIMARY KEY (id_transazioneCrypto),
  FOREIGN KEY (id_transazioneCrypto) REFERENCES Transazione(id_transazione) ON UPDATE cascade ON DELETE cascade,
  FOREIGN KEY (token) REFERENCES Token(nome) ON UPDATE cascade ON DELETE cascade,
  FOREIGN KEY (wallet) REFERENCES CryptoWallet(id_wallet) ON UPDATE cascade ON DELETE cascade
);
  
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(BTC) Bitcoin', '38559', '18953050', '7.30945E+11');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(ETH) Ethereum', '2795', '119511079', '3.34393E+11');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(BNB) Binance coin', '370.12', '165116761', '61118151168');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(ADA) Cardano', '1.05', '33592707000', '35280274870');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(SOL) Solana', '99.97', '317331191', '31771083432');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(XRP) Ripple', '0.7795', '37299220040', '47832461678');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(LUNA) Terra', '50.23', '401344611', '20160141216');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(CRO) Crypto.com Coin', '0.4515', '25263013692', '11406264501');
INSERT INTO `db_cryptoexchange`.`token` (`nome`, `valore`, `circulationSupply`, `capitalizzazione`) VALUES ('(DOGE) Dogecoin', '0.136', '1.32671E+11', '18567975925');