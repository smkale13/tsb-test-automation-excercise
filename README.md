# TSB Test Automation Exercise

Covers **all objectives** with UI (Selenium + Cucumber) and API (REST Assured) tests + Allure reporting.

## What’s covered
- UI:
  1) Customer Login scenarios + page validations (`features/login.feature`)
  2) Basic search in **Computers** (`features/search.feature`)
  3) Listing an item flow skeleton (`features/listing.feature`)
- API:
  1) Retrieve latest listings (`LatestListingsTest`)
  2) List an item (disabled example) + Validate payload (`ValidateListingTest`)
  3) **Updated exercise**: Validate categories + Motors subcategories (`CategoriesValidationTest`), with error/edge cases

## Run
```bash
mvn clean test -Dheadless=true -Dtm.base.web=https://www.tmsandbox.co.nz
```

Allure report:
```bash
mvn allure:serve
```

## Notes
- Update the placeholder CSS/XPath in page objects after inspecting the TM Sandbox DOM.
- For protected API calls, supply OAuth 1.0a credentials via env/system properties.
