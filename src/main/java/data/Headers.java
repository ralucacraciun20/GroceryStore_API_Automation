package data;

import java.util.Map;

public class Headers {

   public static Map<String, String> contentHeader = Map.of("Content-Type", "application/json");
   public static Map<String, String> authHeader = Map.of("Authorization", "Bearer ac12da710570c24669fdeb981f3ca6a296a8c3ec242d453f858caa1cdc54eec2");
   public static  Map<String, String> contentAndAuthHeaders = Map.of(
           "Content-Type", "application/json",
           "Authorization", "Bearer ac12da710570c24669fdeb981f3ca6a296a8c3ec242d453f858caa1cdc54eec2"
   );
}
