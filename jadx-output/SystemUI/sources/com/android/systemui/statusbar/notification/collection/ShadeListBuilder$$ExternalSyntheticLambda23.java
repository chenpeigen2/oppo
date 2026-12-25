package com.android.systemui.statusbar.notification.collection;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda23 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ListEntry listEntry = (ListEntry) this.f$0;
                return "bundleNotifs: BundleEntry NULL for: " + listEntry.getKey() + " bundleId:" + ((String) this.f$1);
            default:
                return ((ShadeListBuilder) this.f$0).mPipelineState.getStateName() + " pruneIncompleteGroups size: " + ((List) this.f$1).size();
        }
    }
}
