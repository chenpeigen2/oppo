package com.android.systemui.statusbar.notification.collection;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda26 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeListBuilder f$0;
    public /* synthetic */ BundleEntry f$1;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda26(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.mPipelineState.getStateName() + " pruned empty bundle: " + this.f$1.getKey();
            default:
                ShadeListBuilder shadeListBuilder = this.f$0;
                BundleEntry bundleEntry = this.f$1;
                return shadeListBuilder.mPipelineState.getStateName() + " skip pruning bundle: " + bundleEntry.getKey() + " size: " + bundleEntry.getChildren().size();
        }
    }
}
