package com.oplus.flashbackmsgsdk;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MonitorConfig {
    public static final String SERVICE_ACTION;
    public static final String SERVICE_COMPONENT_NAME;
    public static final String SERVICE_PKG;
    public static final String SERVICE_TYPE;

    static {
        byte[] bArrDecode = Base64.decode("Y29tLmFuZHJvaWQuc3lzdGVtdWk=", 0);
        Charset charset = StandardCharsets.UTF_8;
        SERVICE_PKG = new String(bArrDecode, charset);
        SERVICE_ACTION = new String(Base64.decode("b3BsdXMuaW50ZW50LmFjdGlvbi5GTEFTSF9WSUVXU19TRVJWSUNF", 0), charset);
        SERVICE_COMPONENT_NAME = new String(Base64.decode("Y29tLm9wbHVzLmZsYXNoYmFjay5zZXJ2aWNlLkZsYXNoVmlld3NTZXJ2aWNl", 0), charset);
        SERVICE_TYPE = new String(Base64.decode("bW9uaXRvcg==", 0), charset);
        new String(Base64.decode("Zmxhc2hfdmlld3NfZm9yX2FpcnZpZXdfZW5hYmxl", 0), charset);
        new String(Base64.decode("Zmxhc2hfdmlld3NfbXNnX2Zvcl9haXJ2aWV3X2VuYWJsZQ==", 0), charset);
    }
}
