package com.tsb.tests.api.apirunners;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("junit-jupiter")
@SelectPackages("com.tsb.tests.api")   // where your API tests live
@IncludeTags("api")                    // only run tests tagged @Tag("api")
public class ApiTestSuite {}
