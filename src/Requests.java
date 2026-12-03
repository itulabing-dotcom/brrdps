
import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Angeline Tulabing
 */
public class Requests implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String requestId;
    private String firstName;
    private String lastName;
    private String documentRequest;
    private String status;
    private String contactNum;

    public Requests(String requestId, String firstName, String lastName,
        String documentRequest, String status, String contactNum) {

        this.requestId = requestId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.documentRequest = documentRequest;
        this.status = status;
        this.contactNum = contactNum;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDocumentRequest() {
        return documentRequest;
    }
    
    public String getStatus() {
        return status;
    }

    public String getContactNum() {
        return contactNum;
    }
    
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDocumentRequest(String documentRequest) {
        this.documentRequest = documentRequest;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }
}