public class WebAddresses {
    static String user(String email) {
        return email.substring(0, email.indexOf("@"));
    }
    static String domain(String email) {
        return email.substring(email.indexOf("@") + 1);
    }
    static String makeEmail(String first, String last, String domain) {
        return first + "." + last + "@" + domain;
    }
    static boolean sameDomain(String email1, String email2) {
        return domain(email1).equals(domain(email2));
    }
    static String protocol(String url) {
        return url.substring(0, url.indexOf("://"));
    }
    static boolean isSecure(String url) {
        return protocol(url).equals("https");
    }
    static String host(String url) {
        String rest = url.substring(url.indexOf("://") + 3);
        return rest.substring(0, rest.indexOf("/"));
    }
    static String path(String url) {
        String rest = url.substring(url.indexOf("://") + 3);
        return rest.substring(rest.indexOf("/"));
    }
    public static void main(String[] args) {
        String email = "nino.beridze@school.ge";
        System.out.println(user(email));
        System.out.println(domain(email));
        System.out.println(makeEmail("luka", "kapanadze", "gmail.com"));
        System.out.println(sameDomain(email, "giorgi.maisuradze@school.ge"));
        System.out.println(sameDomain(email, "nino.beridze@gmail.com"));
        String url = "https://www.school.ge/ap/csa/index.html";
        System.out.println(protocol(url));
        System.out.println(isSecure(url));
        System.out.println(isSecure("http://example.com/"));
        System.out.println(host(url));
        System.out.println(path(url));
        System.out.println(host("ftp://files.example.org/pub/"));
        System.out.println(path("http://example.com/"));
    }
}