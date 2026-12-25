package com.coui.appcompat.progressbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper;
import com.support.progressbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILoadingView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final String mAccessDescription;
    public float mArcRadius;
    public RectF mArcRect;
    public Paint mBackGroundPaint;
    public final AnonymousClass1 mCOUIViewTalkBalkInteraction;
    public float mCurrentStepProgress;
    public float mHalfHeight;
    public float mHalfStrokeWidth;
    public float mHalfWidth;
    public int mHeight;
    public boolean mIsAnimationCreated;
    public boolean mIsAnimationStarted;
    public int mLoadingType;
    public int mLoadingViewBgCircleColor;
    public int mLoadingViewColor;
    public ValueAnimator mProgressAnimator;
    public Paint mProgressPaint;
    public final float mStrokeWidth;
    public int mWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.progressbar.COUILoadingView$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIViewExplorerByTouchHelper.COUIViewTalkBalkInteraction {
        public /* synthetic */ COUILoadingView this$0;

        @Override // com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper.COUIViewTalkBalkInteraction
        public CharSequence getClassName() {
            return null;
        }

        @Override // com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper.COUIViewTalkBalkInteraction
        public int getCurrentPosition() {
            return -1;
        }

        @Override // com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper.COUIViewTalkBalkInteraction
        public int getDisablePosition() {
            return -1;
        }

        @Override // com.coui.appcompat.touchhelper.COUIViewExplorerByTouchHelper.COUIViewTalkBalkInteraction
        public int getItemCounts() {
            return 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadingAnimUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        public WeakReference mWeakRef;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            valueAnimator.getAnimatedFraction();
            COUILoadingView cOUILoadingView = (COUILoadingView) this.mWeakRef.get();
            if (cOUILoadingView != null) {
                if (cOUILoadingView.isAttachedToWindow() && cOUILoadingView.getVisibility() == 0) {
                    cOUILoadingView.invalidate();
                    return;
                }
                int i = COUILoadingView.$r8$clinit;
                Log.e("COUILoadingView", "LoadingView state error,cancelAnimations");
                ValueAnimator valueAnimator2 = cOUILoadingView.mProgressAnimator;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            }
        }
    }

    public COUILoadingView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mWidth = 0;
        this.mHeight = 0;
        this.mLoadingType = 1;
        this.mAccessDescription = null;
        this.mIsAnimationCreated = false;
        this.mIsAnimationStarted = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCOUIViewTalkBalkInteraction = anonymousClass1;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadingView, i, i2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_loading_view_default_length);
        this.mWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.mHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        this.mLoadingType = typedArrayObtainStyledAttributes.getInteger(3, 1);
        this.mLoadingViewColor = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.mLoadingViewBgCircleColor = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.coui_circle_loading_strokewidth);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.coui_circle_loading_medium_strokewidth);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.coui_circle_loading_large_strokewidth);
        this.mStrokeWidth = dimensionPixelSize2;
        int i3 = this.mLoadingType;
        if (1 == i3) {
            this.mStrokeWidth = dimensionPixelSize3;
        } else if (2 == i3) {
            this.mStrokeWidth = dimensionPixelSize4;
        }
        COUIViewExplorerByTouchHelper cOUIViewExplorerByTouchHelper = new COUIViewExplorerByTouchHelper(this);
        cOUIViewExplorerByTouchHelper.mTempRect = new Rect();
        cOUIViewExplorerByTouchHelper.mCOUIViewTalkBalkInteraction = null;
        cOUIViewExplorerByTouchHelper.mHostView = this;
        VarHandle.storeStoreFence();
        cOUIViewExplorerByTouchHelper.setCOUIViewTalkBalkInteraction(anonymousClass1);
        ViewCompat.setAccessibilityDelegate(this, cOUIViewExplorerByTouchHelper);
        setImportantForAccessibility(1);
        this.mAccessDescription = context.getString(R.string.coui_loading_view_access_string);
        initProgressPaint();
        Paint paint = new Paint(1);
        this.mBackGroundPaint = paint;
        paint.setColor(this.mLoadingViewBgCircleColor);
        this.mBackGroundPaint.setStyle(Paint.Style.STROKE);
        this.mBackGroundPaint.setStrokeWidth(this.mStrokeWidth);
    }

    public final void createAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mProgressAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(480L);
        this.mProgressAnimator.setInterpolator(new COUILinearInterpolator());
        ValueAnimator valueAnimator = this.mProgressAnimator;
        LoadingAnimUpdateListener loadingAnimUpdateListener = new LoadingAnimUpdateListener();
        loadingAnimUpdateListener.mWeakRef = new WeakReference(this);
        valueAnimator.addUpdateListener(loadingAnimUpdateListener);
        this.mProgressAnimator.setRepeatMode(1);
        this.mProgressAnimator.setRepeatCount(-1);
        this.mProgressAnimator.setInterpolator(new COUILinearInterpolator());
    }

    public final void initArcRect() {
        this.mHalfStrokeWidth = this.mStrokeWidth / 2.0f;
        this.mHalfWidth = getWidth() / 2;
        this.mHalfHeight = getHeight() / 2;
        this.mArcRadius = this.mHalfWidth - this.mHalfStrokeWidth;
        float f = this.mHalfWidth;
        float f2 = this.mArcRadius;
        this.mArcRect = new RectF(f - f2, f - f2, f + f2, f + f2);
    }

    public final void initProgressPaint() {
        Paint paint = new Paint(1);
        this.mProgressPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mProgressPaint.setColor(this.mLoadingViewColor);
        this.mProgressPaint.setStrokeWidth(this.mStrokeWidth);
        this.mProgressPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mIsAnimationCreated) {
            createAnimator();
            this.mIsAnimationCreated = true;
        }
        if (this.mIsAnimationStarted || getVisibility() != 0) {
            return;
        }
        startAnimations();
        this.mIsAnimationStarted = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mProgressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mProgressAnimator.removeAllListeners();
            this.mProgressAnimator.removeAllUpdateListeners();
            this.mProgressAnimator = null;
        }
        this.mIsAnimationCreated = false;
        this.mIsAnimationStarted = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.mCurrentStepProgress = ((SystemClock.uptimeMillis() % 1000) * 360) / 1000.0f;
        float f = this.mHalfWidth;
        canvas.drawCircle(f, f, this.mArcRadius, this.mBackGroundPaint);
        canvas.save();
        canvas.rotate(-90.0f, this.mHalfWidth, this.mHalfHeight);
        if (this.mArcRect == null) {
            initArcRect();
        }
        RectF rectF = this.mArcRect;
        float f2 = this.mCurrentStepProgress;
        canvas.drawArc(rectF, f2 - 30.0f, (2.0f - Math.abs((180.0f - f2) / 180.0f)) * 60.0f, false, this.mProgressPaint);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mArcRect == null) {
            initArcRect();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.mWidth, this.mHeight);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        initArcRect();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (getVisibility() != 0 || !isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.mProgressAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.mIsAnimationStarted = false;
            return;
        }
        if (!this.mIsAnimationCreated) {
            createAnimator();
            this.mIsAnimationCreated = true;
        }
        if (this.mIsAnimationStarted) {
            return;
        }
        startAnimations();
        this.mIsAnimationStarted = true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0 && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            startAnimations();
            return;
        }
        ValueAnimator valueAnimator = this.mProgressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setLoadingType(int i) {
        this.mLoadingType = i;
    }

    public void setLoadingViewBgCircleColor(int i) {
        this.mLoadingViewBgCircleColor = i;
        Paint paint = new Paint(1);
        this.mBackGroundPaint = paint;
        paint.setColor(this.mLoadingViewBgCircleColor);
        this.mBackGroundPaint.setStyle(Paint.Style.STROKE);
        this.mBackGroundPaint.setStrokeWidth(this.mStrokeWidth);
    }

    public void setLoadingViewColor(int i) {
        this.mLoadingViewColor = i;
        initProgressPaint();
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public final void startAnimations() {
        ValueAnimator valueAnimator = this.mProgressAnimator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.mProgressAnimator.cancel();
            }
            this.mProgressAnimator.start();
        }
    }

    public COUILoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiLoadingViewStyle);
    }

    public COUILoadingView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, R.attr.couiLoadingViewStyle, R.style.Widget_COUI_COUILoadingView);
    }

    public COUILoadingView(Context context) {
        this(context, null);
    }
}
