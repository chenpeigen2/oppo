package com.android.wm.shell.pinnedlayer.phone;

import android.graphics.Rect;
import android.view.SurfaceControl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class PinnedLayerHandler$animate$1$animator$2 extends FunctionReferenceImpl implements Function3 {
    public PinnedLayerHandler$animate$1$animator$2(Object obj) {
        super(3, obj, PinnedLayerUiState.class, "onResizeMoveUpdated", "onResizeMoveUpdated(ILandroid/view/SurfaceControl$Transaction;Landroid/graphics/Rect;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).intValue(), (SurfaceControl.Transaction) obj2, (Rect) obj3);
    }

    public final Boolean invoke(int i, SurfaceControl.Transaction transaction, Rect rect) {
        return Boolean.valueOf(((PinnedLayerUiState) this.receiver).onResizeMoveUpdated(i, transaction, rect));
    }
}
