package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider.LowerRegionElement;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenLowerRegionElementProvider f$0;

    public /* synthetic */ LockscreenLowerRegionElementProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenLowerRegionElementProvider lockscreenLowerRegionElementProvider = this.f$0;
        switch (i) {
            case 0:
                return CollectionsKt__CollectionsJVMKt.listOf(lockscreenLowerRegionElementProvider.new LowerRegionElement());
            default:
                return lockscreenLowerRegionElementProvider.viewModelFactory.create();
        }
    }
}
