package com.oplus.systemui.plugins.qs.customize.component;

import com.oplus.systemui.plugins.qs.customize.component.OplusQSLeftBTilesComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final /* synthetic */ class OplusQSLeftBTilesComponent$cellSizeChangeProxy$2$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent = (OplusQSLeftBTilesComponent) this.receiver;
        OplusQSLeftBTilesComponent.Companion companion = OplusQSLeftBTilesComponent.Companion;
        oplusQSLeftBTilesComponent.updateRecyclerViewVisible$2(iIntValue);
        return Unit.INSTANCE;
    }
}
