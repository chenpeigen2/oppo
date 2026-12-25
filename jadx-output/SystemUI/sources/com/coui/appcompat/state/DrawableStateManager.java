package com.coui.appcompat.state;

import android.R;
import android.util.SparseIntArray;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DrawableStateManager implements DrawableStateProxy {
    public final SparseIntArray STATE_MAP;
    public final String TAG;
    public final DrawableStateProxy mCallback;
    public boolean mDrawableEnabled;
    public int mNativeStateDisabledFlag;
    public int mStateFlag;
    public int mStateLockedFlag;
    public int mTouchType;

    public DrawableStateManager(String str, DrawableStateProxy drawableStateProxy) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.STATE_MAP = sparseIntArray;
        this.mTouchType = 0;
        this.mNativeStateDisabledFlag = 0;
        this.mDrawableEnabled = true;
        this.mStateFlag = 0;
        this.mStateLockedFlag = 0;
        this.TAG = str;
        this.mCallback = drawableStateProxy;
        sparseIntArray.put(R.attr.state_focused, 2);
        sparseIntArray.put(R.attr.state_hovered, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(R.attr.state_selected, 8);
        sparseIntArray.put(R.attr.state_pressed, 16);
        sparseIntArray.put(R.attr.state_enabled, 32);
    }

    private String getTouchTypeName() {
        int i = this.mTouchType;
        return i != 0 ? i != 1 ? "Unknown" : "selected" : "pressed";
    }

    public final void checkOnViewStateChanged(int i, int[] iArr) {
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (iArr[i2] == i) {
                z = true;
                break;
            }
            i2++;
        }
        if (!(z && (this.mStateFlag & this.STATE_MAP.get(i)) == 0) && (z || (this.mStateFlag & this.STATE_MAP.get(i)) == 0)) {
            return;
        }
        notifyStateChanged(i, z);
    }

    public final String getStateName(int i) {
        switch (i) {
            case 1:
                return "touch entered #" + getTouchTypeName();
            case R.attr.state_focused:
                return "focused";
            case R.attr.state_enabled:
                return FrameLayoutTouchPassthrough.COL_CLIP_ENABLED;
            case R.attr.state_selected:
                return "selected";
            case R.attr.state_pressed:
                return "pressed";
            case R.attr.state_hovered:
                return "hovered";
            default:
                return "Unknown";
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public int getTouchType() {
        return this.mTouchType;
    }

    public final boolean isEnabled() {
        return (this.STATE_MAP.get(R.attr.state_enabled) & this.mStateFlag) != 0;
    }

    public final boolean isFocused() {
        return (this.STATE_MAP.get(R.attr.state_focused) & this.mStateFlag) != 0;
    }

    public final boolean isStateLocked(int i) {
        return (this.STATE_MAP.get(i) & this.mStateLockedFlag) != 0;
    }

    public final void notifyStateChanged(int i, boolean z) {
        int i2 = this.mStateFlag & this.STATE_MAP.get(i);
        String str = this.TAG;
        if ((i2 != 0 && z) || ((this.mStateFlag & this.STATE_MAP.get(i)) == 0 && !z)) {
            COUILog.i(str, "state " + getStateName(i) + " not changed: " + z);
            if (i != 1) {
                return;
            }
        }
        boolean z2 = (this.mStateFlag & this.STATE_MAP.get(i)) != 0;
        int i3 = this.mStateFlag;
        int i4 = this.STATE_MAP.get(i);
        this.mStateFlag = z ? i3 | i4 : i3 & (~i4);
        onViewStateChanged(i);
        COUILog.d(str, "state " + getStateName(i) + " changed from " + z2 + " to " + z);
    }

    public final void onStateChange(int[] iArr) {
        if ((this.mNativeStateDisabledFlag & 32) == 0) {
            checkOnViewStateChanged(R.attr.state_enabled, iArr);
        }
        if ((this.mNativeStateDisabledFlag & 2) == 0) {
            checkOnViewStateChanged(R.attr.state_focused, iArr);
        }
        if ((this.mNativeStateDisabledFlag & 4) == 0) {
            checkOnViewStateChanged(R.attr.state_hovered, iArr);
        }
        if ((this.mNativeStateDisabledFlag & 8) == 0) {
            checkOnViewStateChanged(R.attr.state_selected, iArr);
        }
        if ((this.mNativeStateDisabledFlag & 16) == 0) {
            checkOnViewStateChanged(R.attr.state_pressed, iArr);
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void onViewStateChanged(int i) {
        this.mCallback.onViewStateChanged(i);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void setDrawableEnabled(boolean z) {
        this.mDrawableEnabled = z;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setFocusEntered() {
        notifyStateChanged(R.attr.state_focused, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setFocusExited() {
        notifyStateChanged(R.attr.state_focused, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setHoverEntered() {
        notifyStateChanged(R.attr.state_hovered, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setHoverExited() {
        notifyStateChanged(R.attr.state_hovered, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        int i2 = this.mStateLockedFlag;
        SparseIntArray sparseIntArray = this.STATE_MAP;
        if (z) {
            this.mStateLockedFlag = sparseIntArray.get(i) | i2;
        } else {
            this.mStateLockedFlag = (~sparseIntArray.get(i)) & i2;
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchEntered() {
        this.mTouchType = 0;
        notifyStateChanged(1, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchExited() {
        this.mTouchType = 0;
        notifyStateChanged(1, false);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchSelectEntered() {
        this.mTouchType = 1;
        notifyStateChanged(1, true);
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public final void setTouchSelectExited() {
        this.mTouchType = 1;
        notifyStateChanged(1, false);
    }
}
