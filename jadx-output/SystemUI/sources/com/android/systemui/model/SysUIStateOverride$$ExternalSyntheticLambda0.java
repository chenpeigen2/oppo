package com.android.systemui.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SysUIStateOverride$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SysUIStateOverride f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SysUIStateOverride sysUIStateOverride = this.f$0;
        ((Long) obj).getClass();
        if (((Integer) obj2).intValue() == 0) {
            sysUIStateOverride.commitUpdate();
        }
        return Unit.INSTANCE;
    }
}
