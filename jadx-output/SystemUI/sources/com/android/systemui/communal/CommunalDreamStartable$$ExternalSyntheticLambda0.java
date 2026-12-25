package com.android.systemui.communal;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalDreamStartable$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CommunalDreamStartable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0.dreamManager.canStartDreaming(((Boolean) obj).booleanValue()));
    }
}
