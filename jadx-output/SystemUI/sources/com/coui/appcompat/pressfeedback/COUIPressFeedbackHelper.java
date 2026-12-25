package com.coui.appcompat.pressfeedback;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.log.COUILog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIPressFeedbackHelper {
    public COUIPressFeedbackHelperCallback mCallback;
    public Context mCtx;
    public COUIPressFeedbackAnimator mPressFeedbackAnimator;
    public View mTarget;
    public final MotionEvent mMotionEventDown = MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0);
    public final MotionEvent mMotionEventUp = MotionEvent.obtain(0, 0, 1, 0.0f, 0.0f, 0);
    public boolean mScaleEnable = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface COUIPressFeedbackHelperCallback {
        default int getTargetHeight() {
            return 0;
        }

        default int getTargetWidth() {
            return 0;
        }

        void onScaleUpdate(float f);
    }

    public COUIPressFeedbackHelper(View view, int i) throws Resources.NotFoundException {
        setTargetView(view);
        if (view != null) {
            Context context = view.getContext();
            this.mCtx = context;
            context.getResources().getDimensionPixelOffset(R.dimen.coui_min_end_value_size);
            context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_width);
            context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_height);
        }
    }

    public final void executeFeedbackAnimator(boolean z) {
        if (this.mScaleEnable) {
            if (this.mPressFeedbackAnimator == null) {
                if (this.mCtx == null) {
                    COUILog.w("COUIPressFeedbackHelper", "ensureSpringAnimation: Context is null, skip press feedback animator");
                } else {
                    COUIPressFeedbackAnimator cOUIPressFeedbackAnimator = new COUIPressFeedbackAnimator(this.mCtx);
                    this.mPressFeedbackAnimator = cOUIPressFeedbackAnimator;
                    COUITouchMotionAnimator rubberEnable = cOUIPressFeedbackAnimator.setPressFeedbackEnable(true).setDeformationEnable(false).setRubberEnable(false);
                    COUIPressFeedbackHelper$$ExternalSyntheticLambda0 cOUIPressFeedbackHelper$$ExternalSyntheticLambda0 = new COUIPressFeedbackHelper$$ExternalSyntheticLambda0();
                    cOUIPressFeedbackHelper$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    rubberEnable.addOnAnimationUpdateCallback(cOUIPressFeedbackHelper$$ExternalSyntheticLambda0);
                    COUIPressFeedbackAnimator cOUIPressFeedbackAnimator2 = this.mPressFeedbackAnimator;
                    if (cOUIPressFeedbackAnimator2 != null) {
                        View view = this.mTarget;
                        if (view != null) {
                            cOUIPressFeedbackAnimator2.onSizeChange(view.getWidth(), this.mTarget.getHeight());
                        } else {
                            COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback = this.mCallback;
                            if (cOUIPressFeedbackHelperCallback != null) {
                                cOUIPressFeedbackAnimator2.onSizeChange(cOUIPressFeedbackHelperCallback.getTargetWidth(), this.mCallback.getTargetHeight());
                            }
                        }
                    }
                }
            }
            COUIPressFeedbackAnimator cOUIPressFeedbackAnimator3 = this.mPressFeedbackAnimator;
            if (cOUIPressFeedbackAnimator3 == null) {
                return;
            }
            if (z) {
                cOUIPressFeedbackAnimator3.handleTouchEvent(this.mMotionEventDown);
            } else {
                cOUIPressFeedbackAnimator3.handleTouchEvent(this.mMotionEventUp);
            }
        }
    }

    public COUISpringAnimation getSpringAnimation() {
        COUIPressFeedbackUnit pressFeedbackUnit;
        COUIPressFeedbackAnimator cOUIPressFeedbackAnimator = this.mPressFeedbackAnimator;
        if (cOUIPressFeedbackAnimator == null || (pressFeedbackUnit = cOUIPressFeedbackAnimator.getPressFeedbackUnit()) == null) {
            return null;
        }
        return pressFeedbackUnit.getSpringAnimation();
    }

    public void setCallback(COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback) {
        this.mCallback = cOUIPressFeedbackHelperCallback;
    }

    public void setScaleEnable(boolean z) {
        this.mScaleEnable = z;
    }

    public void setTargetView(View view) {
        this.mTarget = view;
        if (view != null) {
            this.mCtx = view.getContext();
        }
    }

    public void setUserViewHeight(int i) {
    }

    public void setUserViewWidth(int i) {
    }

    public void setViewType(int i) {
    }

    public COUIPressFeedbackHelper(Context context) throws Resources.NotFoundException {
        this.mCtx = context;
        context.getResources().getDimensionPixelOffset(R.dimen.coui_min_end_value_size);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_width);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_height);
    }
}
