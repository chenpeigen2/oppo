package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.os.UserHandle;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusFlashlightQuickAffordanceConfig_Factory implements Factory {
    public static OplusFlashlightQuickAffordanceConfig newInstance(Context context, Lazy lazy, UserHandle userHandle) {
        return new OplusFlashlightQuickAffordanceConfig(context, lazy, userHandle);
    }
}
