package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ PointerInputScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        PointerInputScope pointerInputScope = this.f$1;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        if (!ref$BooleanRef.element && Math.abs(fFloatValue) > pointerInputScope.getViewConfiguration().getTouchSlop()) {
            pointerInputChange.consume();
        }
        return Unit.INSTANCE;
    }
}
