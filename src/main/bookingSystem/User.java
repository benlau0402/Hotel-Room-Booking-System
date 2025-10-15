package bookingSystem;

public class User {

    //Attributes
    private String name;
    private String memberType;
    private boolean exclReward;
    private boolean bookingStatus;
    
    //Getter
    public String getName(){
    	if(name == "" || name == null)
	   		 throw new IllegalArgumentException();
	   	else
	        return name;
    }

    public String getMemberType(){
		if(memberType == "" || memberType == null) throw new IllegalArgumentException();
		    	
    	if(!memberType.equalsIgnoreCase("vip") && !memberType.equalsIgnoreCase("member") && !memberType.equalsIgnoreCase("nonMember"))
    		throw new IllegalArgumentException();
    	else
    		return memberType;
    }

    public boolean getExclReward(){
    		return exclReward;
    }

    public boolean getBookingStatus(){
		return bookingStatus;
    }

    //Setter
    public void setName(String name){
    	if(name == "" || name == null)
    		 throw new IllegalArgumentException();
    	else
    		this.name = name;
    }

    public void setMemberType(String memberType){
    	if(memberType == "" || memberType == null) throw new IllegalArgumentException();
    	
    	if(!memberType.equalsIgnoreCase("vip") && !memberType.equalsIgnoreCase("member") && !memberType.equalsIgnoreCase("nonMember"))
    		throw new IllegalArgumentException();
    	else
    		this.memberType = memberType;
    }

    public void setExclReward(boolean exclReward){
		this.exclReward = exclReward;
    }
    
    public void setBookingStatus(boolean bookingStatus){
		this.bookingStatus = bookingStatus;
    
    }
    
    //Constructor
    public User(String name, String memberType, boolean exclReward, boolean bookingStatus){
        this.name = name;
        this.memberType = memberType;
        this.exclReward = exclReward;
        this.bookingStatus = bookingStatus;
    }

    public User(){

    }
    
    public User(String memberType, String name){
        this.memberType = memberType;
        this.name = name;
    }
    
    public User(String name) {
    	this.name= name;
    }


    public User(String name, String memberType, boolean exclReward) {
        this.name = name;
        this.memberType = memberType;
        this.exclReward = exclReward;
    }

}
