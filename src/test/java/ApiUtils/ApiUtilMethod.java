package ApiUtils;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.Map;

//import EndPoints.EndPointsPaths;
import RootEndPoints.BaseEndPointsUrl;
//import RootPoints.Roots;

public class ApiUtilMethod {


		
		    public static Response getSrpResponse(Map<String, String> queryParams) {
		        return RestAssured.given()
		                .baseUri(BaseEndPointsUrl.Base_Url)
		                .basePath(BaseEndPointsUrl.BasePath_Url)
		                .queryParams(queryParams)
		                .header("User-Agent", "PostmanRuntime/7.6.0")
		                .header("Cookie", "SRPSESSIONID=MGVlNWQxYmQtNzNkMy00ZmNmLWFiYTYtNDM2OTM3OTYyNmE4; cityCode=3327; cityCookie=3327; cityNameCookie=Bangalore; cityNameTTvl=Bangalore; cookieDtfirstIntr=20250724; firstInteractionCookie=F; firstLocality=Whitefield; localityCookie=88527; localityNameCookie=Whitefield; projectCategory=B; propCategory=Residential; propertyTypeCookie=Multistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment; subPropertyType=Multistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment; subPropertyTypeCookie=10002%2C10003%2C10021%2C10022; uniqUserSearchId=3d549cf256144875b7afa36f4f8eae300ee5d1bd_1753304797026; luxuryCookie=N")
		                .when().get();
		    }
		}

