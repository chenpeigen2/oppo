package com.android.systemui.statusbar.notification.collection;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda31 implements Function0 {
    public /* synthetic */ ShadeListBuilder f$0;
    public /* synthetic */ PipelineEntry f$1;
    public /* synthetic */ GroupEntry f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.mPipelineState.getStateName() + " oldEntry:" + this.f$1.getKey() + " groupToRemove:" + this.f$2.getKey();
    }
}
