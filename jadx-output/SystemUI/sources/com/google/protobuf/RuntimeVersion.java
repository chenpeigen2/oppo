package com.google.protobuf;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Locale;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeVersion {
    public static final RuntimeDomain DOMAIN;
    public static final int MAJOR = 4;
    private static final int MAX_WARNING_COUNT = 20;
    public static final int MINOR = 33;
    public static final RuntimeDomain OSS_DOMAIN;
    public static final int OSS_MAJOR = 4;
    public static final int OSS_MINOR = 33;
    public static final int OSS_PATCH = 1;
    public static final String OSS_SUFFIX = "";
    public static final int PATCH = 1;
    public static final String SUFFIX = "";
    private static final String VERSION_STRING;
    private static final Logger logger;
    static int majorWarningLoggedCount;
    static int minorWarningLoggedCount;
    static boolean preleaseRuntimeWarningLogged;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProtobufRuntimeVersionException extends RuntimeException {
        public ProtobufRuntimeVersionException(String str) {
            super(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum RuntimeDomain {
        GOOGLE_INTERNAL,
        PUBLIC
    }

    static {
        RuntimeDomain runtimeDomain = RuntimeDomain.PUBLIC;
        OSS_DOMAIN = runtimeDomain;
        DOMAIN = runtimeDomain;
        majorWarningLoggedCount = 0;
        minorWarningLoggedCount = 0;
        preleaseRuntimeWarningLogged = false;
        VERSION_STRING = versionString(4, 33, 1, "");
        logger = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private RuntimeVersion() {
    }

    private static boolean checkDisabled() {
        String str = System.getenv("TEMPORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        return str != null && str.equals("true");
    }

    public static void validateProtobufGencodeVersion(RuntimeDomain runtimeDomain, int i, int i2, int i3, String str, String str2) {
        validateProtobufGencodeVersionImpl(runtimeDomain, i, i2, i3, str, str2);
    }

    private static void validateProtobufGencodeVersionImpl(RuntimeDomain runtimeDomain, int i, int i2, int i3, String str, String str2) {
        String strVersionString;
        if (checkDisabled()) {
            return;
        }
        if (i < 0 || i2 < 0 || i3 < 0) {
            throw new ProtobufRuntimeVersionException("Invalid gencode version: " + versionString(i, i2, i3, str));
        }
        RuntimeDomain runtimeDomain2 = DOMAIN;
        if (runtimeDomain != runtimeDomain2) {
            Locale locale = Locale.US;
            throw new ProtobufRuntimeVersionException("Detected mismatched Protobuf Gencode/Runtime domains when loading " + str2 + ": gencode " + runtimeDomain + ", runtime " + runtimeDomain2 + ". Cross-domain usage of Protobuf is not supported.");
        }
        if (i == 4 && i2 == 33 && i3 == 1 && str.equals("")) {
            return;
        }
        if (i == 4) {
            strVersionString = null;
        } else {
            if (i != 3 || majorWarningLoggedCount >= 20) {
                Locale locale2 = Locale.US;
                throw new ProtobufRuntimeVersionException(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Detected mismatched Protobuf Gencode/Runtime major versions when loading ", str2, ": gencode ", versionString(i, i2, i3, str), ", runtime "), VERSION_STRING, ". Same major version is required."));
            }
            strVersionString = versionString(i, i2, i3, str);
            Logger logger2 = logger;
            Locale locale3 = Locale.US;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m(" Protobuf gencode version ", strVersionString, " is exactly one major version older than the runtime version ", VERSION_STRING, " at ");
            sbM.append(str2);
            sbM.append(". Please update the gencode to avoid compatibility violations in the next runtime release.");
            logger2.warning(sbM.toString());
            majorWarningLoggedCount++;
        }
        if (33 < i2 || (i2 == 33 && 1 < i3)) {
            if (strVersionString == null) {
                strVersionString = versionString(i, i2, i3, str);
            }
            Locale locale4 = Locale.US;
            throw new ProtobufRuntimeVersionException(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Detected incompatible Protobuf Gencode/Runtime versions when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Runtime version cannot be older than the linked gencode version."));
        }
        if (str.isEmpty()) {
            return;
        }
        if (!str.isEmpty()) {
            if (strVersionString == null) {
                strVersionString = versionString(i, i2, i3, str);
            }
            Locale locale5 = Locale.US;
            throw new ProtobufRuntimeVersionException(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Prerelease gencode must be used with the same runtime."));
        }
        if (i == 4 && i2 == 33 && i3 == 1) {
            if (strVersionString == null) {
                strVersionString = versionString(i, i2, i3, str);
            }
            Locale locale6 = Locale.US;
            throw new ProtobufRuntimeVersionException(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading ", str2, ": gencode ", strVersionString, ", runtime "), VERSION_STRING, ". Prelease runtimes must only be used with exact match gencode (including suffix) or non-prerelease gencode versions of a lower version."));
        }
    }

    private static String versionString(int i, int i2, int i3, String str) {
        Locale locale = Locale.US;
        return i + "." + i2 + "." + i3 + str;
    }
}
