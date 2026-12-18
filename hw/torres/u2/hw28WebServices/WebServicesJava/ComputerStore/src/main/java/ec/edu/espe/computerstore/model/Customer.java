package ec.edu.espe.computerstore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
@Document(collection = "Customer")
public class Customer {

    //MongoDB creates this one (_id); it is not shown in the JSON
    @Id
    @JsonIgnore
    private String mongoId;

    //the id of the customer, the same field used in JS, TS and Python
    @Field("id")
    @JsonProperty("id")
    private Integer customerId;

    private String name;
    private Integer age;
    private double moneySpent;

    public String getMongoId() {
        return mongoId;
    }

    public void setMongoId(String mongoId) {
        this.mongoId = mongoId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public double getMoneySpent() {
        return moneySpent;
    }

    public void setMoneySpent(double moneySpent) {
        this.moneySpent = moneySpent;
    }
}
