package com.oplus.systemui.keyguard.launcher.flag;

import android.os.SystemProperties;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLauncherFlag {
    public static final OplusLauncherFlag INSTANCE = new OplusLauncherFlag();
    private static final String PROPERTY_ONESHOT_ENABLED = "persist.debug.oneshot.enabled";
    private static final String TAG = "OplusLauncherFlag";
    private static volatile Boolean cachedOneShotEnabled;

    public static final boolean isOneShotEnabled() {
        Boolean bool = cachedOneShotEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        INSTANCE.getClass();
        boolean z = false;
        boolean z2 = FeatureOption.isLauncherOneShotSupport() == null || !Intrinsics.areEqual(FeatureOption.isLauncherOneShotSupport(), Boolean.FALSE);
        boolean z3 = SystemProperties.getBoolean(PROPERTY_ONESHOT_ENABLED, true);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("readAndCacheOneShotEnabled(), isLauncherOneShotSupport = ", ", isPropertiesSupport = ", "OplusLauncherFlag-->", z2, z3));
        }
        if (z2 && z3) {
            z = true;
        }
        cachedOneShotEnabled = Boolean.valueOf(z);
        return z;
    }
}
