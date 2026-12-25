package com.google.android.material.appbar;

import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.log.COUILog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class COUIViewOffsetHelper {
    private static final boolean DEBUG;
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.25f;
    private static final String TAG = "COUIViewOffsetHelper";
    private OnAnimateUpdateListener mAnimateUpdateListener;
    private List<OnOffsetChangedListener> mOffsetChangedListeners;
    private COUISpringAnimation mScrollSpringAnimation;
    private FloatValueHolder mScrollValueHolder;
    private final View view;
    private boolean verticalOffsetEnabled = true;
    private boolean horizontalOffsetEnabled = true;
    private int offsetTop = 0;
    private int offsetLeft = 0;
    private int layoutTop = 0;
    private int layoutLeft = 0;
    private int mAnimateOffsetTop = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnAnimateUpdateListener {
        void onAnimateUpdate(COUIViewOffsetHelper cOUIViewOffsetHelper, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnOffsetChangedListener {
        void onOffsetAnimating(COUIViewOffsetHelper cOUIViewOffsetHelper, int i, float f, float f2);

        void onOffsetChanged(COUIViewOffsetHelper cOUIViewOffsetHelper, int i, boolean z);
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUIViewOffsetHelper(View view) {
        this.view = view;
    }

    private void dispatchOffsetAnimating(int i, float f, float f2) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            OnOffsetChangedListener onOffsetChangedListener = this.mOffsetChangedListeners.get(i2);
            if (onOffsetChangedListener != null) {
                onOffsetChangedListener.onOffsetAnimating(this, i, f, f2);
            }
        }
    }

    private void dispatchOffsetChanged(int i, boolean z) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            OnOffsetChangedListener onOffsetChangedListener = this.mOffsetChangedListeners.get(i2);
            if (onOffsetChangedListener != null) {
                onOffsetChangedListener.onOffsetChanged(this, i, z);
            }
        }
    }

    private void ensureSpringAnimation() {
        if (this.mScrollSpringAnimation != null) {
            return;
        }
        if (this.mScrollValueHolder == null) {
            this.mScrollValueHolder = new FloatValueHolder();
        }
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.25f);
        cOUISpringForce.setBounce(0.0f);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mScrollValueHolder);
        this.mScrollSpringAnimation = cOUISpringAnimation;
        cOUISpringAnimation.setSpring(cOUISpringForce);
        COUISpringAnimation cOUISpringAnimation2 = this.mScrollSpringAnimation;
        COUIViewOffsetHelper$$ExternalSyntheticLambda0 cOUIViewOffsetHelper$$ExternalSyntheticLambda0 = new COUIViewOffsetHelper$$ExternalSyntheticLambda0();
        cOUIViewOffsetHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addEndListener(cOUIViewOffsetHelper$$ExternalSyntheticLambda0);
        COUISpringAnimation cOUISpringAnimation3 = this.mScrollSpringAnimation;
        COUIViewOffsetHelper$$ExternalSyntheticLambda1 cOUIViewOffsetHelper$$ExternalSyntheticLambda1 = new COUIViewOffsetHelper$$ExternalSyntheticLambda1();
        cOUIViewOffsetHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation3.addUpdateListener(cOUIViewOffsetHelper$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            return;
        }
        applyOffsets(this.offsetTop);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int iRound = Math.round(f);
        if (DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iRound, "spring frameOffset: ", ", SimpleName: ");
            sbM.append(this.view.getClass().getSimpleName());
            COUILog.d(TAG, sbM.toString());
        }
        applyOffsets(iRound);
        OnAnimateUpdateListener onAnimateUpdateListener = this.mAnimateUpdateListener;
        if (onAnimateUpdateListener != null) {
            onAnimateUpdateListener.onAnimateUpdate(this, iRound);
        }
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        if (this.mOffsetChangedListeners == null) {
            this.mOffsetChangedListeners = new ArrayList();
        }
        if (onOffsetChangedListener == null || this.mOffsetChangedListeners.contains(onOffsetChangedListener)) {
            return;
        }
        this.mOffsetChangedListeners.add(onOffsetChangedListener);
    }

    public boolean animateTopAndBottomOffset(int i, float f, float f2, boolean z) {
        if (DEBUG) {
            StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "animateTopAndBottomOffset: offset=", ", bounce=", ", response=");
            sbM.append(f2);
            sbM.append(", dispatchAnimating=");
            sbM.append(z);
            sbM.append(", verticalOffsetEnabled=");
            sbM.append(this.verticalOffsetEnabled);
            sbM.append(", offsetTop=");
            sbM.append(this.offsetTop);
            sbM.append(", animateOffsetTop=");
            sbM.append(this.mAnimateOffsetTop);
            sbM.append(", SimpleName: ");
            sbM.append(this.view.getClass().getSimpleName());
            COUILog.d(TAG, sbM.toString());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i) {
            return false;
        }
        ensureSpringAnimation();
        this.mScrollSpringAnimation.setStartValue(this.mAnimateOffsetTop);
        this.mScrollSpringAnimation.getSpring().setBounce(f).setResponse(f2);
        this.mScrollSpringAnimation.animateToFinalPosition(i);
        this.offsetTop = i;
        if (z) {
            dispatchOffsetAnimating(i, f, f2);
            return true;
        }
        dispatchOffsetChanged(i, false);
        return true;
    }

    public void applyOffsets(int i) {
        boolean z = DEBUG;
        if (z) {
            StringBuilder sb = new StringBuilder("before applyOffsets layoutTop: ");
            RectList$$ExternalSyntheticOutline0.m(this.layoutTop, i, " frameOffsetTop: ", " getBottom: ", sb);
            sb.append(this.view.getBottom());
            sb.append(" getTop: ");
            sb.append(this.view.getTop());
            sb.append(" SimpleName = ");
            sb.append(this.view.getClass().getSimpleName());
            COUILog.d(TAG, sb.toString());
        }
        View view = this.view;
        int top = i - (view.getTop() - this.layoutTop);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.offsetTopAndBottom(top);
        View view2 = this.view;
        view2.offsetLeftAndRight(this.offsetLeft - (view2.getLeft() - this.layoutLeft));
        this.mAnimateOffsetTop = i;
        if (z) {
            COUILog.d(TAG, "after applyOffsets getBottom: " + this.view.getBottom() + " getTop: " + this.view.getTop() + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }

    public void cancelAnimateOffset() {
        if (DEBUG) {
            COUILog.d(TAG, "cancelAnimateOffset");
        }
        COUISpringAnimation cOUISpringAnimation = this.mScrollSpringAnimation;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    public int getAnimateTopAndBottomOffset() {
        return this.mAnimateOffsetTop;
    }

    public int getLayoutLeft() {
        return this.layoutLeft;
    }

    public int getLayoutTop() {
        return this.layoutTop;
    }

    public int getLeftAndRightOffset() {
        return this.offsetLeft;
    }

    public int getTopAndBottomOffset() {
        return this.offsetTop;
    }

    public boolean isAnimatingOffset() {
        COUISpringAnimation cOUISpringAnimation = this.mScrollSpringAnimation;
        return cOUISpringAnimation != null && cOUISpringAnimation.mRunning;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.horizontalOffsetEnabled;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.verticalOffsetEnabled;
    }

    public boolean layoutRequestTopAndBottomOffset(int i) {
        if (DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "layoutRequestTopAndBottomOffset offset  : ", ", SimpleName: ");
            sbM.append(this.view.getClass().getSimpleName());
            COUILog.d(TAG, sbM.toString());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i) {
            dispatchOffsetChanged(i, true);
            return false;
        }
        this.offsetTop = i;
        applyOffsets();
        dispatchOffsetChanged(i, true);
        return true;
    }

    public final void onUpdateViewLayout(View view, int i) {
        int height = view.getHeight() + i;
        if (height != this.layoutTop) {
            this.layoutTop = height;
        }
        if (DEBUG) {
            COUILog.d(TAG, "onUpdateViewLayout dependencyHeader.getHeight(): " + view.getHeight() + " headerLayoutTop: " + i + " layoutTop: " + height + " layoutLeft: " + this.layoutLeft + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }

    public final void onViewLayout(COUIAppBarLayout cOUIAppBarLayout, int i) {
        this.layoutTop = cOUIAppBarLayout.getHeight() + i;
        if (DEBUG) {
            COUILog.d(TAG, "onViewLayout dependencyHeader.getHeight(): " + cOUIAppBarLayout.getHeight() + " headerLayoutTop: " + i + " getTop: " + this.view.getTop() + " SimpleName = " + this.view.getClass().getSimpleName());
        }
        this.layoutLeft = this.view.getLeft();
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null || onOffsetChangedListener == null) {
            return;
        }
        list.remove(onOffsetChangedListener);
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        this.horizontalOffsetEnabled = z;
    }

    public boolean setLeftAndRightOffset(int i) {
        if (!this.horizontalOffsetEnabled || this.offsetLeft == i) {
            return false;
        }
        this.offsetLeft = i;
        applyOffsets();
        return true;
    }

    public void setOffsetTopValue(int i) {
        if (DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setOffsetTopValue offsetTop : ", " animateOffsetTop : ");
            sbM.append(this.mAnimateOffsetTop);
            COUILog.d(TAG, sbM.toString());
        }
        this.offsetTop = i;
    }

    public void setOnAnimateUpdateListener(OnAnimateUpdateListener onAnimateUpdateListener) {
        this.mAnimateUpdateListener = onAnimateUpdateListener;
    }

    @Deprecated
    public void setOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        if (this.mOffsetChangedListeners == null) {
            this.mOffsetChangedListeners = new ArrayList();
        }
        if (onOffsetChangedListener == null || this.mOffsetChangedListeners.contains(onOffsetChangedListener)) {
            return;
        }
        this.mOffsetChangedListeners.add(onOffsetChangedListener);
    }

    public boolean setTopAndBottomOffset(int i) {
        if (DEBUG) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setTopAndBottomOffset offset  : ", ", SimpleName: ");
            sbM.append(this.view.getClass().getSimpleName());
            COUILog.d(TAG, sbM.toString());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i) {
            return false;
        }
        this.offsetTop = i;
        applyOffsets();
        dispatchOffsetChanged(i, false);
        return true;
    }

    public void setTopAndBottomOffsetDirectly() {
        if (DEBUG) {
            COUILog.d(TAG, "setTopAndBottomOffsetDirectly offsetTop : " + this.offsetTop + " animateOffsetTop : " + this.mAnimateOffsetTop);
        }
        applyOffsets();
        dispatchOffsetChanged(this.offsetTop, false);
    }

    public void setVerticalOffsetEnabled(boolean z) {
        this.verticalOffsetEnabled = z;
    }

    public void onViewLayout() {
        this.layoutTop = this.view.getTop();
        this.layoutLeft = this.view.getLeft();
        if (DEBUG) {
            COUILog.d(TAG, "onViewLayout layoutTop: " + this.layoutTop + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }

    public void applyOffsets() {
        applyOffsets(this.offsetTop);
    }
}
