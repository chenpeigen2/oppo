package com.android.systemui.keyguard;

import android.os.Handler;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.wakelock.WakeLockLogger;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardSliceProvider_MembersInjector implements MembersInjector {
    public static void injectMBgHandler(KeyguardSliceProvider keyguardSliceProvider, Handler handler) {
        keyguardSliceProvider.mBgHandler = handler;
    }

    public static void injectMUserTracker(KeyguardSliceProvider keyguardSliceProvider, UserTracker userTracker) {
        keyguardSliceProvider.mUserTracker = userTracker;
    }

    public static void injectMWakeLockLogger(KeyguardSliceProvider keyguardSliceProvider, WakeLockLogger wakeLockLogger) {
        keyguardSliceProvider.mWakeLockLogger = wakeLockLogger;
    }
}
