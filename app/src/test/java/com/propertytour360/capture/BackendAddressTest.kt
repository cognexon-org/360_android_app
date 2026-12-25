package com.propertytour360.capture

import com.propertytour360.capture.data.AppPreferences
import org.junit.Assert.assertEquals
import org.junit.Test

class BackendAddressTest {
    @Test fun officeAddressesStayOnHttp() {
        assertEquals("http://192.168.1.20:3000/", AppPreferences.normalizeBaseUrl("192.168.1.20:3000"))
        assertEquals("http://10.0.2.2:3000/", AppPreferences.normalizeBaseUrl(" 10.0.2.2:3000/ "))
        assertEquals("http://172.20.0.4/", AppPreferences.normalizeBaseUrl("172.20.0.4"))
    }

    @Test fun publicAddressesDefaultToHttps() {
        assertEquals("https://api.example.com/", AppPreferences.normalizeBaseUrl("api.example.com"))
        assertEquals("http://api.example.com/", AppPreferences.normalizeBaseUrl("http://api.example.com"))
        assertEquals("https://172.40.0.4/", AppPreferences.normalizeBaseUrl("172.40.0.4"))
    }
}
