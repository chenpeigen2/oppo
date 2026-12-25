package androidx.compose.ui.platform;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IndirectPointerNavigationGestureDetector$gestureDetector$1 implements GestureDetector.OnGestureListener {
    public /* synthetic */ IndirectPointerNavigationGestureDetector this$0;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        IndirectPointerNavigationGestureDetector indirectPointerNavigationGestureDetector = this.this$0;
        if (!indirectPointerNavigationGestureDetector.ignoreCurrentGestureStream) {
            int iM4039getPrimaryDirectionalMotionAxisnZO2Niw = indirectPointerNavigationGestureDetector.m4039getPrimaryDirectionalMotionAxisnZO2Niw();
            IndirectPointerEventPrimaryDirectionalMotionAxis.Companion companion = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion;
            if (iM4039getPrimaryDirectionalMotionAxisnZO2Niw == companion.m3389getXnZO2Niw()) {
                if (Math.abs(f) > Math.abs(f2)) {
                    this.this$0.onMoveFocus.invoke(FocusDirection.m2757boximpl(f > 0.0f ? FocusDirection.Companion.m2763getNextdhqQ8s() : FocusDirection.Companion.m2764getPreviousdhqQ8s()));
                    return true;
                }
            } else if (this.this$0.m4039getPrimaryDirectionalMotionAxisnZO2Niw() == companion.m3390getYnZO2Niw() && Math.abs(f2) > Math.abs(f)) {
                this.this$0.onMoveFocus.invoke(FocusDirection.m2757boximpl(f2 > 0.0f ? FocusDirection.Companion.m2763getNextdhqQ8s() : FocusDirection.Companion.m2764getPreviousdhqQ8s()));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }
}
