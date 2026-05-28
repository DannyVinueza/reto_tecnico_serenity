package com.danny.automation.ui.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPageTargets {

    private CheckoutPageTargets() {}

    public static final Target GUEST_CHECKOUT_RADIO =
            Target.the("guest checkout radio button")
                  .located(By.cssSelector("input[name='account'][value='guest']"));

    public static final Target BILLING_FIRSTNAME =
            Target.the("billing first name field")
                  .located(By.id("input-payment-firstname"));

    public static final Target BILLING_LASTNAME =
            Target.the("billing last name field")
                  .located(By.id("input-payment-lastname"));

    public static final Target BILLING_EMAIL =
            Target.the("billing email field")
                  .located(By.id("input-payment-email"));

    public static final Target BILLING_TELEPHONE =
            Target.the("billing telephone field")
                  .located(By.id("input-payment-telephone"));

    public static final Target BILLING_ADDRESS_1 =
            Target.the("billing address field")
                  .located(By.id("input-payment-address-1"));

    public static final Target BILLING_CITY =
            Target.the("billing city field")
                  .located(By.id("input-payment-city"));

    public static final Target BILLING_POSTCODE =
            Target.the("billing postcode field")
                  .located(By.id("input-payment-postcode"));

    public static final Target BILLING_COUNTRY =
            Target.the("billing country dropdown")
                  .located(By.id("input-payment-country"));

    public static final Target BILLING_REGION =
            Target.the("billing region dropdown")
                  .located(By.id("input-payment-zone"));

    public static final Target DELIVERY_METHOD_CONTINUE_BUTTON =
            Target.the("delivery method continue button")
                  .located(By.id("button-shipping-method"));

    public static final Target TERMS_AND_CONDITIONS_CHECKBOX =
            Target.the("terms and conditions checkbox")
                  .located(By.cssSelector("input[name='agree']"));

    public static final Target CONFIRM_ORDER_BUTTON =
            Target.the("confirm order button")
                  .located(By.id("button-confirm"));
}
