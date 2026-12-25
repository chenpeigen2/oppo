package com.oplus.systemui.plugins.qs.customize.component;

import com.oplus.systemui.plugins.qs.customize.component.OplusQSPersonalComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final /* synthetic */ class OplusQSPersonalComponent$cellSizeChangeProxy$2$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        OplusQSPersonalComponent oplusQSPersonalComponent = (OplusQSPersonalComponent) this.receiver;
        OplusQSPersonalComponent.Companion companion = OplusQSPersonalComponent.Companion;
        oplusQSPersonalComponent.updateRecyclerViewVisible(iIntValue);
        return Unit.INSTANCE;
    }
}
