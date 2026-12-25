package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.Dependency;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusExpandableViewStateExImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusExpandableViewStateExImpl.Companion companion = OplusExpandableViewStateExImpl.Companion;
        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
    }
}
