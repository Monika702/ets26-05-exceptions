package org.campus02.ue.account;

public class NotEnoughMoneyException extends Exception {

  public NotEnoughMoneyException(String message) {
    super(message);
  }

}