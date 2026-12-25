package com.android.systemui.biometrics;

import android.content.res.Resources;
import com.android.keyguard.logging.BiometricMessageDeferralLogger;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import dagger.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceHelpMessageDeferral extends BiometricMessageDeferral {
    private final String id;
    private final Lazy systemClock;

    public FaceHelpMessageDeferral(Resources resources, BiometricMessageDeferralLogger biometricMessageDeferralLogger, DumpManager dumpManager, String str, Lazy lazy) {
        super(ArraysKt___ArraysKt.toHashSet(resources.getIntArray(R.array.config_face_help_msgs_defer_until_timeout)), ArraysKt___ArraysKt.toHashSet(resources.getIntArray(R.array.config_face_help_msgs_ignore)), resources.getFloat(R.dimen.config_face_help_msgs_defer_until_timeout_threshold), resources.getInteger(R.integer.config_face_help_msgs_defer_analyze_timeframe), biometricMessageDeferralLogger, dumpManager, str, lazy);
        this.id = str;
        this.systemClock = lazy;
    }

    public final String getId() {
        return this.id;
    }

    public final Lazy getSystemClock() {
        return this.systemClock;
    }
}
