package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.Dependency;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class VisualStabilityCoordinatorExImpl$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return (GroupMembershipManager) Dependency.sDependency.getDependencyInner(GroupMembershipManager.class);
    }
}
