package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ BoxScope f$0;
    public /* synthetic */ ResizeHandleUiState f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ AnchoredDraggableState f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ Modifier f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BoxScope boxScope = this.f$0;
        ResizeHandleUiState resizeHandleUiState = this.f$1;
        AnchoredDraggableState anchoredDraggableState = this.f$2;
        Function0 function0 = this.f$3;
        Function0 function02 = this.f$4;
        Function0 function03 = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        Function0 function04 = this.f$8;
        Modifier modifier = this.f$9;
        int i = this.f$10;
        ((Integer) obj2).getClass();
        ResizeableItemFrameKt.m5656UnifiedResizeHandleY92LkZI(boxScope, resizeHandleUiState, anchoredDraggableState, function0, function02, function03, f, f2, function04, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
