package com.android.systemui.statusbar.notification.collection;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda28 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeListBuilder f$0;
    public /* synthetic */ GroupEntry f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda28(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ShadeListBuilder shadeListBuilder = this.f$0;
                GroupEntry groupEntry = this.f$1;
                return shadeListBuilder.mPipelineState.getStateName() + " pruneGroupEntry " + groupEntry.getKey() + " hasSummary:" + this.f$2 + " childCount:" + ((List) this.f$3).size();
            default:
                ShadeListBuilder shadeListBuilder2 = this.f$0;
                String str = (String) this.f$3;
                GroupEntry groupEntry2 = this.f$1;
                return shadeListBuilder2.mPipelineState.getStateName() + " " + str + " => promote child prune group:" + groupEntry2.getKey() + " parent: " + groupEntry2.getAttachState().getParent().getKey() + " inBundle:" + this.f$2;
        }
    }
}
