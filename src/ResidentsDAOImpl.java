/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Angeline Tulabing
 */
public class ResidentsDAOImpl {
    private final List<Residents> residents = new ArrayList<>();
    private static final Path DATA_FILE = Paths.get("res.dat");

    public ResidentsDAOImpl() {
        loadFromFile();
    }
    
    public boolean loadFromFile(){
        if(Files.exists(DATA_FILE)){
            try{
                ObjectInputStream in = new ObjectInputStream(Files.newInputStream(DATA_FILE));
                Object stored = in.readObject();
                in.close();
                if(!(stored instanceof ArrayList<?>)){
                    return false;
                }
                
                ArrayList<?> loaded = (ArrayList<?>) stored;
                for(int i = 0; i<loaded.size(); i++){
                    if(!(loaded.get(i) instanceof Residents)){
                        return false;
                    }
                }
                
                this.residents.clear();
                
                for (int i=0; i<loaded.size(); i++){
                    this.residents.add((Residents) loaded.get(i));
                }
                
                return true;
            } catch (Exception e){
                return false;
            }
        }
        
        return true;
    }
    
    public boolean saveToFile(){
        Path temp = DATA_FILE.resolveSibling("res.dat.temp");

        try{
            ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp));
            out.writeObject(this.residents);
            out.close();

            Files.move(temp, DATA_FILE, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (Exception e){
            return false;
        }
    }
    
    public boolean addResident(Residents newResident){
        int index = getIndex(newResident.getResidentId());
        
        if(index == -1){
            this.residents.add(newResident);
            saveToFile();
            return true;
        } else {
            return false;
        }
    }
    
    public List<Residents> getAllResidents(){
        return this.residents;
    }
    
    public List<Residents> searchResident(String keyword){
        List<Residents> results = new ArrayList<>();
        String search = keyword.toLowerCase();
        
        for(int i=0; i<this.residents.size(); i++){
            if(this.residents.get(i).getResidentId().toLowerCase().contains(search) ||
                    this.residents.get(i).getFirstName().toLowerCase().contains(search) || 
                    this.residents.get(i).getLastName().toLowerCase().contains(search) ||
                    this.residents.get(i).getAddress().toLowerCase().contains(search)){
                results.add(this.residents.get(i));
            }
        }
        
        return results;
    }
    
    public boolean updateResident(String residentId, Residents updatedResident){
        int index = getIndex(residentId);

        if(index > -1){
            this.residents.get(index).setFirstName(updatedResident.getFirstName());
            this.residents.get(index).setLastName(updatedResident.getLastName());
            this.residents.get(index).setAddress(updatedResident.getAddress());
            this.residents.get(index).setContactNumber(updatedResident.getContactNumber());

            saveToFile();
            return true;
        } else {
            return false;
        }
    }
    
    public boolean deleteResident(String residentId){
        int index = getIndex(residentId);

        if(index > -1){
            this.residents.remove(index);

            if(saveToFile() == true){
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
    
    public int getIndex(String residentId){
        for(int i=0; i<this.residents.size(); i++){
            if(this.residents.get(i).getResidentId().equals(residentId)){
                return i;
            }
        }
        
        return -1;
    }
    
    public String generateResidentId(){
        return "RES-" + (this.residents.size() + 1);
    }
}
