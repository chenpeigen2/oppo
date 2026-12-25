package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.os.UserManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusShopeePayScanQuickAffordanceConfig_Factory implements Factory {
    public static OplusShopeePayScanQuickAffordanceConfig newInstance(Context context, Lazy lazy, Lazy lazy2, UserTracker userTracker, StatusBarKeyguardViewManager statusBarKeyguardViewManager, UserManager userManager) {
        return new OplusShopeePayScanQuickAffordanceConfig(context, lazy, lazy2, userTracker, statusBarKeyguardViewManager, userManager);
    }
}
