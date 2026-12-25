package com.oplus.systemui.qs;

import com.android.systemui.qs.QSNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSContainerImplController$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ OplusQSContainerImplController f$0;
    public /* synthetic */ QSNode f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.f$0.updateNodeState(this.f$1, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
        return Unit.INSTANCE;
    }
}
