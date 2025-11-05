package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Portfolio {
    private List<Valuable> assets;

    public Portfolio() {
        this.assets = new ArrayList<>();
    }

    public void addAsset(Valuable asset) {
        assets.add(asset);
    }

    public double getValue() {
        double total = 0;
        for (Valuable asset : assets) {
            total += asset.getValue();
        }
        return total;
    }

    public Valuable getMostValuable() {
        if (assets.isEmpty()){
            return null;
        }

        return Collections.max(assets, Comparator.comparingDouble(Valuable::getValue));

    }




    public Valuable getLeastValuable() {
        if (assets.isEmpty()){
            return null;
        }

        return  Collections.min(assets, Comparator.comparingDouble(Valuable::getValue));

    }
}