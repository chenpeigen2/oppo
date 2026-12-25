package com.oplus.systemui.keyguard.data.personalise;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PersonalityDataProvider$savePersonalityData$1$1$5 implements Runnable {
    public static final PersonalityDataProvider$savePersonalityData$1$1$5 INSTANCE = new PersonalityDataProvider$savePersonalityData$1$1$5();

    @Override // java.lang.Runnable
    public final void run() {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKgdImmersiveController().requestExitImmersiveState("savePersonalityData", 222);
    }
}
