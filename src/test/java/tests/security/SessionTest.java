package tests.security;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.LoggerUtils;

public class SessionTest extends BaseTest {

    @Test(description = "Validate session management")
    public void testSessionManagement() {
        LoggerUtils.info("Running SessionTest.testSessionManagement");
        // TODO: validate session expiry, renewal
    }
}

