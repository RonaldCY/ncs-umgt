package org.hkp.streams2.base.ldap;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.LdapShaPasswordEncoder;
import org.springframework.stereotype.Component;

import javax.naming.AuthenticationException;
import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.BasicAttribute;
import javax.naming.directory.BasicAttributes;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.Control;
import javax.naming.ldap.InitialLdapContext;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Random;

@Component
public class LDAPAuthentication {


    //private final String URL = "ldap://192.168.23.39:389/";
    //private final String BASEDN = "dc=zhodec,dc=jos,dc=com"; // please change you ldap the BSAEDN
    private final String FACTORY = "com.sun.jndi.ldap.LdapCtxFactory";
    private InitialLdapContext ctx = null;
    private final Control[] connCtls = null;

    @Value("${ldap.url}")
    private String URLConnect;

    @Value("${ldap.username}")
    private String usernameConnect;
    @Value("${ldap.password}")
    private String passwordConnect;

    @Value("${deploy.environment}")
    private String deployEnvironment;

    @Value("${ldap.useSSL}")
    private Boolean useSSL;



    private void LDAP_connect() {

        System.out.println("------------------LDAP-URL--------------------------");
        System.out.println(URLConnect);
        System.out.println("------------------LDAP-username--------------------------");
        System.out.println(usernameConnect);




//        String URL = "ldap://ux504ntn.hpf.gov.hk:389";
//        String BASEDN = ldapConfig.getLdap_base();
        String BASEDN = "dc=hpf,dc=gov,dc=hk";

        Hashtable env = new Hashtable();
        env.put("com.sun.jndi.ldap.connect.pool", "true");
        env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        env.put(Context.PROVIDER_URL, URLConnect);
        env.put(Context.SECURITY_AUTHENTICATION, "simple");
        env.put(Context.SECURITY_PROTOCOL, "ssl");

        //String username = desUtils.getDecryptString(propertyUtil.getProperty("ldap.username"));
//        String username = "uid=finhub_dev, ou=special users,dc=hpf,dc=gov,dc=hk";
//        String password = desUtils.getDecryptString(ldapConfig.getLdap_password());
//        String password = "hkpf1234";
        String root = usernameConnect; // ldap user anme
        //System.out.println(password);
        env.put(Context.SECURITY_PRINCIPAL, root);
        env.put(Context.SECURITY_CREDENTIALS, passwordConnect); // ldap password
        if (useSSL != null && useSSL){
            env.put("java.naming.ldap.factory.socket", "org.hkp.streams2.user.management.ldap.UnsecuredSSLSocketFactory");
        } else {
            env.put("java.naming.ldap.factory.socket", "org.hkp.streams2.user.management.controller.CustomSocketFactory");

        }


        //System.setProperty("javax.net.ssl.keyStore", "D:/EAP");
        //System.setProperty("javax.net.ssl.keyStorePassword",

        try {
            ctx = new InitialLdapContext(env, null);
            System.out.println("connection successful");

        } catch (AuthenticationException e) {
            System.out.println("connection failed");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("connection error");
            e.printStackTrace();
        }

    }

    private void closeContext() {
        if (ctx != null) {
            try {
                ctx.close();
            } catch (NamingException e) {
                e.printStackTrace();
            }

        }
    }
	


    private String getUserDN(String uid) {
//        LdapConfig ldapConfig = ldapDAO.getLdapConfig();
        String userDN = "";
        LDAP_connect();
//        DESUtils desUtils = new DESUtils();
        //String BASEDN = desUtils.getDecryptString(propertyUtil.getProperty("ldap.base"));
        //String BASEDN = propertyUtil.getProperty("ldap.base");
//        String BASEDN = ldapConfig.getLdap_base();
        String BASEDN = "ou=special users,dc=hpf,dc=gov,dc=hk";
        try {
            SearchControls constraints = new SearchControls();
            constraints.setSearchScope(SearchControls.SUBTREE_SCOPE);

            NamingEnumeration<SearchResult> en = ctx.search("", "uid=" + uid, constraints);

            if (en == null || !en.hasMoreElements()) {
                System.out.println("search this user is not found");
            }
            // maybe more than one element
            while (en != null && en.hasMoreElements()) {
                Object obj = en.nextElement();
                if (obj instanceof SearchResult) {
                    SearchResult si = (SearchResult) obj;
                    userDN += si.getName();
                    userDN += "," + BASEDN;
                } else {
                    System.out.println(obj);
                }
            }
        } catch (Exception e) {
            System.out.println("search the user has error: ");
            e.printStackTrace();
        }

        return userDN;
    }

    public boolean authenticate(String UID, String password) {
        boolean valide = false;
        String userDN = getUserDN(UID);

        try {
            ctx.addToEnvironment(Context.SECURITY_PRINCIPAL, userDN);
            ctx.addToEnvironment(Context.SECURITY_CREDENTIALS, password);
            //ctx.reconnect(connCtls);
            System.out.println(userDN + " authenticate pass");
            valide = true;
        } catch (AuthenticationException e) {
            System.out.println(userDN + " authenticate failed");
            System.out.println(e.toString());
            valide = false;
        } catch (NamingException e) {
            System.out.println(userDN + " authenticate failed");
            valide = false;
        }
        closeContext();
        return valide;
    }

    public boolean addUser(String usr, String pwd) {

//        LdapConfig ldapConfig = ldapDAO.getLdapConfig();
//        String BASEDN = ldapConfig.getLdap_base();
        String BASEDN = "dc=hpf,dc=gov,dc=hk";

        LdapShaPasswordEncoder passwordEncrypt = new LdapShaPasswordEncoder();
//        BCryptPasswordEncoder passwordEncrypt = new BCryptPasswordEncoder();

        Random random = new SecureRandom();

        byte[] salt = new byte[16];
        random.nextBytes(salt);
        pwd = passwordEncrypt.encode(pwd);
//        pwd = passwordEncrypt.encode(pwd);

        try {
            LDAP_connect();
            BasicAttributes attrsbu = new BasicAttributes();
            BasicAttribute objclassSet = new BasicAttribute("objectclass");
            objclassSet.add("inetOrgPerson");
            attrsbu.put(objclassSet);
            attrsbu.put("sn", usr);
            attrsbu.put("cn", usr);
            attrsbu.put("uid", usr);
            attrsbu.put("uid", "uid=" + usr + ",ou=" + ou() + "," + BASEDN);
            attrsbu.put("userPassword", pwd);
            ctx.createSubcontext("uid=" + usr + ",ou=" + ou() + "," + BASEDN, attrsbu);

            return true;
        } catch (NamingException ex) {
            ex.printStackTrace();
        }
        closeContext();
        return false;
    }

    public boolean editUser(String usr, String pwd) {

//		LdapConfig ldapConfig = ldapDAO.getLdapConfig();
//		String BASEDN = ldapConfig.getLdap_base();
        String BASEDN = "dc=hpf,dc=gov,dc=hk";
        LdapShaPasswordEncoder passwordEncrypt = new LdapShaPasswordEncoder();
//        BCryptPasswordEncoder passwordEncrypt = new BCryptPasswordEncoder();

        Random random = new SecureRandom();

        byte[] salt = new byte[16];
        random.nextBytes(salt);

        pwd = passwordEncrypt.encode(pwd);

        try {
            LDAP_connect();
            BasicAttributes attrsbu = new BasicAttributes();
            BasicAttribute objclassSet = new BasicAttribute("objectclass");
            objclassSet.add("inetOrgPerson");
            attrsbu.put(objclassSet);
            attrsbu.put("sn", usr);
            attrsbu.put("cn", usr);
            attrsbu.put("uid", usr);
            attrsbu.put("uid", "uid=" + usr + ",ou=" + ou() + "," + BASEDN);
            attrsbu.put("userPassword", pwd);

            ctx.rebind("uid=" + usr + ",ou=" + ou() + "," + BASEDN, null, attrsbu);
            return true;
        } catch (NamingException ex) {
            ex.printStackTrace();
        }
        closeContext();
        return false;
    }

    public boolean deleteUser(String usr) {

//		LdapConfig ldapConfig = ldapDAO.getLdapConfig();
//		String BASEDN = ldapConfig.getLdap_base();
        String BASEDN = "dc=hpf,dc=gov,dc=hk";

        try {
            LDAP_connect();
            ctx.destroySubcontext("uid=" + usr + ",ou=" + ou() + "," + BASEDN);
            return true;
        } catch (NamingException ex) {
            ex.printStackTrace();
        }
        closeContext();
        return false;
    }

    public String ou() {

//				LdapConfig ldapConfig = ldapDAO.getLdapConfig();
//		String ou= ldapConfig.getLdap_ou();
        String ou;
        if (this.useSSL != null && useSSL){
            ou = "FINHUB";
        }else {
            ou = "FINHUB_DEV";
        }


        return ou;
    }

}
