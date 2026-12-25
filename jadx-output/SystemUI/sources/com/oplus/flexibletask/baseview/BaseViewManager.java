package com.oplus.flexibletask.baseview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.baseview.IView;
import com.oplus.flexibletask.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseViewManager<T extends IView> implements ViewHook {
    public final String TAG = getClass().getSimpleName();
    public final Context mContext;
    public final LayoutInflater mInflater;
    private boolean mPendingRemoved;
    public int mState;
    public T mTarget;
    private final Supplier<T> mViewSupplier;
    public final WindowManager mWM;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface State {
        public static final int ADDED = 2;
        public static final int ADDING = 1;
        public static final int REMOVED = 0;
        public static final int REMOVING = 3;
    }

    public BaseViewManager(Context context) {
        BaseViewManager$$ExternalSyntheticLambda1 baseViewManager$$ExternalSyntheticLambda1 = new BaseViewManager$$ExternalSyntheticLambda1();
        baseViewManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mViewSupplier = baseViewManager$$ExternalSyntheticLambda1;
        this.mState = 0;
        this.mContext = context;
        this.mWM = (WindowManager) context.getSystemService("window");
        this.mInflater = LayoutInflater.from(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeView$0() {
        LogUtils.d(this.TAG, "removeView() WM removes view : " + this.mTarget.getView());
        this.mWM.removeView(this.mTarget.getView());
    }

    public void addView() {
        T t = this.mTarget;
        if (t == null) {
            LogUtils.w(this.TAG, "Failed to addView() : mTarget is null !");
            return;
        }
        if (t.getView().isAttachedToWindow()) {
            LogUtils.w(this.TAG, "mTarget already AttachedToWindow : " + this.mTarget);
            return;
        }
        int i = this.mState;
        String str = this.TAG;
        if (i != 0) {
            LogUtils.w(str, "Invalid state: " + this.mState);
            return;
        }
        LogUtils.i(str, "addView() for : " + this.mTarget + ", state = " + this.mState);
        this.mWM.addView(this.mTarget.getView(), this.mTarget.getWindowParams());
        this.mState = 1;
    }

    public abstract T createView();

    public int getState() {
        return this.mState;
    }

    public View getView() {
        return this.mTarget.getView();
    }

    public boolean initTargetView() {
        if (this.mTarget != null || this.mState != 0) {
            LogUtils.w(this.TAG, "Failed to initTargetView() - Invalid operation : mTarget = " + this.mTarget + ", mState = " + this.mState);
            return false;
        }
        this.mTarget = this.mViewSupplier.get();
        LogUtils.i(this.TAG, "Init view for " + this.TAG + ", mTarget = " + this.mTarget);
        return true;
    }

    @Override // com.oplus.flexibletask.baseview.ViewHook
    public void onAttachedToWindow() {
        LogUtils.d(this.TAG, this.mTarget + " onAttachedToWindow()");
        this.mState = 2;
        if (this.mPendingRemoved) {
            if (this.mTarget != null) {
                LogUtils.w(this.TAG, "pendingRemoved onAttachedToWindow() - need removeView");
                this.mWM.removeView(this.mTarget.getView());
            }
            this.mPendingRemoved = false;
        }
    }

    @Override // com.oplus.flexibletask.baseview.ViewHook
    public void onDetachedFromWindow() {
        LogUtils.d(this.TAG, this.mTarget + " onDetachedFromWindow()");
        this.mState = 0;
        this.mTarget = null;
        this.mPendingRemoved = false;
    }

    @Override // com.oplus.flexibletask.baseview.ViewHook
    public void relayout() {
        updateView();
    }

    public void removeView(boolean z) {
        String str = this.TAG;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("removeView() anim = ", ", state = ", z);
        sbM.append(this.mState);
        LogUtils.d(str, sbM.toString());
        T t = this.mTarget;
        if (t == null) {
            LogUtils.d(this.TAG, "removeView() : mTarget is null!");
            return;
        }
        if (!t.getView().isAttachedToWindow()) {
            LogUtils.w(this.TAG, "mTarget may not AttachedToWindow : " + this.mTarget);
            this.mPendingRemoved = true;
            return;
        }
        if (this.mState != 2) {
            LogUtils.w(this.TAG, "Invalid state: " + this.mState);
            return;
        }
        this.mState = 3;
        final BaseViewManager$$ExternalSyntheticLambda0 baseViewManager$$ExternalSyntheticLambda0 = new BaseViewManager$$ExternalSyntheticLambda0();
        baseViewManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (z) {
            this.mTarget.animRemove(new AnimatorListenerAdapter() { // from class: com.oplus.flexibletask.baseview.BaseViewManager.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    T t2 = BaseViewManager.this.mTarget;
                    if (t2 != null && t2.getView().isAttachedToWindow()) {
                        baseViewManager$$ExternalSyntheticLambda0.run();
                        return;
                    }
                    LogUtils.w(BaseViewManager.this.TAG, "mTarget may not AttachedToWindow : " + BaseViewManager.this.mTarget);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    T t2 = BaseViewManager.this.mTarget;
                    if (t2 != null && t2.getView().isAttachedToWindow()) {
                        baseViewManager$$ExternalSyntheticLambda0.run();
                        return;
                    }
                    LogUtils.w(BaseViewManager.this.TAG, "mTarget may not AttachedToWindow : " + BaseViewManager.this.mTarget);
                }
            });
        } else {
            baseViewManager$$ExternalSyntheticLambda0.run();
        }
    }

    @Override // com.oplus.flexibletask.baseview.ViewHook
    public void removeViewOnCallBack() {
        removeView(false);
    }

    public void updateView() {
        T t = this.mTarget;
        if (t == null || !t.getView().isAttachedToWindow()) {
            LogUtils.w(this.TAG, "mTarget may not AttachedToWindow : " + this.mTarget);
            return;
        }
        if (this.mState == 2) {
            this.mWM.updateViewLayout(this.mTarget.getView(), this.mTarget.getWindowParams());
            return;
        }
        LogUtils.w(this.TAG, "Invalid state: " + this.mState);
    }
}
