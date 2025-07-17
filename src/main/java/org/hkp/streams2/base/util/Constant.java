package org.hkp.streams2.base.util;

/**
 *  Save constants in this class
 *  Usage: Constant.field_name
 */
public interface Constant {

    // LocalDate Time
    String LOCAL_DATE_TIME_SUPPLEMENT_TIME = "T00:00:00.000000";
    String LOCAL_DATE_TIME_SUPPLEMENT_SECOND = ":00.000000";
    String LOCAL_DATE_TIME_SUPPLEMENT_DATE = "0000-00-00T";


    // STR Stage
    String STAGE_ENTITY_PREPARATION = "EP";
    String STAGE_VERIFICATION = "VE";
    String STAGE_VETTING = "VT";
    String STAGE_VETTING_REFINEMENT = "VR";
    String STAGE_SCORING = "SC";
    String STAGE_ASSESSMENT_ASSESSING = "AS";
    String STAGE_ASSESSMENT_APPRAISAL = "AP";
    String STAGE_ASSESSMENT_REVIEWING = "RV";
    String STAGE_GENERAL_REGISTRY = "GR";

    // Entity Short form
    String ENTITY_SHORT_FORM_PHONE = "PF";
    String ENTITY_SHORT_FORM_SUBJECT = "NM";
    String ENTITY_SHORT_FORM_ORGANIZATION = "OG";
    String ENTITY_SHORT_FORM_ACCOUNT = "AC";
    String ENTITY_SHORT_FORM_ADDRESS = "AD";
    String ENTITY_SHORT_FORM_SOCIAL_MEDIA = "SM";
    String ENTITY_SHORT_FORM_DIGITAL_FOOTPRINT = "DF";
    String ENTITY_SHORT_FORM_EMAIL = "EM";
    String ENTITY_SHORT_FORM_REPORTING_ENTITY = "RI";
    String ENTITY_SHORT_FORM_TEXT = "TX";
    String ENTITY_SHORT_FORM_ALIAS = "AS";
    String ENTITY_SHORT_FORM_POLICE_ACTION = "PA";
    String ENTITY_SHORT_FORM_INDEX = "IX";

    //Internal User Type
    String PICS_USER = "PS";
    String NO_PICS_USER = "NP";
}
