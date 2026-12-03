/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Angeline Tulabing
 */
public class RequestDAOImpl implements Serializable{
   private final List<Requests> requests = new ArrayList<>();
    private static final Path DATA_FILE = Paths.get("requests.dat");

    public RequestDAOImpl() {
        loadFromFile();
    }
    
    public boolean loadFromFile(){
        if(Files.exists(DATA_FILE)){
            try{
                ObjectInputStream in = new ObjectInputStream(Files.newInputStream(DATA_FILE));
                Object stored = in.readObject();
                
                if(!(stored instanceof ArrayList<?>)){
                    return false;
                }
                
                ArrayList<?> loaded = (ArrayList<?>) stored;
                for(int i = 0; i<loaded.size(); i++){
                    if(!(loaded.get(i) instanceof Requests)){
                        return false;
                    }
                }
                
                this.requests.clear();
                
                for (int i=0; i<loaded.size(); i++){
                    this.requests.add((Requests) loaded.get(i));
                }
                
                return true;
            } catch (Exception e){
                return false;
            }
        }
        
        return true;
    }
    
    public boolean saveToFile(){
        try{
            ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(DATA_FILE));
            out.writeObject(this.requests);
            out.close();

            return true;
        } catch (Exception e){
            return false;
        }
    }
    
    public boolean addRequest(Requests newRequest){
        this.requests.add(newRequest);

        if(saveToFile() == true){
            return true;
        } else {
            this.requests.remove(newRequest);
            return false;
        }
    }
    
    public List<Requests> getAllRequests(){
        return this.requests;
    }
    
    public List<Requests> searchRequests(String keyword){
        List<Requests> results = new ArrayList<>();
        String search = keyword.toLowerCase();
        
        for(int i=0; i<this.requests.size(); i++){
            if(this.requests.get(i).getRequestId().toLowerCase().contains(search) ||
                    this.requests.get(i).getFirstName().toLowerCase().contains(search) || 
                    this.requests.get(i).getLastName().toLowerCase().contains(search) ||
                    this.requests.get(i).getStatus().toLowerCase().contains(search)){
                results.add(this.requests.get(i));
            }
        }
        
        return results;
    }
    
    public boolean updateRequest(String requestId, Requests updatedRequest){
        int index = getIndex(requestId);

        if(index > -1){
            this.requests.get(index).setFirstName(updatedRequest.getFirstName());
            this.requests.get(index).setLastName(updatedRequest.getLastName());
            this.requests.get(index).setDocumentRequest(updatedRequest.getDocumentRequest());
            this.requests.get(index).setContactNum(updatedRequest.getContactNum());

            return saveToFile();
        } else {
            return false;
        }
    }
    
    public boolean deleteRequest(String requestId){
        int index = getIndex(requestId);
        
        if(index > -1){
            this.requests.remove(index);
            saveToFile();
            return true;
        } else {
            return false;
        }
    }
    
    public int getIndex(String requestId){
        for(int i=0; i<this.requests.size(); i++){
            if(this.requests.get(i).getRequestId().equals(requestId)){
                return i;
            }
        }
     
        return -1;
    }
    
    public String generateRequestId(){
        return "REQ-" + (this.requests.size() + 1);
    }
    
    public boolean updateRequestStatus(String requestId, String status){
    int index = getIndex(requestId);

    if(index > -1){
        this.requests.get(index).setStatus(status);
        return saveToFile();
    } else {
        return false;
    }
}
} 