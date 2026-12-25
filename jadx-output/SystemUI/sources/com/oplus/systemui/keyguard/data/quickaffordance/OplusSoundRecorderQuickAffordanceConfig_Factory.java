package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.media.AudioManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusSoundRecorderQuickAffordanceConfig_Factory implements Factory {
    public static OplusSoundRecorderQuickAffordanceConfig newInstance(Context context, Lazy lazy, UserTracker userTracker, Lazy lazy2, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AudioManager audioManager) {
        return new OplusSoundRecorderQuickAffordanceConfig(context, lazy, userTracker, lazy2, statusBarKeyguardViewManager, audioManager);
    }
}
