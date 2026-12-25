package com.android.systemui.statusbar.phone;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ AnchoredDraggableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialog systemUIDialog = this.f$0;
        AnchoredDraggableState anchoredDraggableState = this.f$1;
        int height = ((int) (((IntSize) obj).packedValue & 4294967295L)) - systemUIDialog.getHeight();
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda9 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda9 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda9();
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda9.f$0 = height;
        VarHandle.storeStoreFence();
        AnchoredDraggableState.updateAnchors$default(anchoredDraggableState, AnchoredDraggableKt.DraggableAnchors(systemUIDialogFactoryExtKt$$ExternalSyntheticLambda9));
        return Unit.INSTANCE;
    }
}
