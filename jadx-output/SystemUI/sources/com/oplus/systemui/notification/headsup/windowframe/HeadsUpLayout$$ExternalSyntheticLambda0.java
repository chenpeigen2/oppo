package com.oplus.systemui.notification.headsup.windowframe;

import com.android.systemui.Dependency;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpLayout$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HeadsUpLayout.Companion companion = HeadsUpLayout.Companion;
        return (AmbientState) Dependency.sDependency.getDependencyInner(AmbientState.class);
    }
}
