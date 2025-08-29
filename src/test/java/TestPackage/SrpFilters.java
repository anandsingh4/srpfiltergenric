package TestPackage;
import static org.testng.Assert.*;
import java.io.IOException;
import java.util.*;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import ApiUtils.ApiUtilMethod;
import ExcelUtils.ExcelReader;
import GenricData.ConstantGenricData;
import Validator.PropertyValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class SrpFilters {



	    @Test
	    public void validateLtCtTyAreSame() throws IOException {
	        long cumulativeCount = 0;
	        long totalPropertiesCount = 0;
	        SoftAssert softAssert = new SoftAssert();

	        List<Map<String, String>> allQueryParams = ExcelReader.extractQueryParamsFromExcel(ConstantGenricData.excelPath);

	        for (Map<String, String> baseQueryParams : allQueryParams) {
	            int pageNum = 1;
	            PropertyValidator validator = new PropertyValidator();

	            while (true) {
	                System.out.println("Fetching page: " + pageNum);

	                Map<String, String> queryParams = new HashMap<>(baseQueryParams);
	                queryParams.put("page", String.valueOf(pageNum));

	                Response response = ApiUtilMethod.getSrpResponse(queryParams);
	                if (response.statusCode() != 200) {
	                    System.out.println("🚫 Non-200 response code: " + response.statusCode());
	                    break;
	                }

	                JsonPath jsonPath = response.jsonPath();
	                List<Map<String, Object>> properties = jsonPath.getList("resultList");

	                if (properties == null || properties.isEmpty()) {
	                    System.out.println("🚫 No results on page " + pageNum);
	                    break;
	                }

	                for (Map<String, Object> prop : properties) {
	                    validator.validateProperty(prop); // ✅ Use constant-based validation
	                }

	                cumulativeCount += validator.countMatchingCtLt(properties);
	                totalPropertiesCount += properties.size();
	                pageNum++;
	            }

	            // Summary
	            System.out.println("\n========== ✅ SUMMARY ✅ ==========");
	            System.out.println("🎯 Cumulative ct/lt matched: " + cumulativeCount);
	            System.out.println("📦 Total properties: " + totalPropertiesCount);
	            System.out.println("🔁 Duplicates: " + validator.duplicateIds.size());
	            System.out.println("❌ CT mismatches: " + validator.nonMatchingCtIds.size());
	            System.out.println("❌ Category mismatches: " + validator.nonMatchingCategoryIds.size());
	            System.out.println("❌ OwnerType mismatches: " + validator.nonMatchingOwnerTypeIds.size());
	            System.out.println("❌ Invalid possession statuses: " + validator.invalidPossessionStatusIds.size());
	            System.out.println("⚠️ Missing possession statuses: " + validator.missingPossessionIds.size());

	            // Assertions
//	            assertTrue(validator.nonMatchingCtIds.isEmpty(), "❌ Mismatched ct values");
//	            assertTrue(validator.nonMatchingCategoryIds.isEmpty(), "❌ Mismatched category values");
//	            assertTrue(validator.nonMatchingOwnerTypeIds.isEmpty(), "❌ Mismatched owner type");

//	            softAssert.assertTrue(validator.invalidPossessionStatusIds.isEmpty(),
//	                    "❌ Invalid possession statuses found: " + validator.invalidPossessionStatusIds);
	//
//	            softAssert.assertTrue(validator.missingPossessionIds.isEmpty(),
//	                    "⚠️ Missing possession statuses: " + validator.missingPossessionIds);
	            
	            if (!validator.invalidPossessionStatusIds.isEmpty()) {
	                System.out.println("❌ Invalid Possession Status Property IDs: " + validator.invalidPossessionStatusIds);
	                softAssert.fail("❌ Invalid possession status found for IDs: " + validator.invalidPossessionStatusIds);
	            }

	            // Missing possession statuses
	            if (!validator.missingPossessionIds.isEmpty()) {
	                System.out.println("⚠️ Missing Possession Status Property IDs: " + validator.missingPossessionIds);
	                softAssert.fail("⚠️ Possession status missing for IDs: " + validator.missingPossessionIds);
	            }
	        }

	        softAssert.assertAll();
	    }
	}

