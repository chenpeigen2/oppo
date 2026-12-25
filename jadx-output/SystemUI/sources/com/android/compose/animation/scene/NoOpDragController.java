package com.android.compose.animation.scene;

import com.android.compose.gesture.NestedDraggable;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NoOpDragController implements NestedDraggable.Controller {
    public static final NoOpDragController INSTANCE = new NoOpDragController();

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public /* bridge */ /* synthetic */ boolean getAutoStopNestedDrags() {
        return super.getAutoStopNestedDrags();
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        return 0.0f;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public Object onDragStopped(float f, Function1 function1, Continuation continuation) {
        return Boxing.boxFloat(0.0f);
    }
}
