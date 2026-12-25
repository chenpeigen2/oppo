package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusPhoneQuickAffordanceConfig_Factory implements Factory {
    public static OplusPhoneQuickAffordanceConfig newInstance(Context context, Lazy lazy, UserTracker userTracker, Lazy lazy2, Lazy lazy3) {
        return new OplusPhoneQuickAffordanceConfig(context, lazy, userTracker, lazy2, lazy3);
    }
}
