package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusCalculatorKeyguardQuickAffordanceConfig_Factory implements Factory {
    public static OplusCalculatorKeyguardQuickAffordanceConfig newInstance(Context context, KeyguardStateController keyguardStateController, ActivityStarter activityStarter, Lazy lazy) {
        return new OplusCalculatorKeyguardQuickAffordanceConfig(context, keyguardStateController, activityStarter, lazy);
    }
}
