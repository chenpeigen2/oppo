package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionInfo;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.util.Utils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CastDevice {
    public static final Companion Companion = new Companion();
    private final String description;
    private final String id;
    public final boolean isCasting;
    private final String name;
    private final CastOrigin origin;
    private final String shortLogString;
    private final CastState state;
    private final Object tag;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CastOrigin {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CastOrigin[] $VALUES;
        public static final CastOrigin MediaProjection;
        public static final CastOrigin MediaRouter;

        static {
            CastOrigin castOrigin = new CastOrigin("MediaRouter", 0);
            MediaRouter = castOrigin;
            CastOrigin castOrigin2 = new CastOrigin("MediaProjection", 1);
            MediaProjection = castOrigin2;
            CastOrigin[] castOriginArr = {castOrigin, castOrigin2};
            $VALUES = castOriginArr;
            $ENTRIES = EnumEntriesKt.enumEntries(castOriginArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CastOrigin valueOf(String str) {
            return (CastOrigin) Enum.valueOf(CastOrigin.class, str);
        }

        public static CastOrigin[] values() {
            return (CastOrigin[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CastState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CastState[] $VALUES;
        public static final CastState Connected;
        public static final CastState Connecting;
        public static final CastState Disconnected;

        static {
            CastState castState = new CastState("Disconnected", 0);
            Disconnected = castState;
            CastState castState2 = new CastState("Connecting", 1);
            Connecting = castState2;
            CastState castState3 = new CastState("Connected", 2);
            Connected = castState3;
            CastState[] castStateArr = {castState, castState2, castState3};
            $VALUES = castStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(castStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CastState valueOf(String str) {
            return (CastState) Enum.valueOf(CastState.class, str);
        }

        public static CastState[] values() {
            return (CastState[]) $VALUES.clone();
        }
    }

    public CastDevice(String str, String str2, String str3, CastState castState, CastOrigin castOrigin, Object obj) {
        this.id = str;
        this.name = str2;
        this.description = str3;
        this.state = castState;
        this.origin = castOrigin;
        this.tag = obj;
        this.isCasting = castState == CastState.Connecting || castState == CastState.Connected;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("CastDevice(id=", str, " name=", str2, " description=");
        sbM.append(str3);
        sbM.append(" state=");
        sbM.append(castState);
        sbM.append(" origin=");
        sbM.append(castOrigin);
        sbM.append(")");
        this.shortLogString = sbM.toString();
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final CastState component4() {
        return this.state;
    }

    public final CastOrigin component5() {
        return this.origin;
    }

    public final Object component6() {
        return this.tag;
    }

    public final CastDevice copy(String str, String str2, String str3, CastState castState, CastOrigin castOrigin, Object obj) {
        return new CastDevice(str, str2, str3, castState, castOrigin, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        return Intrinsics.areEqual(this.id, castDevice.id) && Intrinsics.areEqual(this.name, castDevice.name) && Intrinsics.areEqual(this.description, castDevice.description) && this.state == castDevice.state && this.origin == castDevice.origin && Intrinsics.areEqual(this.tag, castDevice.tag);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final CastOrigin getOrigin() {
        return this.origin;
    }

    public final String getShortLogString() {
        return this.shortLogString;
    }

    public final CastState getState() {
        return this.state;
    }

    public final Object getTag() {
        return this.tag;
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (this.origin.hashCode() + ((this.state.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        Object obj = this.tag;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.description;
        CastState castState = this.state;
        CastOrigin castOrigin = this.origin;
        Object obj = this.tag;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("CastDevice(id=", str, ", name=", str2, ", description=");
        sbM.append(str3);
        sbM.append(", state=");
        sbM.append(castState);
        sbM.append(", origin=");
        sbM.append(castOrigin);
        sbM.append(", tag=");
        sbM.append(obj);
        sbM.append(")");
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        public final CastDevice toCastDevice(MediaProjectionInfo mediaProjectionInfo, Context context, PackageManager packageManager, CastControllerLogger castControllerLogger) {
            String packageName = mediaProjectionInfo.getPackageName();
            String packageName2 = mediaProjectionInfo.getPackageName();
            if (Utils.isHeadlessRemoteDisplayProvider(packageManager, packageName2)) {
                packageName2 = "";
            } else {
                final int i = 0;
                try {
                    CharSequence charSequenceLoadLabel = packageManager.getApplicationInfo(packageName2, 0).loadLabel(packageManager);
                    if (TextUtils.isEmpty(charSequenceLoadLabel)) {
                        LogLevel logLevel = LogLevel.WARNING;
                        Function1 function1 = new Function1() { // from class: com.android.systemui.statusbar.policy.CastDevice$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                String str1;
                                String str;
                                LogMessage logMessage = (LogMessage) obj;
                                switch (i) {
                                    case 0:
                                        str1 = logMessage.getStr1();
                                        str = "No label found for package: ";
                                        break;
                                    default:
                                        str1 = logMessage.getStr1();
                                        str = "Error getting appName for package=";
                                        break;
                                }
                                return FileProvider$$ExternalSyntheticOutline0.m(str, str1);
                            }
                        };
                        LogBuffer logger = castControllerLogger.getLogger();
                        LogBuffer.Companion.getClass();
                        if (!LogBuffer.isLogBufferDisabled) {
                            LogMessage logMessageObtain = logger.obtain("#getAppName", logLevel, function1, null);
                            logMessageObtain.setStr1(packageName2);
                            logger.commit(logMessageObtain);
                        }
                    } else {
                        packageName2 = charSequenceLoadLabel.toString();
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    LogLevel logLevel2 = LogLevel.WARNING;
                    final int i2 = 1;
                    Function1 function12 = new Function1() { // from class: com.android.systemui.statusbar.policy.CastDevice$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            String str1;
                            String str;
                            LogMessage logMessage = (LogMessage) obj;
                            switch (i2) {
                                case 0:
                                    str1 = logMessage.getStr1();
                                    str = "No label found for package: ";
                                    break;
                                default:
                                    str1 = logMessage.getStr1();
                                    str = "Error getting appName for package=";
                                    break;
                            }
                            return FileProvider$$ExternalSyntheticOutline0.m(str, str1);
                        }
                    };
                    LogBuffer logger2 = castControllerLogger.getLogger();
                    LogBuffer.Companion.getClass();
                    if (!LogBuffer.isLogBufferDisabled) {
                        LogMessage logMessageObtain2 = logger2.obtain("#getAppName", logLevel2, function12, e);
                        logMessageObtain2.setStr1(packageName2);
                        logger2.commit(logMessageObtain2);
                    }
                }
            }
            return new CastDevice(packageName, packageName2, context.getString(R.string.quick_settings_casting), CastState.Connected, CastOrigin.MediaProjection, mediaProjectionInfo);
        }

        public final CastDevice toCastDevice(MediaRouter.RouteInfo routeInfo, Context context) {
            CastState castState;
            if (routeInfo.getStatusCode() == 2) {
                castState = CastState.Connecting;
            } else if (!routeInfo.isSelected() && routeInfo.getStatusCode() != 6) {
                castState = CastState.Disconnected;
            } else {
                castState = CastState.Connected;
            }
            CastState castState2 = castState;
            String string = routeInfo.getTag().toString();
            CharSequence name = routeInfo.getName(context);
            String string2 = name != null ? name.toString() : null;
            CharSequence description = routeInfo.getDescription();
            return new CastDevice(string, string2, description != null ? description.toString() : null, castState2, CastOrigin.MediaRouter, routeInfo);
        }
    }
}
