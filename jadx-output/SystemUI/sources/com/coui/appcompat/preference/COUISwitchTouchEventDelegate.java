package com.coui.appcompat.preference;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.couiswitch.COUISwitch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISwitchTouchEventDelegate implements View.OnTouchListener {
    public boolean mIsTouchInSwitchView;
    public final View mItemView;
    public final OnItemViewShareEventListener mShareEventListener;
    public final COUISwitch mSwitchView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemViewShareEventListener {
    }

    public COUISwitchTouchEventDelegate(COUISwitch cOUISwitch, View view, OnItemViewShareEventListener onItemViewShareEventListener) {
        this.mIsTouchInSwitchView = false;
        this.mSwitchView = cOUISwitch;
        this.mItemView = view;
        this.mShareEventListener = onItemViewShareEventListener;
    }

    public final boolean delegateTouchEventToSwitch(MotionEvent motionEvent) {
        OnItemViewShareEventListener onItemViewShareEventListener = this.mShareEventListener;
        if (onItemViewShareEventListener != null) {
            View view = ((COUISwitchPreference$$ExternalSyntheticLambda0) onItemViewShareEventListener).f$0.mItemView;
            if (view instanceof ListSelectedItemLayout) {
                ((ListSelectedItemLayout) view).handlePressAnimationInternal(motionEvent);
            }
        }
        this.mSwitchView.getLocationInWindow(new int[2]);
        this.mItemView.getLocationInWindow(new int[2]);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(r0[0] - r1[0], r0[1] - r1[1]);
        try {
            this.mSwitchView.setDelegateCall(true);
            return this.mSwitchView.onTouchEvent(motionEventObtain);
        } finally {
            this.mSwitchView.setDelegateCall(false);
            motionEventObtain.recycle();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mSwitchView.getVisibility() != 0 || !this.mSwitchView.isEnabled()) {
            this.mIsTouchInSwitchView = false;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.mIsTouchInSwitchView && delegateTouchEventToSwitch(motionEvent);
            }
            if (!this.mIsTouchInSwitchView) {
                this.mIsTouchInSwitchView = false;
                return false;
            }
            boolean zDelegateTouchEventToSwitch = delegateTouchEventToSwitch(motionEvent);
            this.mIsTouchInSwitchView = false;
            return zDelegateTouchEventToSwitch;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.mSwitchView.getLocationInWindow(new int[2]);
        this.mItemView.getLocationInWindow(new int[2]);
        float f = x + (r3[0] - r4[0]);
        float f2 = y + (r3[1] - r4[1]);
        boolean z = f >= 0.0f && f <= ((float) this.mSwitchView.getWidth()) && f2 >= 0.0f && f2 <= ((float) this.mSwitchView.getHeight());
        this.mIsTouchInSwitchView = z;
        if (z) {
            return delegateTouchEventToSwitch(motionEvent);
        }
        return false;
    }

    public COUISwitchTouchEventDelegate(COUISwitch cOUISwitch, View view) {
        this(cOUISwitch, view, null);
    }
}
