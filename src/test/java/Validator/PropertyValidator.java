package Validator;
import java.util.*;

import GenricData.ConstantGenricData;
//import ConstantsGeneric.ConstantsGenericData;

public class PropertyValidator {

	    public Set<Object> matchingIds = new HashSet<>();
	    public Set<Object> nonMatchingCtIds = new HashSet<>();
	    public List<Long> locIdMatches = new ArrayList<>();
	    public List<Long> nonLocIdMatches = new ArrayList<>();
	    public Set<Object> nonMatchingCategoryIds = new HashSet<>();
	    public Set<Object> nonMatchingOwnerTypeIds = new HashSet<>();
	    public Set<Object> invalidPossessionStatusIds = new HashSet<>();
	    public Set<Object> missingPossessionIds = new HashSet<>();
	    public Set<Object> duplicateIds = new HashSet<>();

	    public int duplicatePropertyCount = 0;

	    public void validateProperty(Map<String, Object> prop) {
	        Object idObj = prop.get("id");
	        Object ctObj = prop.get("ct");
	        Object ltObj = prop.get("lt");
	        Object categoryObj = prop.get("cg");
	        Object ppObj = prop.get("pp");
	        Object possessionStatusObj = prop.get("possStatusD");
	        

	        // CT validation
	        if (ctObj != null) {
	            if (ConstantGenricData.EXPECTED_CT.equals(ctObj.toString().trim())) 
	            
	            {
	                if (!matchingIds.add(idObj)) {
	                    duplicatePropertyCount++;
	                    duplicateIds.add(idObj);
	                    System.out.println("🔁 Duplicate ID: " + idObj + ", ct: " + ctObj);
	                }
	            } else {
	                nonMatchingCtIds.add(idObj);
	                System.out.println("❌ Mismatched ct for ID: " + idObj + ", ct: " + ctObj);
	            }
	        } else {
	            nonMatchingCtIds.add(idObj);
	            System.out.println("❌ Missing ct for ID: " + idObj);
	        }

	        // LT validation
	        if (ltObj != null) {
	            if (ConstantGenricData.EXPECTED_LT.equals(ltObj.toString().trim())) {
	                locIdMatches.add(Long.parseLong(ltObj.toString()));
	            } else {
	                nonLocIdMatches.add(Long.parseLong(ltObj.toString()));
	            }
	        }

	        // Category validation
	        if (categoryObj != null) {
	            if (!ConstantGenricData.EXPECTED_CATEGORY.equals(categoryObj.toString().trim())) {
	                nonMatchingCategoryIds.add(idObj);
	                System.out.println("❌ Mismatched category for ID: " + idObj + ", category: " + categoryObj);
	            }
	        } else {
	            nonMatchingCategoryIds.add(idObj);
	            System.out.println("⚠️ Missing category for ID: " + idObj);
	        }

	        // Owner type validation
	        if (ppObj != null) {
	            if (!ConstantGenricData.EXPECTED_OWNER_TYPE.equalsIgnoreCase(ppObj.toString().trim())) {
	                nonMatchingOwnerTypeIds.add(idObj);
	                System.out.println("❌ Mismatched owner type for ID: " + idObj + ", pp: " + ppObj);
	            }
	        } else {
	            nonMatchingOwnerTypeIds.add(idObj);
	            System.out.println("⚠️ Missing owner type for ID: " + idObj);
	        }

	        // Possession status validation
	        if (possessionStatusObj != null) {
	            String status = possessionStatusObj.toString().trim();
	            boolean isValid = ConstantGenricData.VALID_POSSESSION_STATUSES.stream()
	                .anyMatch(valid -> valid.equalsIgnoreCase(status));
	            if (!isValid) {
	                invalidPossessionStatusIds.add(idObj);
	                System.out.println("❌ Invalid possession status for ID: " + idObj + ", status: " + status);
	            }
	        } else {
	            missingPossessionIds.add(idObj);
	            System.out.println("⚠️ Missing possession status for ID: " + idObj);
	        }
	    }

	    public long countMatchingCtLt(List<Map<String, Object>> properties) {
	        return properties.stream().filter(prop -> {
	            Object ctObj = prop.get("ct");
	            Object ltObj = prop.get("lt");
	            if (ctObj == null || ltObj == null) return false;
	            return ConstantGenricData.EXPECTED_CT.equals(ctObj.toString().trim())
	                && ConstantGenricData.EXPECTED_LT.equals(ltObj.toString().trim());
	        }).count();
	    }
	}

