package com.oplus.systemui.volume.repository;

import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MultiMediaRepository$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ MultiMediaRepository f$0;
    public /* synthetic */ HashSet f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.syncMultiMediaUiWithPreparedData((List) obj, this.f$1, this.f$2, this.f$3, this.f$4);
        return Unit.INSTANCE;
    }
}
