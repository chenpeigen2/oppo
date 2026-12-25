package com.android.wm.shell.pinnedlayer.phone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class PinnedLayerHandler$animate$1$animator$3 extends FunctionReferenceImpl implements Function1 {
    public PinnedLayerHandler$animate$1$animator$3(Object obj) {
        super(1, obj, PinnedLayerUiState.class, "onResizeMoveEnded", "onResizeMoveEnded(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((PinnedLayerUiState) this.receiver).onResizeMoveEnded(i);
    }
}
