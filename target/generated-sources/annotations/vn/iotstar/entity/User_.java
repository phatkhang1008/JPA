package vn.iotstar.entity;

import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(User.class)
public abstract class User_ {

	public static volatile SingularAttribute<User, String> password;
	public static volatile SingularAttribute<User, Integer> role;
	public static volatile SingularAttribute<User, String> phone;
	public static volatile SingularAttribute<User, String> fullname;
	public static volatile SingularAttribute<User, Integer> userId;
	public static volatile SingularAttribute<User, String> email;
	public static volatile SingularAttribute<User, String> username;

	public static final String PASSWORD = "password";
	public static final String ROLE = "role";
	public static final String PHONE = "phone";
	public static final String FULLNAME = "fullname";
	public static final String USER_ID = "userId";
	public static final String EMAIL = "email";
	public static final String USERNAME = "username";

}

