package com.android.systemui.assist;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistManager$$ExternalSyntheticLambda4 implements Supplier {
    public /* synthetic */ AssistManager f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return Boolean.valueOf(this.f$0.mAssistUtils.activeServiceSupportsLaunchFromKeyguard());
    }
}
