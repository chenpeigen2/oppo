package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DepthTracker$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DepthTracker f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MuxNode f$2;

    public /* synthetic */ DepthTracker$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DepthTracker.m5826$r8$lambda$7ZobJQkvZTUfxiMcPBbfO3fIKU(this.f$0, this.f$1, this.f$2, (MutableScatterSet) obj);
            default:
                return DepthTracker.$r8$lambda$hj84lBs73oIm9ykfEegwotsr2k0(this.f$0, this.f$1, this.f$2, (MutableScatterSet) obj);
        }
    }
}
