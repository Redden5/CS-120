package Week8.Lecture;

import java.util.Objects;

public class Stock {
    private double value;
    private String name;
    private String symbol;

    public Stock() {
        value = 0;
        name = "";
        symbol = "";
    }


    public Stock(double value, String name, String symbol) {
        this.value = value;
        this.name = name;
        this.symbol = symbol;
    }

    public Stock(Stock s) {
        name = s.getName();
        symbol = s.getSymbol();
        value = s.getValue();
    }

    public Stock copyOf() {
        return new Stock(this);
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return name + " " + symbol + " " + value;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Stock s) {
           return caseEquality(s.getName(), name) &&
                   caseEquality(s.getSymbol(), name) &&
                   s.getValue() == value;
        }
        return false;
    }
    private boolean caseEquality(String strOne, String strTwo) {
        if (strOne == strTwo) {
            return true;
        } else if (strOne == null && strTwo != null) {
            return false;
        } else if (strOne != null && strTwo == null) {
            return false;
        } else if (strOne.equalsIgnoreCase(strTwo)) {
            return true;
        }
        return false;
    }

}
