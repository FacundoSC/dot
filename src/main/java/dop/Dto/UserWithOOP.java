package dop.Dto;


//Antes de Records: mucho codigo repetitivo (boilerplate)
//los metodos de accesso get(), set(), hashCode() , toString() implementado manualmente o mediante una libreria tipo loombok
public class UserWithOOP {
    private final String id;
    private final String email;
    private  final UserStatus status;
    public UserWithOOP(String id, String email, UserStatus status){
        this.id=id;
        this.email =email;
        this.status =status;
    }


}
