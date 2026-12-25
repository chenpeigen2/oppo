package com.oplus.pantaconnect.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import com.oplus.pantaconnect.sdk.exception.InitializationException;
import com.oplus.pantaconnect.sdk.logger.AndroidLogger;
import com.oplus.pantaconnect.sdk.logger.DefaultLogger;
import com.oplus.pantaconnect.sdk.logger.Logger;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PlatformInitialization {
    private static final String PTC_PACKAGE_NAME = "com.heytap.accessory";
    private static final String PTC_VERSION_METADATA_KEY = "com.oplus.pantaconnect.support";
    private static Context applicationContext;
    private static volatile String frameworkVersionName;
    private static Function0 initSdkExtension;
    private static SdkExtension sdkExtension;
    public static final PlatformInitialization INSTANCE = new PlatformInitialization();
    private static Logger platformLogger = new DefaultLogger();

    private PlatformInitialization() {
    }

    private final SdkLogger getSdkLogger() {
        return SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "PlatformInitialization", null, 2, null);
    }

    public static final void init(Context context, Logger logger) {
        PlatformInitialization platformInitialization = INSTANCE;
        platformLogger = logger;
        if (context != null) {
            applicationContext = context;
            platformInitialization.getSdkLogger().info("sdk init");
        } else {
            platformInitialization.getSdkLogger().error("sdk init context null!");
        }
        platformInitialization.setSdkExtension();
    }

    public static /* synthetic */ void init$default(Context context, Logger logger, int i, Object obj) {
        if ((i & 2) != 0) {
            logger = new AndroidLogger();
        }
        init(context, logger);
    }

    public static final boolean isSupportPTC() {
        try {
            int i = INSTANCE.getContext().getPackageManager().getApplicationInfo("com.heytap.accessory", 128).metaData.getInt(PTC_VERSION_METADATA_KEY);
            SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "isSupportPTC", null, 2, null).error("isSupportPTC, packageName=com.heytap.accessory, ptcVersion=" + i);
            return i > 0;
        } catch (PackageManager.NameNotFoundException e) {
            SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "isSupportPTC", null, 2, null).error("Package not found: com.heytap.accessory", e);
            return false;
        }
    }

    public final void clearFrameworkVersionName$core_release() {
        frameworkVersionName = null;
    }

    public final void clearSdkExtension() {
        sdkExtension = null;
    }

    public final Context getContext() throws InitializationException {
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        getSdkLogger().error("context null, check initialization maybe be error!");
        throw new InitializationException(0, null, 3, null);
    }

    public final String getFrameworkVersionName$core_release() {
        String str = frameworkVersionName;
        if (str != null) {
            return str;
        }
        try {
            String str2 = getContext().getPackageManager().getPackageInfo("com.heytap.accessory", 0).versionName;
            frameworkVersionName = str2;
            return str2;
        } catch (PackageManager.NameNotFoundException unused) {
            return "Not installed.";
        } catch (InitializationException e) {
            StringBuilder sbCarambola = carambola.carambola("getFrameworkVersionName error, ");
            sbCarambola.append(e.getMessage());
            return sbCarambola.toString();
        }
    }

    public final Function0 getInitSdkExtension() {
        return initSdkExtension;
    }

    public final Logger getPlatformLogger() {
        return platformLogger;
    }

    public final SdkExtension getSdkExtension() {
        return sdkExtension;
    }

    public final void setInitSdkExtension(Function0 function0) {
        initSdkExtension = function0;
    }

    public final void setPlatformLogger(Logger logger) {
        platformLogger = logger;
    }

    public final void setSdkExtension() {
        Function0 function0 = initSdkExtension;
        sdkExtension = function0 != null ? (SdkExtension) function0.invoke() : null;
    }

    public final void setSdkExtension(SdkExtension sdkExtension2) {
        sdkExtension = sdkExtension2;
    }

    public static final void init(Context context) {
        init$default(context, null, 2, null);
    }
}
