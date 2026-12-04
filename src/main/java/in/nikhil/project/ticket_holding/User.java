package in.nikhil.project.ticket_holding;

public class User {
	private final Long id;
	private final String name;
	private final int age;
	private final Gender gender;
	private final String phone;
	//email,addhar etc...
	
	public User(UserBuilder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.age=builder.age;
		this.gender = builder.gender;
		this.phone = builder.phone;
	}
	public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Gender getGender() { return gender; }
    public String getPhone() { return phone; }
	public  static class UserBuilder{
		private  Long id;
		private  String name;
		private  int age;
		private  Gender gender;
		private  String phone;
		public UserBuilder(){};
		public UserBuilder setId(Long id) {
			this.id = id;
			return this;
		}
		public UserBuilder setName(String name) {
			this.name = name;
			return this;
		}
		public UserBuilder setAge(int age) {
			this.age = age;
			return this;
		}
		public UserBuilder setGender(Gender gender) {
			this.gender = gender;
			return this;
		}
		public UserBuilder setPhone(String phone) {
			this.phone = phone;
			return this;
		}
		public User build() {
			return new User(this);
		}
	}
}
