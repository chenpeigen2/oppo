package com.oplus.systemui.keyguard.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKgdImmersiveMaskView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKgdImmersiveMaskView";
    public float blackMaskAnimTarget;
    private ValueAnimator blackMaskAnimator;
    public int blackMaskAnimatorToken;
    public float blackMaskRatio;
    private final View blackMaskView;
    private final OplusKgdImmersiveMaskView$handler$1 handler;
    private final ImmersiveImageView immersiveImageView;
    public boolean isShowLockMaskView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImmersiveImageView extends AppCompatImageView {
        public static final /* synthetic */ int $r8$clinit = 0;
        private final Matrix drawMatrix;
        private final Paint drawPaint;
        private String logTag;
        private ValueAnimator songChangeTransitionAnimator;
        public int transitionAnimatorToken;
        private Bitmap transitionCurrentBitmap;
        public float transitionPreviousAlpha;
        private Bitmap transitionPreviousBitmap;
        public boolean transitionPreviousBitmapIsSnapshot;

        public ImmersiveImageView(Context context) {
            super(context);
            setWillNotDraw(false);
            setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.logTag = OplusKgdImmersiveMaskView.TAG;
            this.transitionPreviousAlpha = 1.0f;
            this.drawMatrix = new Matrix();
            this.drawPaint = new Paint(3);
        }

        public static final void access$endSongChangeTransition(ImmersiveImageView immersiveImageView) {
            Bitmap bitmap = immersiveImageView.transitionCurrentBitmap;
            if (bitmap != null) {
                super.setImageBitmap(bitmap);
            }
            immersiveImageView.recyclePreviousSnapshotIfNeeded();
            immersiveImageView.transitionPreviousBitmap = null;
            immersiveImageView.transitionCurrentBitmap = null;
            immersiveImageView.invalidate();
        }

        public final void drawBitmapCenterCrop(Canvas canvas, Bitmap bitmap, float f, float f2, float f3) {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fMax = Math.max(f / width, f2 / height);
            this.drawMatrix.reset();
            this.drawMatrix.setScale(fMax, fMax);
            this.drawMatrix.postTranslate(KeylinesKt$$ExternalSyntheticOutline0.m(width, fMax, f, 2.0f), KeylinesKt$$ExternalSyntheticOutline0.m(height, fMax, f2, 2.0f));
            this.drawPaint.setAlpha(RangesKt___RangesKt.coerceIn((int) (f3 * 255.0f), 0, 255));
            canvas.drawBitmap(bitmap, this.drawMatrix, this.drawPaint);
        }

        public final void drawTransitionBitmaps(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            Bitmap bitmap = this.transitionPreviousBitmap;
            Bitmap bitmap2 = this.transitionCurrentBitmap;
            if (bitmap == null || bitmap2 == null || bitmap.isRecycled() || bitmap2.isRecycled()) {
                return;
            }
            drawBitmapCenterCrop(canvas, bitmap2, width, height, 1.0f);
            float f = this.transitionPreviousAlpha;
            if (f > 0.0f) {
                drawBitmapCenterCrop(canvas, bitmap, width, height, f);
            }
        }

        public final void maskVisible(boolean z) {
            Object parent = getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                KgdLogUtil.w(this.logTag, "maskVisible: parent is not a View or is null, parent=" + getParent());
                return;
            }
            view.setVisibility(z ? 0 : 8);
            String str = this.logTag;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                sbM16m.append("maskVisible: isVisible=" + z + ", visibility=" + view.getVisibility());
                Log.d("SystemUi--Keyguard", sbM16m.toString());
            }
        }

        @Override // android.widget.ImageView, android.view.View
        public void onDraw(Canvas canvas) {
            if (this.transitionPreviousBitmap == null || this.transitionCurrentBitmap == null) {
                super.onDraw(canvas);
            } else {
                drawTransitionBitmaps(canvas);
            }
        }

        public final void recyclePreviousSnapshotIfNeeded() {
            if (this.transitionPreviousBitmapIsSnapshot) {
                Bitmap bitmap = this.transitionPreviousBitmap;
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                this.transitionPreviousBitmapIsSnapshot = false;
            }
        }

        public final void release() {
            int i = this.transitionAnimatorToken;
            this.transitionAnimatorToken = i >= 2147483646 ? 0 : i + 1;
            ValueAnimator valueAnimator = this.songChangeTransitionAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.songChangeTransitionAnimator = null;
            recyclePreviousSnapshotIfNeeded();
            this.transitionPreviousBitmap = null;
            this.transitionCurrentBitmap = null;
        }

        public final void setImageBitmapCompat(Bitmap bitmap) {
            int i = this.transitionAnimatorToken;
            this.transitionAnimatorToken = i >= 2147483646 ? 0 : i + 1;
            ValueAnimator valueAnimator = this.songChangeTransitionAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.songChangeTransitionAnimator = null;
            recyclePreviousSnapshotIfNeeded();
            this.transitionPreviousBitmap = null;
            this.transitionCurrentBitmap = null;
            super.setImageBitmap(bitmap);
        }

        public final void setLogTag(String str) {
            this.logTag = str;
        }

        @Override // android.view.View
        public void setTransitionAlpha(float f) {
            this.transitionPreviousAlpha = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            invalidate();
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void startImmersiveChangeTransition(android.graphics.Bitmap r7, android.graphics.Bitmap r8, boolean r9, final kotlin.jvm.functions.Function0 r10) {
            /*
                r6 = this;
                java.lang.String r0 = r6.logTag
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "startImmersiveChangeTransition previousBitmap="
                r1.<init>(r2)
                r1.append(r7)
                java.lang.String r2 = " currentBitmap="
                r1.append(r2)
                r1.append(r8)
                java.lang.String r1 = r1.toString()
                com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r1)
                boolean r0 = r7.isRecycled()
                if (r0 != 0) goto Ldd
                boolean r0 = r8.isRecycled()
                if (r0 == 0) goto L2a
                goto Ldd
            L2a:
                android.graphics.Bitmap r0 = r6.transitionPreviousBitmap
                r1 = 0
                if (r0 == 0) goto L74
                android.graphics.Bitmap r0 = r6.transitionCurrentBitmap
                if (r0 == 0) goto L74
                if (r9 != 0) goto L74
                int r9 = r6.getWidth()
                int r0 = r6.getHeight()
                if (r9 <= 0) goto L74
                if (r0 <= 0) goto L74
                android.graphics.Bitmap r2 = r6.transitionPreviousBitmap
                if (r2 == 0) goto L74
                android.graphics.Bitmap r2 = r6.transitionCurrentBitmap
                if (r2 == 0) goto L74
                android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r9, r0, r2)
                long r2 = java.lang.System.currentTimeMillis()
                android.graphics.Canvas r0 = new android.graphics.Canvas
                r0.<init>(r9)
                r6.drawTransitionBitmaps(r0)
                java.lang.String r0 = r6.logTag
                long r4 = java.lang.System.currentTimeMillis()
                long r4 = r4 - r2
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "drawTransitionBitmaps cost "
                r2.<init>(r3)
                r2.append(r4)
                java.lang.String r2 = r2.toString()
                com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r2)
                goto L75
            L74:
                r9 = r1
            L75:
                if (r9 != 0) goto L78
                goto L79
            L78:
                r7 = r9
            L79:
                r0 = 0
                r2 = 1
                if (r9 == 0) goto L7f
                r9 = r2
                goto L80
            L7f:
                r9 = r0
            L80:
                int r3 = r6.transitionAnimatorToken
                r4 = 2147483646(0x7ffffffe, float:NaN)
                if (r3 < r4) goto L88
                goto L8a
            L88:
                int r0 = r3 + 1
            L8a:
                r6.transitionAnimatorToken = r0
                android.animation.ValueAnimator r3 = r6.songChangeTransitionAnimator
                if (r3 == 0) goto L93
                r3.cancel()
            L93:
                r6.recyclePreviousSnapshotIfNeeded()
                r6.transitionPreviousBitmap = r7
                r6.transitionPreviousBitmapIsSnapshot = r9
                r6.transitionCurrentBitmap = r8
                r7 = 1065353216(0x3f800000, float:1.0)
                r6.transitionPreviousAlpha = r7
                r6.setImageDrawable(r1)
                r6.invalidate()
                r7 = 2
                float[] r7 = new float[r7]
                r7 = {x00ec: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r7)
                kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
                r8.<init>()
                r3 = 300(0x12c, double:1.48E-321)
                r7.setDuration(r3)
                com.coui.appcompat.animation.COUIEaseInterpolator r9 = new com.coui.appcompat.animation.COUIEaseInterpolator
                r9.<init>()
                r7.setInterpolator(r9)
                com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1 r9 = new com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1
                r9.<init>(r2)
                r9.this$0 = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.addUpdateListener(r9)
                com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$ImmersiveImageView$startImmersiveChangeTransition$1$2 r9 = new com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$ImmersiveImageView$startImmersiveChangeTransition$1$2
                r9.<init>()
                r7.addListener(r9)
                r6.songChangeTransitionAnimator = r7
                r7.start()
                return
            Ldd:
                java.lang.String r6 = r6.logTag
                java.lang.String r7 = "startImmersiveChangeTransition: bitmap is recycled"
                com.oplusos.keyguard.utils.KgdLogUtil.w(r6, r7)
                if (r10 == 0) goto Lea
                r10.invoke()
            Lea:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView.ImmersiveImageView.startImmersiveChangeTransition(android.graphics.Bitmap, android.graphics.Bitmap, boolean, kotlin.jvm.functions.Function0):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$startImmersiveChangeTransition$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Bitmap $currentBitmap;
        public /* synthetic */ Function0 $onEnd;
        public /* synthetic */ Bitmap $previousBitmap;
        public /* synthetic */ OplusKgdImmersiveMaskView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.immersiveImageView.startImmersiveChangeTransition(this.$previousBitmap, this.$currentBitmap, this.this$0.isShowLockMaskView(), this.$onEnd);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$handler$1] */
    public OplusKgdImmersiveMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ImmersiveImageView immersiveImageView = new ImmersiveImageView(context);
        this.immersiveImageView = immersiveImageView;
        View view = new View(context);
        view.setBackgroundColor(-16777216);
        view.setAlpha(0.0f);
        this.blackMaskView = view;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 101) {
                    this.this$0.updateBlackMaskAlpha(0.3f);
                }
            }
        };
        setBackgroundColor(-16777216);
        immersiveImageView.setLogTag(getLogTag());
        addView(immersiveImageView, new FrameLayout.LayoutParams(-1, -1));
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    public String getLogTag() {
        return TAG;
    }

    public boolean isShowLockMaskView() {
        return this.isShowLockMaskView;
    }

    public final void makeImmersiveImageViewVisible(boolean z) {
        this.immersiveImageView.maskVisible(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.blackMaskAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.blackMaskAnimator = null;
        this.immersiveImageView.release();
    }

    public final void resetBlackMaskRatio() {
        removeMessages(101);
        int i = this.blackMaskAnimatorToken;
        this.blackMaskAnimatorToken = i >= 2147483646 ? 0 : i + 1;
        ValueAnimator valueAnimator = this.blackMaskAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.blackMaskAnimator = null;
        this.blackMaskAnimTarget = 0.0f;
        updateBlackMaskAlpha(0.0f);
    }

    public final void setBlackMaskRatio(float f) {
        KgdLogUtil.i(getLogTag(), "setBlackMaskRatio-" + f);
        removeMessages(101);
        final float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (Math.abs(fCoerceIn - this.blackMaskRatio) < 0.001f) {
            this.blackMaskAnimTarget = fCoerceIn;
            updateBlackMaskAlpha(fCoerceIn);
            return;
        }
        ValueAnimator valueAnimator = this.blackMaskAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning() || Math.abs(fCoerceIn - this.blackMaskAnimTarget) >= 0.001f) {
            float f2 = this.blackMaskRatio;
            this.blackMaskAnimTarget = fCoerceIn;
            int i = this.blackMaskAnimatorToken;
            int i2 = 0;
            final int i3 = i >= 2147483646 ? 0 : i + 1;
            this.blackMaskAnimatorToken = i3;
            ValueAnimator valueAnimator2 = this.blackMaskAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, fCoerceIn);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
            OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1 oplusKgdImmersiveMaskView$setBlackMaskRatio$1$1 = new OplusKgdImmersiveMaskView$setBlackMaskRatio$1$1(i2);
            oplusKgdImmersiveMaskView$setBlackMaskRatio$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusKgdImmersiveMaskView$setBlackMaskRatio$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView$setBlackMaskRatio$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    int i4 = i3;
                    OplusKgdImmersiveMaskView oplusKgdImmersiveMaskView = this;
                    if (i4 != oplusKgdImmersiveMaskView.blackMaskAnimatorToken) {
                        return;
                    }
                    oplusKgdImmersiveMaskView.blackMaskAnimator = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    int i4 = i3;
                    OplusKgdImmersiveMaskView oplusKgdImmersiveMaskView = this;
                    if (i4 != oplusKgdImmersiveMaskView.blackMaskAnimatorToken) {
                        return;
                    }
                    oplusKgdImmersiveMaskView.updateBlackMaskAlpha(fCoerceIn);
                    this.blackMaskAnimator = null;
                }
            });
            this.blackMaskAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public final void setBlackMaskRatioForWorkShopAod() {
        ValueAnimator valueAnimator = this.blackMaskAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        updateBlackMaskAlpha(1.0f);
        removeMessages(101);
        sendEmptyMessageDelayed(101, 400L);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.immersiveImageView.setImageBitmapCompat(bitmap);
    }

    public final void setImmersiveContentAlpha(float f) {
        this.immersiveImageView.setAlpha(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
    }

    public void setShowLockMaskView(boolean z) {
        this.isShowLockMaskView = z;
    }

    public final void startImmersiveChangeTransition(Bitmap bitmap, Bitmap bitmap2, Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.immersiveImageView.startImmersiveChangeTransition(bitmap, bitmap2, isShowLockMaskView(), function0);
            return;
        }
        OplusKgdImmersiveMaskView$handler$1 oplusKgdImmersiveMaskView$handler$1 = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$previousBitmap = bitmap;
        anonymousClass1.$currentBitmap = bitmap2;
        anonymousClass1.$onEnd = function0;
        VarHandle.storeStoreFence();
        oplusKgdImmersiveMaskView$handler$1.post(anonymousClass1);
    }

    public final void updateBlackMaskAlpha(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.blackMaskRatio = fCoerceIn;
        this.blackMaskView.setAlpha(fCoerceIn);
    }

    public void startImmersiveChangeTransition(Bitmap bitmap, Bitmap bitmap2) {
        startImmersiveChangeTransition(bitmap, bitmap2, null);
    }

    public OplusKgdImmersiveMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ OplusKgdImmersiveMaskView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public OplusKgdImmersiveMaskView(Context context) {
        this(context, null, 6, 0);
    }
}
