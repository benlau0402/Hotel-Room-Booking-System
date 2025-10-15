package bookingSystem;
import java.util.ArrayList;
import java.util.List;

public class WaitingList {
    private List<String> vip = new ArrayList<>();
    private List<String> member = new ArrayList<>();
    private List<String> normal = new ArrayList<>();

    public WaitingList(){
    }

    public void addWaiting(User user){
    	if(user == null) throw new IllegalArgumentException();
    	
    	String memberType = user.getMemberType();
    	
    	if(memberType.equalsIgnoreCase("vip")){
            vip.add(user.getName());
        }else if(memberType.equalsIgnoreCase("member")){
            member.add(user.getName());
        }else if(memberType.equalsIgnoreCase("nonMember")){
            normal.add(user.getName());
        }
    }

    public List<String> getWaiting(String memberType){
    	
    	if(memberType==null) {
    		throw new IllegalArgumentException();
    	}
    	else if(memberType.equalsIgnoreCase("vip")){
            return vip;
        }else if(memberType.equalsIgnoreCase("member")){
            return member;
        }else if(memberType.equalsIgnoreCase("nonMember")){
            return normal;
        }else{
            throw new IllegalArgumentException();
        }
    }

    public void removeWaiting(String memberType, User user){
    	if(memberType==null) {
    		throw new IllegalArgumentException();
    	}
    	
    	if(memberType.equalsIgnoreCase("vip")){
            vip.remove(user.getName());
        }else if(memberType.equalsIgnoreCase("member")){
            member.remove(user.getName());
        }else if(memberType.equalsIgnoreCase("nonMember")){
            normal.remove(user.getName());
        }else{
            throw new IllegalArgumentException();
        }
    }
}
