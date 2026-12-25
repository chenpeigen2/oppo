package com.oplus.systemui.notification;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import com.android.systemui.DependencyEx;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationExtFlag {
    public static final NotificationExtFlag INSTANCE = new NotificationExtFlag();
    public static final boolean OPLUS_HEADSUP;
    private static final String TAG = "NotificationExtFlag";
    public static final boolean USE_OPLUS_PHYSICAL;

    static {
        boolean z;
        Boolean booleanStrictOrNull;
        boolean zBooleanValue = true;
        if (Build.isDebuggable()) {
            z = SystemProperties.getBoolean("oplus_physical", true);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, DozeLogger$$ExternalSyntheticOutline0.m("USE_OPLUS_PHYSICAL=", ",", System.getProperty("oplus_physical"), z), null, 8);
        } else {
            z = true;
        }
        USE_OPLUS_PHYSICAL = z;
        if (Build.isDebuggable()) {
            Context context = (Context) DependencyEx.sDependency.getDependency(Context.class);
            String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), "oplus_headsup", context.getUserId());
            if (stringForUser != null && (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(stringForUser)) != null) {
                zBooleanValue = booleanStrictOrNull.booleanValue();
            }
        }
        OPLUS_HEADSUP = zBooleanValue;
    }
}
