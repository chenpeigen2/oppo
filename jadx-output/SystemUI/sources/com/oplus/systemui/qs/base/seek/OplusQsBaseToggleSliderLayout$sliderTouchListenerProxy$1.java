package com.oplus.systemui.qs.base.seek;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1 implements View.OnTouchListener {
    public /* synthetic */ OplusQsBaseToggleSliderLayout this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewParent parent;
        this.this$0.ensureTouchAnimation();
        OplusQsSliderTouchAnimationDelegate touchAnimationDelegate = this.this$0.getTouchAnimationDelegate();
        if (touchAnimationDelegate != null) {
            motionEvent.getClass();
            touchAnimationDelegate.handleTouchEvent(motionEvent);
        }
        OplusQsToggleSliderTouchExt oplusQsToggleSliderTouchExt = this.this$0.touchExt;
        motionEvent.getClass();
        oplusQsToggleSliderTouchExt.dispatchTouchEvent(motionEvent);
        if (this.this$0.disallowParentIntercept.get() && view != null && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(this.this$0.needDisallowInterceptTouchEvent());
        }
        View.OnTouchListener onTouchListener = this.this$0.sliderTouchListener;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }
}
