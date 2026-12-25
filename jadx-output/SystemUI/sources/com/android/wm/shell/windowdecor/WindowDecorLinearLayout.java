package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class WindowDecorLinearLayout extends LinearLayout implements TaskFocusStateConsumer {
    private static final int[] TASK_FOCUSED_STATE = {R.attr.state_task_focused};
    private GestureInterceptor mGestureInterceptor;
    private boolean mIsTaskFocused;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface GestureInterceptor extends View.OnTouchListener {
        boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent);
    }

    public WindowDecorLinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.mIsTaskFocused) {
            return super.onCreateDrawableState(i);
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TASK_FOCUSED_STATE);
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        GestureInterceptor gestureInterceptor = this.mGestureInterceptor;
        if (gestureInterceptor == null) {
            return false;
        }
        return gestureInterceptor.onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureInterceptor gestureInterceptor = this.mGestureInterceptor;
        if (gestureInterceptor == null) {
            return false;
        }
        return gestureInterceptor.onTouch(this, motionEvent);
    }

    public void setGestureInterceptor(GestureInterceptor gestureInterceptor) {
        this.mGestureInterceptor = gestureInterceptor;
    }

    @Override // com.android.wm.shell.windowdecor.TaskFocusStateConsumer
    public void setTaskFocusState(boolean z) {
        this.mIsTaskFocused = z;
        refreshDrawableState();
    }

    public WindowDecorLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WindowDecorLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public WindowDecorLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
