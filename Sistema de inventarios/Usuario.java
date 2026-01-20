public class Usuario{
	private String username;
	private String password;
	private Long id;
	private Rol rol;
	
	public Usuario(String username, String password, Rol rol,Long id){
		this.username=username;
		this.password=password;
		this.rol=rol;
		this.id=id;
	}

	public Rol getRol(){
		return rol;
	}
	public Long getId(){
		return id;
	}
	//No veo necesarios los demas getters para el Desarrollo del sistema
}
