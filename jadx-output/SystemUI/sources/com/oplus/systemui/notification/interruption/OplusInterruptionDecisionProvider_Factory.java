package com.oplus.systemui.notification.interruption;

import com.android.systemui.InitController;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusInterruptionDecisionProvider_Factory implements Factory {
    public static OplusInterruptionDecisionProvider newInstance(InitController initController, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider) {
        return new OplusInterruptionDecisionProvider(initController, visualInterruptionDecisionProvider);
    }
}
