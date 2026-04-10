package com.qa.framework.driver;

/**
 * Enum representing all supported driver/platform types.
 * Adding a new platform (e.g., FIRETV) means adding one value here
 * and one case in DriverFactory — nothing else changes.
 */
public enum DriverType {
    CHROME,
    FIREFOX,
    EDGE,
    ANDROID,
    IOS
}
