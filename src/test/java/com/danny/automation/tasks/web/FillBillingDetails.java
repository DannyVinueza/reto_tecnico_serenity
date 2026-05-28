package com.danny.automation.tasks.web;

import com.danny.automation.models.CustomerData;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.annotations.Subject;

import static com.danny.automation.ui.pages.CheckoutPageTargets.*;

@Subject("fill in billing details for '#customer'")
public class FillBillingDetails implements Task {

    private final CustomerData customer;

    private FillBillingDetails(CustomerData customer) {
        this.customer = customer;
    }

    public static FillBillingDetails using(CustomerData customer) {
        return new FillBillingDetails(customer);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(customer.getFirstName()).into(BILLING_FIRSTNAME),
                Enter.theValue(customer.getLastName()).into(BILLING_LASTNAME),
                Enter.theValue(customer.getEmail()).into(BILLING_EMAIL),
                Enter.theValue(customer.getTelephone()).into(BILLING_TELEPHONE),
                Enter.theValue(customer.getAddress()).into(BILLING_ADDRESS_1),
                Enter.theValue(customer.getCity()).into(BILLING_CITY),
                Enter.theValue(customer.getPostcode()).into(BILLING_POSTCODE),
                SelectFromOptions.byVisibleText(customer.getCountry()).from(BILLING_COUNTRY),
                SelectFromOptions.byVisibleText(customer.getRegion()).from(BILLING_REGION)
        );
    }
}

