package restassured;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestAssuredExample {

    public static void main(String[] args) {
        // Base URL of the API
    	String token ="qegrggthth";
        String baseUrl = "http://65.1.225.157:5577/card/payments";
        
        String currentDate = "2024-09-26T15:52:45.137Z";
        String nextDate = "2024-09-26T15:52:45.137Z";
        String externalReferenceID = "PRACTISEEXTERNAL1";
        String TID5 = "111089";

        // JSON payload for the POST request
        String requestBody = "{\n" +
                "    \"paymentObject\": {\n" +
                "        \"externalReferenceId\": \"" + externalReferenceID + "\",\n" +
                "        \"action\": \"SALE\",\n" +
                "        \"channel\": \"VT\",\n" +
                "        \"workFlows\": [\"TOK\"],\n" +
                "        \"paymentType\": \"CARD\",\n" +
                "        \"createdOn\": \"" + currentDate + "\",\n" +
                "        \"transactionDate\": \"" + currentDate + "\",\n" +
                "        \"confirmationMethod\": \"automatic\",\n" +
                "        \"canceledOn\": null,\n" +
                "        \"cancellationReason\": null,\n" +
                "        \"capturedOn\": null,\n" +
                "        \"returnedOn\": null,\n" +
                "        \"platform\": \"WEB\",\n" +
                "        \"lane\": null,\n" +
                "         \"amount\": {\n" +
                "            \"authAmount\": null,\n" +
                "            \"captureAmount\": 12.00,\n" +
                "            \"refundAmount\": null,\n" +
                "            \"otherAmount\": null,\n" +
                "            \"originalAuthAmt\": null\n" +
                "        },\n" +
                "        \"currency\": \"840\",\n" +
                "        \"fee\": {\n" +
                "            \"convenienceFeeAmount\": null,\n" +
                "            \"shippingCharges\": null,\n" +
                "            \"surchargeAmount\": null\n" +
                "         }\n" +
                "    },\n" +
                "    \"transaction\": {\n" +
                "        \"transactionId\": null,\n" +
                "        \"mid\": null,\n" +
                "        \"tid\": \"" + TID5 + "\",\n" +
                "        \"transactionSequenceNumber\": \"0002\",\n" +
                "        \"transactionCode\": \"CARD_NOT_PRESENT\",\n" +
                "        \"cardholderVerificationCode\": \"CARD_NOT_PRESENT\",\n" +
                "        \"transactionDataSource\": \"MANUAL_ENTRY_NO_TERMINAL\",\n" +
                "        \"chipConditionCode\": null,\n" +
                "        \"posDataCode\": \"600450S00130\",\n" +
                "        \"posEnvironment\": null,\n" +
                "        \"motoIndicator\": 7,\n" +
                "        \"cardHolderData\": null,\n" +
                "        \"customerTrack2Data\": null,\n" +
                "        \"cardInputType\": \"MANUALENTRY\",\n" +
                "        \"tlvData\": null,\n" +
                "        \"dynamicDescriptor\": null,\n" +
                "        \"emailReceipt\": null,\n" +
                "        \"invoiceId\": null,\n" +
                "        \"shippingDate\": null,\n" +
                "        \"fingerprint\": null,\n" +
                "        \"fmsRequestId\": null,\n" +
                "        \"fmsResponse\": null,\n" +
                "        \"fmsScore\": null,\n" +
                "        \"responseCode\": null,\n" +
                "        \"responseMessage\": null,\n" +
                "        \"authorizationNumber\": null,\n" +
                "        \"networkReferenceNbr\": null,\n" +
                "        \"batchId\": null,\n" +
                "        \"avsResponse\": null,\n" +
                "        \"cvcResponse\": null,\n" +
                "        \"location\": null\n" +
                "    },\n" +
                "    \"payment\": {\n" +
                "        \"cardType\": \"CREDIT_CARD\",\n" +
                "        \"cardNumber\": \"4ae0a51a71013e30748f13538952cc3f59ef029a2e284e9542feb45542f27a4c7f4b66e0b4f7ea1e8823d02abfe2fb7aa96331e4314d9193421e2e2fc54e02f0\",\n" +
                "        \"cardholderName\": \"Erin Baker\",\n" +
                "        \"cardAVS\": {\n" +
                "            \"addressLine\": \"8320\",\n" +
                "            \"city\": \"Tempe\",\n" +
                "            \"state\": \"AZ\",\n" +
                "            \"postalCode\": \"85284\"\n" +
                "        },\n" +
                "        \"cardExpirationYear\": \"246ef295f2d968f25b5e27c61b01a46d25c6709169768eea8d7243e907eb95c0d0d514cc040bbbf8f45f0009075ea6a6cc52599b0014f2bbdd0ff90071e87a16\",\n" +
                "        \"cardExpirationMonth\": \"5016462bfc871793c92221ad3be81ab263a6784644bc78c81bbe3777d6bd64fe986c82fbe278651964e9230e5ba7a9eff417ae3cb482a60eada9cb9e51b47948\",\n" +
                "        \"cardCVV2\": \"b596101af4758558351b382404fbe7a0223ff00bc9944c1e4930009bbf638f146bd4263fac77fbd4e9a6e83473cc1686ab1c0800584c4e7522becdae9770d586\",\n" +
                "        \"cardCVC\": null,\n" +
                "        \"cardCountry\": null,\n" +
                "        \"maskedCard\": null,\n" +
                "        \"industryCode\" : null,\n" +
                "        \"debitPin\": null,\n" +
                "        \"debitKSN\": null,\n" +
                "        \"ebtVoucher\": null,\n" +
                "        \"savePaymentDetails\": null,\n" +
                "        \"splitPayment\": null,\n" +
                "        \"splitPaymentAmount\": null,\n" +
                "        \"splitPaymentStartDate\": null,\n" +
                "        \"splitPaymentEndDate\": null\n" +
                "    },\n" +
                "    \"customer\": {\n" +
                "        \"customerName\": \"Erin Baker\",\n" +
                "        \"customerID\": \"1211\",\n" +
                "        \"billingAddress1\": \"8320 S HARDY DRIVE\",\n" +
                "        \"billingCity\": \"TEMPE\",\n" +
                "        \"billingState\": \"AZ\",\n" +
                "        \"billingPostalCode\": \"85284\",\n" +
                "        \"shippingName\": null,\n" +
                "        \"shippingAddress1\": null,\n" +
                "        \"shippingCity\": null,\n" +
                "        \"shippingState\": \"AZ\",\n" +
                "        \"shippingPostalCode\": \"85284\",\n" +
                "        \"email\": \"soumadipIndra@rssoftware.co.in\",\n" +
                "        \"phone\": \"4803333333\",\n" +
                "        \"customerTransMetadata\": \"customerTransMetaData\"\n" +
                "    },\n" +
                "    \"lodging\": {\n" +
                "        \"roomNumber\": \"1008\",\n" +
                "        \"name\": \"Erin Baker\",\n" +
                "        \"folioNumber\": \"123456\",\n" +
                "        \"dailyRoomRate\": 5.00,\n" +
                "        \"roomTaxAmount\": 1.00,\n" +
                "        \"lodgingType\": \"H100\",\n" +
                "        \"checkInDate\": \"" + currentDate + "\",\n" +
                "        \"checkOutDate\": \"" + nextDate + "\",\n" +
                "        \"daysVisited\": 2,\n" +
                "        \"extraCharges\": \"4\",\n" +
                "        \"extraChargeAmount\": 1.00\n" +
                "    }\n" +
                "}";

        // Triggering the POST request
        Response response = RestAssured.given()
        		.header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json") // Set content type
                .body(requestBody) // Attach the request body
                .post(baseUrl); // Send POST request

        // Validate the status code
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        if (statusCode == 200) {
            System.out.println("POST request was successful!");
        } else {
            System.out.println("POST request failed.");
        }

        // Print the response
        String responseBody = response.getBody().asString();
        System.out.println("Response Body: " + responseBody);
    }
}

