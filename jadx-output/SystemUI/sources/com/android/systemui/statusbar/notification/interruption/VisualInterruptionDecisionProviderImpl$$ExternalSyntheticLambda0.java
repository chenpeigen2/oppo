package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class VisualInterruptionDecisionProviderImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VisualInterruptionDecisionProviderImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((NotifPipeline) this.f$0.notifPipeline.get()).getAllNotifs();
    }
}
