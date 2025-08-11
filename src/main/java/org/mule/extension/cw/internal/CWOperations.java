package org.mule.extension.cw.internal;

import static org.mule.runtime.extension.api.annotation.param.MediaType.ANY;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.mule.runtime.extension.api.annotation.values.OfValues;

import com.ztensor.datacrypt.KeyContext;

import org.mule.runtime.extension.api.annotation.param.display.DisplayName;
import org.mule.runtime.extension.api.annotation.param.display.Password;
import org.mule.runtime.extension.api.annotation.param.display.Placement;
import org.mule.runtime.extension.api.annotation.param.Parameter;
import org.mule.runtime.extension.api.annotation.connectivity.ConnectionProviders;
import org.mule.runtime.extension.api.annotation.values.OfValues;

import org.mule.runtime.extension.api.annotation.Alias;
import org.mule.runtime.extension.api.annotation.Expression;
import org.mule.runtime.extension.api.annotation.param.MediaType;
import org.mule.runtime.extension.api.annotation.param.Optional;
import org.mule.runtime.extension.api.annotation.param.Config;
import org.mule.runtime.extension.api.annotation.param.Connection;
import org.mule.runtime.api.meta.ExpressionSupport;
//import io.cipherworks.cwdatacrypt.*;
//import io.cipherworks.util.*;
//import io.cipherworks.util.JsonDataCrypt;

import com.ztensor.datacrypt.*;
import com.ztensor.util.json.JsonDataCrypt;



/**
 * This class is a container for operations, every public method in this class will be taken as an extension operation.
 */
public class CWOperations {

	private static String versionTag = "v2.0.12";
  /**
   * Example of an operation that uses the configuration and a connection instance to perform some action.
   */
/*  @MediaType(value = ANY, strict = false)
  public String retrieveInfo(@Config CWConfiguration configuration, @Connection CWConnection connection){
    return "Using Configuration ["  + "] with Connection id [" + connection.getId() + "]";
  }
*/
  /**
   * Example of a simple operation that receives a string parameter and returns a new string message that will be set on the payload.
   */
  /*@Parameter
  @DisplayName("Data Type")
  @OfValues(CWTypeProvider.class)
  private String cwType;
    
  @Parameter
  @Alias("Value")
  @Expression(org.mule.runtime.api.meta.ExpressionSupport.SUPPORTED)
  private String plainText;

  @Parameter
  @Alias("Tweak")
  @Expression(org.mule.runtime.api.meta.ExpressionSupport.SUPPORTED)
  private String tweak;*/

  @MediaType(value = ANY, strict = false)
  @Alias("Encrypt")
  public String encrypt(@Config CWConfiguration configuration,
		  @DisplayName("Data Type") @OfValues(CWTypeProvider.class) String dataType,
		  @DisplayName("Value") @Expression(ExpressionSupport.SUPPORTED) String value,
		  @DisplayName("Tweak") @Expression(ExpressionSupport.SUPPORTED) String tweak) 
  {
    //return plainText.toUpperCase() + cwType + ":" + configuration.getEncryptionKey() + ":" + configuration.getLicenseKey();
    String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind Encrypt" );    	

    try {
    KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
    if ( dataType.contentEquals("Phone Number") ) {
    	    PhoneNumber ph = new PhoneNumber(kc);
    		response = ph.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("Person Name") ) {
  	    	PersonNameNice phn = new PersonNameNice(kc);
  			response = phn.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("Street Address") ) {
  			StreetAddress sa = new StreetAddress(kc);
			response = sa.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("Street Address Nice") ) {
  	    	StreetAddressNice san = new StreetAddressNice(kc);
			response = san.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("Date (MM/dd/yyyy)") ) {
  			DateNice dtNice = new DateNice(kc);
			response = dtNice.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("DateTime (MM/dd/yyyy HH:mm:ss)") ) {
  	    	DateTimeNice dtmNice = new DateTimeNice(kc);
			response = dtmNice.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("IP Address (v4)") ) {
  	    	IPAddress ip = new IPAddress(kc);
			response = ip.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("GPS") ) {
  			GPSCoordinate gps = new GPSCoordinate(kc);
			response = gps.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("UPC-A") ) {
  	    	UPC upc = new UPC(kc);
			response = upc.encrypt(value, tweak);
  	} else if ( dataType.contentEquals("Credit Card Number") ) {
  			CreditCardNumber ccn = new CreditCardNumber(kc);
			response = ccn.encrypt(value, tweak);
 	} else if ( dataType.contentEquals("SSN") ) {
 	    	SSN ssn = new SSN(kc);
 	    	response = ssn.encrypt(value, tweak);
 	} else if ( dataType.contentEquals("Currency Amount") ) {
 	    CurrencyAmount amount = new CurrencyAmount(kc);
	    	response = amount.encrypt(value, tweak);
 	} else if ( dataType.contentEquals("Email Address") ) {
 	    	EmailAddress ea = new EmailAddress(kc);
	    	response = ea.encrypt(value, tweak);
	} else {
		response = "ERROR::Unknown Type";
	}
    }
    catch (Exception e) {
    	System.out.println("Excception in Connector " + e);
    	e.printStackTrace();
    }
    return response;
  }

  @MediaType(value = ANY, strict = false)
  @Alias("decrypt")
  public String decrypt(@Config CWConfiguration configuration,
		  @DisplayName("Data Type") @OfValues(CWTypeProvider.class) String dataType,
		  @DisplayName("Mock Value") @Expression(ExpressionSupport.SUPPORTED) String mockValue,
		  @DisplayName("Tweak") @Expression(ExpressionSupport.SUPPORTED) String tweak) {
    //return mockValue.toUpperCase() + dataType + ":" + configuration.getdecryptionKey() + ":" + configuration.getLicenseKey();
    String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind Decrypt" );    	
    try {
    KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
    if ( dataType.contentEquals("Phone Number") ) {
    	    PhoneNumber ph = new PhoneNumber(kc);
    		response = ph.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("Person Name") ) {
  	    	PersonNameNice phn = new PersonNameNice(kc);
  			response = phn.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("Street Address") ) {
  			StreetAddress sa = new StreetAddress(kc);
			response = sa.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("Street Address Nice") ) {
  	    	StreetAddressNice san = new StreetAddressNice(kc);
			response = san.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("Date (MM/dd/yyyy)") ) {
  			DateNice dtNice = new DateNice(kc);
			response = dtNice.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("DateTime (MM/dd/yyyy HH:mm:ss)") ) {
  	    	DateTimeNice dtmNice = new DateTimeNice(kc);
			response = dtmNice.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("IP Address (v4)") ) {
  	    	IPAddress ip = new IPAddress(kc);
			response = ip.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("GPS") ) {
  			GPSCoordinate gps = new GPSCoordinate(kc);
			response = gps.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("UPC-A") ) {
  	    	UPC upc = new UPC(kc);
			response = upc.decrypt(mockValue, tweak);
  	} else if ( dataType.contentEquals("Credit Card Number") ) {
  			CreditCardNumber ccn = new CreditCardNumber(kc);
			response = ccn.decrypt(mockValue, tweak);
 	} else if ( dataType.contentEquals("SSN") ) {
 	    	SSN ssn = new SSN(kc);
 	    	response = ssn.decrypt(mockValue, tweak);
 	} else if ( dataType.contentEquals("Currency Amount") ) {
 	    CurrencyAmount amount = new CurrencyAmount(kc);
	    	response = amount.decrypt(mockValue, tweak);
 	} else if ( dataType.contentEquals("Email Address") ) {
 	    	EmailAddress ea = new EmailAddress(kc);
	    	response = ea.decrypt(mockValue, tweak);
	} else {
		response = "ERROR::Unknown Type";
	}
    }
    catch (Exception e) {
    	System.out.println("Excception in Connector " + e);
    	e.printStackTrace();    	
    }
    return response;
  }
  
  @MediaType(value = ANY, strict = false)
  @Alias("EncryptJson")
  public String encryptJson(@Config CWConfiguration configuration,
		  @DisplayName("Sensitive Fields") @Expression(ExpressionSupport.SUPPORTED) String sensitiveFields,
		  @DisplayName("Sensitive JSON") @Expression(ExpressionSupport.SUPPORTED) String sensitiveJson,
		  @DisplayName("Tweak") @Expression(ExpressionSupport.SUPPORTED) String tweak, 
  		  @DisplayName("OverRide Token") 
  		  @Expression(ExpressionSupport.SUPPORTED) 
  		  @Optional(defaultValue = "NOTOKEN")
  		  @Placement(order = 1, tab="Advanced") String overRideToken, 
  		  @DisplayName("Pass Phrase") 
  	  	  @Expression(ExpressionSupport.SUPPORTED) 
  		  @Password 
  		  @Optional(defaultValue = "NOPASSPHRASE")
  		  @Placement(order = 2, tab="Advanced") String passPhrase) {
    String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind EncryptJson" );    	

    try {    
        KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
    	JsonDataCrypt jsonDataCrypt = new JsonDataCrypt(kc);
    	response = jsonDataCrypt.transform( "Encrypt", tweak, sensitiveJson, sensitiveFields, overRideToken, passPhrase);
    }
    catch (Exception e) {
    	System.out.println("Excception in Connector " + e);
    	e.printStackTrace();
    }
    return response;
  }
 @MediaType(value = ANY, strict = false)
  @Alias("DecryptJson")
  public String decryptJson(@Config CWConfiguration configuration,
		  @DisplayName("Sensitive Fields") @Expression(ExpressionSupport.SUPPORTED) String sensitiveFields,
		  @DisplayName("Encrypted JSON") @Expression(ExpressionSupport.SUPPORTED) String encryptedJson,
		  @DisplayName("Tweak") @Expression(ExpressionSupport.SUPPORTED) String tweak, 
		  @DisplayName("OverRide Token") 
		  @Expression(ExpressionSupport.SUPPORTED) 
		  @Optional(defaultValue = "NOTOKEN")
		  @Placement(order = 1, tab="Advanced") String overRideToken, 
		  @DisplayName("Pass Phrase") 
	  	  @Expression(ExpressionSupport.SUPPORTED) 
		  @Password 
		  @Optional(defaultValue = "NOPASSPHRASE")
		  @Placement(order = 2, tab="Advanced") String passPhrase) {
    String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind DecryptJson" );    	
    try {  
        KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
    	JsonDataCrypt jsonDataCrypt = new JsonDataCrypt(kc);
    	response = jsonDataCrypt.transform( "Decrypt", tweak, encryptedJson, sensitiveFields, overRideToken, passPhrase);
    }
    catch (Exception e) {
    	System.out.println("Excception in Connector " + e);
    	e.printStackTrace();
    }
    return response;
  }
 @MediaType(value = ANY, strict = false)
 @Alias("OverrideToken")
 public String overrideToken(@Config CWConfiguration configuration,
		  @DisplayName("Passphrase") @Expression(ExpressionSupport.SUPPORTED) String passPhrase,
		  @DisplayName("Expiration Seconds") @Expression(ExpressionSupport.SUPPORTED) Integer expirationSecs) {
   String response = "OperationFailed";
   System.out.println(versionTag + " DataBlind OverrideToken" );    	
   try {    
       KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
       HmacToken HmacToken = new HmacToken();
   	   response = HmacToken.generateToken( kc, passPhrase, expirationSecs.intValue());
   }
   catch (Exception e) {
   	System.out.println("Excception in Connector " + e);
   	e.printStackTrace();
   }
   return response;
 }
 @MediaType(value = ANY, strict = false)
 @Alias("OverrideTokenWithNewKey")
 public String overrideTokenWithNewKey(
		  @DisplayName("Key") @Expression(ExpressionSupport.SUPPORTED) String key,
		  @DisplayName("Passphrase") @Expression(ExpressionSupport.SUPPORTED) String passPhrase,
		  @DisplayName("Expiration Seconds") @Expression(ExpressionSupport.SUPPORTED) Integer expirationSecs) {
   String response = "OperationFailed";
   System.out.println(versionTag + " DataBlind OverrideTokenWithNewKey" );    	
   try {    
       KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", key.getBytes());
       HmacToken HmacToken = new HmacToken();
   	   response = HmacToken.generateToken( kc, passPhrase, expirationSecs.intValue());
   }
   catch (Exception e) {
   	System.out.println("Excception in Connector " + e);
   	e.printStackTrace();
   }
   return response;
 }
/*
 @MediaType(value = ANY, strict = false)
 @Alias("EncryptJsonUsingNLP")
 public String encryptJsonUsingNLP(@Config CWConfiguration configuration,
		  @DisplayName("Sensitive JSON") @Expression(ExpressionSupport.SUPPORTED) String sensitiveJson,
		  @DisplayName("Tweak") @Expression(ExpressionSupport.SUPPORTED) String tweak, 
 		  @DisplayName("OverRide Token") 
 		  @Expression(ExpressionSupport.SUPPORTED) 
 		  @Optional(defaultValue = "NOTOKEN")
 		  @Placement(order = 1, tab="Advanced") String overRideToken, 
 		  @DisplayName("Pass Phrase") 
 	  	  @Expression(ExpressionSupport.SUPPORTED) 
 		  @Password 
 		  @Optional(defaultValue = "NOPASSPHRASE")
 		  @Placement(order = 2, tab="Advanced") String passPhrase) {
   String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind EncryptJsonUsingNLP" );    	
   try {    
   	
      
       String jsonPayload = String.format(
       	    "{\n" +
       	    "  \"key\": \"%s\",\n" +
       	    "  \"tweak\": \"%s\",\n" +
       	    "  \"data\": %s,\n" +
       	    "  \"overRideToken\": \"%s\",\n" +
       	    "  \"overRidePassPhrase\": \"%s\"\n" +
       	    "}", configuration.getEncryptionKey(), tweak, sensitiveJson, overRideToken, passPhrase);
   	
       try (CloseableHttpClient client = HttpClients.createDefault()) {
           HttpPost post = new HttpPost(configuration.getApiUri());
           post.setHeader("Content-Type", "application/json");
           post.setHeader("x-api-key", configuration.getApiKey());
           post.setEntity(new StringEntity(jsonPayload));

           HttpResponse httpResponse = client.execute(post);
           response = EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
       }
   }
   catch (Exception e) {
   	System.out.println("Excception in Connector " + e);
   	e.printStackTrace();
   }
   return response;
 }
*/
 @MediaType(value = ANY, strict = false)
 @Alias("reduceJson")
 public String filterJson(@Config CWConfiguration configuration,
		  @DisplayName("Sensitive Fields") @Expression(ExpressionSupport.SUPPORTED) String sensitiveFields,
		  @DisplayName("Sensitive JSON") @Expression(ExpressionSupport.SUPPORTED) String sensitiveJson,
		  @DisplayName("Operation") @Expression(ExpressionSupport.SUPPORTED) String operation,
 		  @DisplayName("OverRide Token") 
 		  @Expression(ExpressionSupport.SUPPORTED) 
 		  @Optional(defaultValue = "NOTOKEN")
 		  @Placement(order = 1, tab="Advanced") String overRideToken, 
 		  @DisplayName("Pass Phrase") 
 	  	  @Expression(ExpressionSupport.SUPPORTED) 
 		  @Password 
 		  @Optional(defaultValue = "NOPASSPHRASE")
 		  @Placement(order = 2, tab="Advanced") String passPhrase) {
   String response = "OperationFailed";
	System.out.println(versionTag + " DataBlind ReduceJson" );    	
   try {    
       KeyContext kc = new KeyContext("CipherWorks", "Admin", "1.0", configuration.getEncryptionKey().getBytes());
       JsonDataCrypt jsonDataCrypt = new JsonDataCrypt(kc);
   	response = jsonDataCrypt.reduceJson( operation, sensitiveJson, sensitiveFields, overRideToken, passPhrase);
   }
   catch (Exception e) {
   	System.out.println("Excception in Connector " + e);
   	e.printStackTrace();
   }
   return response;
 }
 
}
