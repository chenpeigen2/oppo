package com.android.systemui.shade;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeExpansionStateManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeExpansionStateManager f$0;

    public /* synthetic */ ShadeExpansionStateManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ShadeExpansionStateManager shadeExpansionStateManager = this.f$0;
        switch (i) {
            case 0:
                return ShadeExpansionStateManager.$r8$lambda$ZEAaqRwg86WATJQyEwhayq88Abc(shadeExpansionStateManager, ((Integer) obj).intValue());
            case 1:
                return ShadeExpansionStateManager.$r8$lambda$7Uk5NsNSIThrXfwNZTmIDyZcwmk(shadeExpansionStateManager, ((Integer) obj).intValue());
            default:
                return ShadeExpansionStateManager.$r8$lambda$VMnVNRG3lFg8nojaeYJJD3kf9uw(shadeExpansionStateManager, (ShadeExpansionChangeEvent) obj);
        }
    }
}
