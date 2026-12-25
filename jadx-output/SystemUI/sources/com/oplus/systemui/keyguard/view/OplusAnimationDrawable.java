package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusAnimationDrawable extends AnimationDrawable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public BlendModeColorFilter mBlendModeColorFilter;
    public ColorFilter mColorFilter;
    public ColorAnimationDrawableDecorator mDecorator;
    public InnerGlobalLayoutListener mGlobalLayoutListener = new InnerGlobalLayoutListener();
    public OnAnimationDrawableListener mOnAnimationDrawableListener;
    public ColorStateList mTint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ColorAnimationDrawableDecorator {
        void onStart();

        void onStop();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InnerGlobalLayoutListener {
        public OplusAnimationDrawable mAD;
        public final AnonymousClass2 mGlobalLayoutListener;
        public final AnonymousClass1 mStopTask;
        public View mViewRoot;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.view.OplusAnimationDrawable$InnerGlobalLayoutListener$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ InnerGlobalLayoutListener this$0;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.this$0) {
                    try {
                        OplusAnimationDrawable oplusAnimationDrawable = this.this$0.mAD;
                        if (oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning()) {
                            Log.e("OplusAnimationDrawable", "Force stop OplusAnimationDrawable as callback is not shown");
                            this.this$0.mAD.unscheduleSelf(null);
                            OplusAnimationDrawable oplusAnimationDrawable2 = this.this$0.mAD;
                            int i = OplusAnimationDrawable.$r8$clinit;
                            oplusAnimationDrawable2.mGlobalLayoutListener.unregister();
                            ColorAnimationDrawableDecorator colorAnimationDrawableDecorator = oplusAnimationDrawable2.mDecorator;
                            if (colorAnimationDrawableDecorator != null) {
                                colorAnimationDrawableDecorator.onStop();
                            }
                            OnAnimationDrawableListener onAnimationDrawableListener = oplusAnimationDrawable2.mOnAnimationDrawableListener;
                            if (onAnimationDrawableListener != null) {
                                onAnimationDrawableListener.onAnimationDrawableStop();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.view.OplusAnimationDrawable$InnerGlobalLayoutListener$2, reason: invalid class name */
        public final class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
            public /* synthetic */ InnerGlobalLayoutListener this$0;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                synchronized (this.this$0) {
                    try {
                        View view = this.this$0.mViewRoot;
                        if (view == null) {
                            return;
                        }
                        boolean zIsShown = view.isShown();
                        InnerGlobalLayoutListener innerGlobalLayoutListener = this.this$0;
                        if (zIsShown) {
                            innerGlobalLayoutListener.mViewRoot.removeCallbacks(innerGlobalLayoutListener.mStopTask);
                        } else {
                            long numberOfFrames = (innerGlobalLayoutListener.mAD.getNumberOfFrames() * this.this$0.mAD.getDuration(0)) + 200;
                            InnerGlobalLayoutListener innerGlobalLayoutListener2 = this.this$0;
                            innerGlobalLayoutListener2.mViewRoot.postDelayed(innerGlobalLayoutListener2.mStopTask, numberOfFrames);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public InnerGlobalLayoutListener() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStopTask = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            this.mGlobalLayoutListener = anonymousClass2;
        }

        public final synchronized void unregister() {
            try {
                View view = this.mViewRoot;
                if (view != null) {
                    view.removeCallbacks(this.mStopTask);
                    this.mViewRoot.getViewTreeObserver().removeOnGlobalLayoutListener(this.mGlobalLayoutListener);
                    this.mViewRoot = null;
                }
                this.mAD = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnAnimationDrawableListener {
        void onAnimationDrawableEnd();

        void onAnimationDrawableStart();

        void onAnimationDrawableStop();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Options {
        public final int mDuration;
        public final int mFrames;
        public final boolean mIsReverse;
        public final String mName;
        public boolean mOnlyOneFrame;
        public float mScaleRate = 1.0f;
        public boolean mNecessaryScale = true;

        public Options(int i, int i2, String str, boolean z) {
            int i3;
            this.mName = str;
            this.mFrames = i;
            if (i2 == 0) {
                i3 = 64;
            } else if (i2 != 1) {
                i3 = 33;
                if (i2 != 2) {
                    if (i2 == 3) {
                        i3 = 20;
                    } else if (i2 == 4) {
                        i3 = 42;
                    }
                }
            } else {
                i3 = 48;
            }
            this.mDuration = i3;
            this.mIsReverse = z;
        }

        public int getDuration() {
            return this.mDuration;
        }

        public int getFrames() {
            return this.mFrames;
        }

        public String getName() {
            return this.mName;
        }

        public float getScaleRate() {
            return this.mScaleRate;
        }

        public void setNecessaryScale(boolean z) {
            this.mNecessaryScale = z;
        }

        public void setOnlyOneFrame(boolean z) {
            this.mOnlyOneFrame = z;
        }

        public void setScaleRate(float f) {
            this.mScaleRate = f;
        }
    }

    public OplusAnimationDrawable(Context context, Options options) {
        this.mDecorator = new OneshotDrawableDecorator(context, options, this);
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        ColorFilter colorFilter = this.mColorFilter;
        return colorFilter == null ? this.mBlendModeColorFilter : colorFilter;
    }

    public int[] getDrawableWH() {
        ColorAnimationDrawableDecorator colorAnimationDrawableDecorator = this.mDecorator;
        if (!(colorAnimationDrawableDecorator instanceof SyncLoadingDrawableDecorator)) {
            return null;
        }
        SyncLoadingDrawableDecorator syncLoadingDrawableDecorator = (SyncLoadingDrawableDecorator) colorAnimationDrawableDecorator;
        return new int[]{syncLoadingDrawableDecorator.mWidth, syncLoadingDrawableDecorator.mHeight};
    }

    public Options getOptions() {
        ColorAnimationDrawableDecorator colorAnimationDrawableDecorator = this.mDecorator;
        if (colorAnimationDrawableDecorator instanceof SyncLoadingDrawableDecorator) {
            return ((SyncLoadingDrawableDecorator) colorAnimationDrawableDecorator).mOptions;
        }
        return null;
    }

    @Override // android.graphics.drawable.AnimationDrawable, java.lang.Runnable
    public final void run() {
        super.run();
        if (!(this.mDecorator instanceof OneshotDrawableDecorator) || getCurrentIndex() < getNumberOfFrames() - 1) {
            return;
        }
        KgdLogUtil.w("OplusAnimationDrawable", "force stop");
        OnAnimationDrawableListener onAnimationDrawableListener = this.mOnAnimationDrawableListener;
        if (onAnimationDrawableListener != null) {
            onAnimationDrawableListener.onAnimationDrawableEnd();
        }
        stop();
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.mColorFilter = colorFilter;
    }

    public void setOnAnimationDrawableListener(OnAnimationDrawableListener onAnimationDrawableListener) {
        this.mOnAnimationDrawableListener = onAnimationDrawableListener;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        if (this.mTint != colorStateList) {
            this.mTint = colorStateList;
            BlendModeColorFilter blendModeColorFilter = this.mBlendModeColorFilter;
            BlendMode blendMode = BlendMode.SRC_IN;
            if (colorStateList == null || blendMode == null) {
                blendModeColorFilter = null;
            } else {
                int colorForState = colorStateList.getColorForState(getState(), 0);
                if (blendModeColorFilter == null || blendModeColorFilter.getColor() != colorForState || blendModeColorFilter.getMode() != blendMode) {
                    blendModeColorFilter = new BlendModeColorFilter(colorForState, blendMode);
                }
            }
            this.mBlendModeColorFilter = blendModeColorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (!z) {
            this.mGlobalLayoutListener.unregister();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public void start() {
        ColorAnimationDrawableDecorator colorAnimationDrawableDecorator = this.mDecorator;
        if (colorAnimationDrawableDecorator != null) {
            colorAnimationDrawableDecorator.onStart();
        }
        OnAnimationDrawableListener onAnimationDrawableListener = this.mOnAnimationDrawableListener;
        if (onAnimationDrawableListener != null) {
            onAnimationDrawableListener.onAnimationDrawableStart();
        }
        InnerGlobalLayoutListener innerGlobalLayoutListener = this.mGlobalLayoutListener;
        synchronized (innerGlobalLayoutListener) {
            innerGlobalLayoutListener.mAD = this;
            Drawable.Callback callback = getCallback();
            if (callback != null && (callback instanceof View)) {
                View rootView = ((View) callback).getRootView();
                innerGlobalLayoutListener.mViewRoot = rootView;
                rootView.getViewTreeObserver().addOnGlobalLayoutListener(innerGlobalLayoutListener.mGlobalLayoutListener);
            }
        }
        super.start();
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void stop() {
        super.stop();
        this.mGlobalLayoutListener.unregister();
        ColorAnimationDrawableDecorator colorAnimationDrawableDecorator = this.mDecorator;
        if (colorAnimationDrawableDecorator != null) {
            colorAnimationDrawableDecorator.onStop();
        }
        OnAnimationDrawableListener onAnimationDrawableListener = this.mOnAnimationDrawableListener;
        if (onAnimationDrawableListener != null) {
            onAnimationDrawableListener.onAnimationDrawableStop();
        }
    }
}
