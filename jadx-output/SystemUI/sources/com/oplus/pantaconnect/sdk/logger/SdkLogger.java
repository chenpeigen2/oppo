package com.oplus.pantaconnect.sdk.logger;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.logger.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SdkLogger {
    public static final Companion Companion = new Companion(null);
    private final Logger logger;
    private final String tag;

    private SdkLogger(String str, Logger logger) {
        this.tag = str;
        this.logger = logger;
    }

    public static final SdkLogger getDefault(String str, Logger logger) {
        return Companion.getDefault(str, logger);
    }

    private final void logger(String str, Logger.Level level) {
        if (str == null) {
            str = "empty";
        }
        this.logger.log(level, this.tag, str);
    }

    public final void debug(String str) {
        logger(str, Logger.Level.DEBUG);
    }

    public final void error(String str, Throwable th) {
        StringBuilder sbCarambola = carambola.carambola(str);
        sbCarambola.append(th != null ? th.getMessage() : null);
        logger(sbCarambola.toString(), Logger.Level.ERROR);
    }

    public final void info(String str) {
        logger(str, Logger.Level.INFO);
    }

    public final void printPTCSdkInfo() {
        StringBuilder sbCarambola = carambola.carambola("PantaConnect Framework version: ");
        sbCarambola.append(PlatformInitialization.INSTANCE.getFrameworkVersionName$core_release());
        sbCarambola.append(", PantaConnect SDK version: 1.0.2-beta387371a, SDK build time: 202504021521, SDK commit id: 387371a");
        logger(sbCarambola.toString(), Logger.Level.INFO);
    }

    public final void warning(String str, Throwable th) {
        StringBuilder sbCarambola = carambola.carambola(str);
        sbCarambola.append(th != null ? th.getMessage() : null);
        logger(sbCarambola.toString(), Logger.Level.WARNING);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SdkLogger getDefault$default(Companion companion, String str, Logger logger, int i, Object obj) {
            if ((i & 2) != 0) {
                logger = PlatformInitialization.INSTANCE.getPlatformLogger();
            }
            return companion.getDefault(str, logger);
        }

        public final SdkLogger getDefault(String str, Logger logger) {
            return new SdkLogger(FileProvider$$ExternalSyntheticOutline0.m("PTC.SDK.", str), logger, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SdkLogger(String str, Logger logger, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, logger);
    }

    public final void error(String str) {
        logger(str, Logger.Level.ERROR);
    }

    public final void warning(String str) {
        logger(str, Logger.Level.WARNING);
    }
}
