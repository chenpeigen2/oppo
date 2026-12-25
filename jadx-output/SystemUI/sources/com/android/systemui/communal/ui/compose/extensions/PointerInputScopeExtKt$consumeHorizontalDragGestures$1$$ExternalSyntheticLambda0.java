package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ Rect f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        Rect rect = this.f$1;
        Offset offset = (Offset) obj;
        boolean z = false;
        if (rect != null && rect.m2847containsk4lQ0M(offset.packedValue)) {
            z = true;
        }
        ref$BooleanRef.element = z;
        return Unit.INSTANCE;
    }
}
