//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import companies.Company;
import companies.deal.Deal;
import companies.deal.Expenditure;
import companies.deal.Sale;
import companies.taxes.Tax6;
import companies.taxes.Tax15;

public class Main {
    public static void main(String[] args) {
        Company company = new Company("Вкусвилл", new Tax6());

//        company.shiftMoney(500);
//        company.shiftMoney(-200);
//        company.shiftMoney(450);
//        company.payTaxes();
//
//        company.setTaxSystem(new Tax15());
//        company.shiftMoney(600);
//        company.shiftMoney(-250);
//        company.shiftMoney(400);
//        company.payTaxes();

        company.applyDeals(new Deal[]{
                new Sale("Бананы", 300),
                new Expenditure("Бананы",200 ),
                new Sale("Бананы", 500)
        });
        company.setTaxSystem(new Tax15());
        company.applyDeals(new Deal[]{
                new Sale("Бананы", 300),
                new Expenditure("Яблоки", 200),
                new Sale("Бананы", 500)
        });


    }
}