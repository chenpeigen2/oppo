package com.oplusos.systemui.common.multiuser;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MultiUserManager$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((IMultiUserListener) obj).onSwitched(this.f$0);
        return Unit.INSTANCE;
    }
}
