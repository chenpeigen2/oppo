package com.android.wm.shell.startingsurface;

import android.R;
import android.animation.AnimatorListenerAdapter;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import android.util.PathParser;
import android.window.SplashScreenView;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.function.LongConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SplashscreenIconDrawableFactory {
    private static final String TAG = "ShellStartingWindow";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AdaptiveForegroundDrawable extends MaskBackgroundDrawable {

        @NonNull
        protected final Drawable mForegroundDrawable;
        private final Rect mTmpOutRect;

        public AdaptiveForegroundDrawable(@NonNull Drawable drawable) {
            super(0);
            this.mTmpOutRect = new Rect();
            this.mForegroundDrawable = drawable;
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.MaskBackgroundDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            super.draw(canvas);
            Drawable drawable = this.mForegroundDrawable;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.MaskBackgroundDrawable, android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            Drawable drawable = this.mForegroundDrawable;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.MaskBackgroundDrawable
        public void updateLayerBounds(Rect rect) {
            super.updateLayerBounds(rect);
            int iWidth = rect.width() / 2;
            int iHeight = rect.height() / 2;
            int iWidth2 = (int) (rect.width() / 1.3333334f);
            int iHeight2 = (int) (rect.height() / 1.3333334f);
            Rect rect2 = this.mTmpOutRect;
            rect2.set(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
            Drawable drawable = this.mForegroundDrawable;
            if (drawable != null) {
                drawable.setBounds(rect2);
            }
            invalidateSelf();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class AnimatableIconAnimateListener extends AdaptiveForegroundDrawable implements SplashScreenView.IconAnimateListener {
        private final Animatable mAnimatableIcon;
        private boolean mAnimationTriggered;
        private AnimatorListenerAdapter mJankMonitoringListener;
        private boolean mRunning;
        private LongConsumer mStartListener;

        public AnimatableIconAnimateListener(@NonNull Drawable drawable) {
            super(drawable);
            this.mForegroundDrawable.setCallback(new Drawable.Callback() { // from class: com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.AnimatableIconAnimateListener.1
                @Override // android.graphics.drawable.Drawable.Callback
                public void invalidateDrawable(@NonNull Drawable drawable2) {
                    AnimatableIconAnimateListener.this.invalidateSelf();
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void scheduleDrawable(@NonNull Drawable drawable2, @NonNull Runnable runnable, long j) {
                    AnimatableIconAnimateListener.this.scheduleSelf(runnable, j);
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void unscheduleDrawable(@NonNull Drawable drawable2, @NonNull Runnable runnable) {
                    AnimatableIconAnimateListener.this.unscheduleSelf(runnable);
                }
            });
            this.mAnimatableIcon = (Animatable) this.mForegroundDrawable;
        }

        private void ensureAnimationStarted() {
            if (this.mAnimationTriggered) {
                return;
            }
            if (!this.mRunning) {
                startAnimation();
            }
            this.mAnimationTriggered = true;
        }

        private void onAnimationEnd() {
            this.mAnimatableIcon.stop();
            AnimatorListenerAdapter animatorListenerAdapter = this.mJankMonitoringListener;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationEnd(null);
            }
            this.mStartListener = null;
            this.mRunning = false;
        }

        private void startAnimation() {
            long totalDuration = 0;
            try {
                AnimatorListenerAdapter animatorListenerAdapter = this.mJankMonitoringListener;
                if (animatorListenerAdapter != null) {
                    animatorListenerAdapter.onAnimationStart(null);
                }
                try {
                    this.mAnimatableIcon.start();
                    Animatable animatable = this.mAnimatableIcon;
                    if (!(animatable instanceof AnimatedVectorDrawable) || ((AnimatedVectorDrawable) animatable).getTotalDuration() <= 0) {
                        Animatable animatable2 = this.mAnimatableIcon;
                        if ((animatable2 instanceof AnimationDrawable) && ((AnimationDrawable) animatable2).getTotalDuration() > 0) {
                            totalDuration = ((AnimationDrawable) this.mAnimatableIcon).getTotalDuration();
                        }
                    } else {
                        totalDuration = ((AnimatedVectorDrawable) this.mAnimatableIcon).getTotalDuration();
                    }
                    this.mRunning = true;
                    LongConsumer longConsumer = this.mStartListener;
                    if (longConsumer != null) {
                        longConsumer.accept(totalDuration);
                    }
                } catch (Exception e) {
                    Log.e("ShellStartingWindow", "Error while running the splash screen animated icon", e);
                    this.mRunning = false;
                    AnimatorListenerAdapter animatorListenerAdapter2 = this.mJankMonitoringListener;
                    if (animatorListenerAdapter2 != null) {
                        animatorListenerAdapter2.onAnimationCancel(null);
                    }
                    LongConsumer longConsumer2 = this.mStartListener;
                    if (longConsumer2 != null) {
                        longConsumer2.accept(0L);
                    }
                }
            } catch (Exception e2) {
                Log.e("ShellStartingWindow", "Error while running the splash screen animated", e2);
                this.mRunning = false;
                LongConsumer longConsumer3 = this.mStartListener;
                if (longConsumer3 != null) {
                    longConsumer3.accept(0L);
                }
            }
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.AdaptiveForegroundDrawable, com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.MaskBackgroundDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            ensureAnimationStarted();
            super.draw(canvas);
        }

        public void prepareAnimate(LongConsumer longConsumer) {
            stopAnimation();
            this.mStartListener = longConsumer;
        }

        public void setAnimationJankMonitoring(AnimatorListenerAdapter animatorListenerAdapter) {
            this.mJankMonitoringListener = animatorListenerAdapter;
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.AdaptiveForegroundDrawable, com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory.MaskBackgroundDrawable, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }

        public void stopAnimation() {
            if (this.mRunning) {
                onAnimationEnd();
                this.mJankMonitoringListener = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ImmobileIconDrawable extends Drawable implements Closeable {
        private Bitmap mIconBitmap;
        private final Matrix mMatrix;
        private final Paint mPaint = new Paint(7);

        public ImmobileIconDrawable(Drawable drawable, int i, int i2, boolean z, Handler handler) {
            Matrix matrix = new Matrix();
            this.mMatrix = matrix;
            if (z) {
                SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 = new SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0(0);
                splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$0 = this;
                splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$1 = drawable;
                splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0.f$2 = i2;
                VarHandle.storeStoreFence();
                handler.post(splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0);
                return;
            }
            float f = i2 / i;
            matrix.setScale(f, f);
            SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0 splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02 = new SplashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda0(1);
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$0 = this;
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$1 = drawable;
            splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02.f$2 = i;
            VarHandle.storeStoreFence();
            handler.post(splashscreenIconDrawableFactory$ImmobileIconDrawable$$ExternalSyntheticLambda02);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: preDrawIcon, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public void lambda$new$1(Drawable drawable, int i) {
            synchronized (this.mPaint) {
                StartingWindowBooster.notifyUIFirstWhenAddStartingWindow(true, false, Process.myTid());
                Trace.traceBegin(32L, "preDrawIcon");
                this.mIconBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.mIconBitmap);
                drawable.setBounds(0, 0, i, i);
                drawable.draw(canvas);
                Trace.traceEnd(32L);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (this.mPaint) {
                try {
                    Bitmap bitmap = this.mIconBitmap;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.mIconBitmap = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            synchronized (this.mPaint) {
                try {
                    Bitmap bitmap = this.mIconBitmap;
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, this.mMatrix, this.mPaint);
                    } else {
                        invalidateSelf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class MaskBackgroundDrawable extends Drawable {
        static final float DEFAULT_VIEW_PORT_SCALE = 0.6666667f;
        private static final float EXTRA_INSET_PERCENTAGE = 0.25f;
        private static final float MASK_SIZE = 100.0f;
        private static Path sMask;

        @Nullable
        private final Paint mBackgroundPaint;
        private final Matrix mMaskMatrix;
        private final Path mMaskScaleOnly;

        public MaskBackgroundDrawable(int i) {
            sMask = PathParser.createPathFromPathData(Resources.getSystem().getString(R.string.conversation_title_fallback_group_chat));
            this.mMaskScaleOnly = new Path(new Path(sMask));
            this.mMaskMatrix = new Matrix();
            if (i == 0) {
                this.mBackgroundPaint = null;
                return;
            }
            Paint paint = new Paint(7);
            this.mBackgroundPaint = paint;
            paint.setColor(i);
            paint.setStyle(Paint.Style.FILL);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.clipPath(this.mMaskScaleOnly);
            Paint paint = this.mBackgroundPaint;
            if (paint != null) {
                canvas.drawPath(this.mMaskScaleOnly, paint);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            if (rect.isEmpty()) {
                return;
            }
            updateLayerBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Paint paint = this.mBackgroundPaint;
            if (paint != null) {
                paint.setAlpha(i);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public void updateLayerBounds(Rect rect) {
            this.mMaskMatrix.setScale(rect.width() / MASK_SIZE, rect.height() / MASK_SIZE);
            sMask.transform(this.mMaskMatrix, this.mMaskScaleOnly);
        }
    }

    public static Drawable[] makeIconDrawable(int i, int i2, @NonNull Drawable drawable, int i3, int i4, boolean z, Handler handler) {
        Drawable immobileIconDrawable;
        boolean z2 = (i == 0 || i == i2) ? false : true;
        if (drawable instanceof Animatable) {
            immobileIconDrawable = new AnimatableIconAnimateListener(drawable);
        } else if (drawable instanceof AdaptiveIconDrawable) {
            z2 = false;
            immobileIconDrawable = new ImmobileIconDrawable(drawable, i3, i4, z, handler);
        } else {
            immobileIconDrawable = new ImmobileIconDrawable(new AdaptiveForegroundDrawable(drawable), i3, i4, z, handler);
        }
        return new Drawable[]{immobileIconDrawable, z2 ? new MaskBackgroundDrawable(i) : null};
    }

    public static Drawable[] makeLegacyIconDrawable(@NonNull Drawable drawable, int i, int i2, boolean z, Handler handler) {
        return new Drawable[]{new ImmobileIconDrawable(drawable, i, i2, z, handler)};
    }
}
