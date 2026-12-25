package androidx.compose.ui.platform;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent_androidKt;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IndirectPointerNavigationGestureDetector {
    private final GestureDetector gestureDetector;
    public boolean ignoreCurrentGestureStream;
    private final Function1 onMoveFocus;
    public int primaryDirectionalMotionAxis = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3388getNonenZO2Niw();

    public IndirectPointerNavigationGestureDetector(Context context, Function1 function1) {
        this.onMoveFocus = function1;
        IndirectPointerNavigationGestureDetector$gestureDetector$1 indirectPointerNavigationGestureDetector$gestureDetector$1 = new IndirectPointerNavigationGestureDetector$gestureDetector$1();
        indirectPointerNavigationGestureDetector$gestureDetector$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.gestureDetector = new GestureDetector(context, indirectPointerNavigationGestureDetector$gestureDetector$1);
    }

    /* renamed from: getPrimaryDirectionalMotionAxis-nZO2Niw, reason: not valid java name */
    public final int m4039getPrimaryDirectionalMotionAxisnZO2Niw() {
        return this.primaryDirectionalMotionAxis;
    }

    public final boolean onIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent, boolean z) {
        MotionEvent nativeEvent = AndroidIndirectPointerEvent_androidKt.getNativeEvent(indirectPointerEvent);
        int action = nativeEvent.getAction();
        if (action == 0) {
            this.primaryDirectionalMotionAxis = ((AndroidIndirectPointerEvent) indirectPointerEvent).mo3384getPrimaryDirectionalMotionAxisnZO2Niw();
            this.ignoreCurrentGestureStream = false;
        } else if ((action == 1 || action == 2) && z) {
            this.primaryDirectionalMotionAxis = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3388getNonenZO2Niw();
            this.ignoreCurrentGestureStream = true;
        }
        return this.gestureDetector.onTouchEvent(nativeEvent);
    }

    /* renamed from: setPrimaryDirectionalMotionAxis-WQKaTuc, reason: not valid java name */
    public final void m4040setPrimaryDirectionalMotionAxisWQKaTuc(int i) {
        this.primaryDirectionalMotionAxis = i;
    }
}
