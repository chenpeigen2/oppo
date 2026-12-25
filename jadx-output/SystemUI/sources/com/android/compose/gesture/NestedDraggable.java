package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface NestedDraggable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Controller {
        default boolean getAutoStopNestedDrags() {
            return false;
        }

        default boolean isReadyToDrag() {
            return true;
        }

        float onDrag(float f);

        Object onDragStopped(float f, Function1 function1, Continuation continuation);
    }

    /* renamed from: onDragStarted-w4f02Oo */
    Controller mo4871onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType);

    default boolean shouldConsumeNestedPostScroll(float f) {
        return true;
    }

    default boolean shouldConsumeNestedPreScroll(float f) {
        return false;
    }

    default boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return true;
    }
}
