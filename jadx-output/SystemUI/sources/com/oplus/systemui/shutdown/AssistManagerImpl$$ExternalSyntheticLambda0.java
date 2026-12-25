package com.oplus.systemui.shutdown;

import com.android.systemui.Dependency;
import com.android.systemui.assist.AssistManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AssistManagerImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return (AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class);
    }
}
