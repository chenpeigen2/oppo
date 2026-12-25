package com.coui.appcompat.indicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.support.indicator.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUIPageIndicator extends View {
    public static final ArgbEvaluator COLOR_EVALUATOR;
    public static final boolean DEBUG;
    public static final COUIEaseInterpolator DEFAULT_INTERPOLATOR;
    public int mDotColor;
    public final Paint mDotPaint;
    public long mDownTime;
    public int mIndicatorDescriptionID;
    public boolean mIsClickable;
    public final PageIndicatorModel mModel;
    public final float mMoveFactorThreshold;
    public final float mNormalDotSize;
    public OnIndicatorDotClickListener mOnDotClickListener;
    public String mStartContentDescription;
    public final float[] mTouchPoint;
    public int mTraceColor;
    public final Paint mTracePaint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class IndicatorSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<IndicatorSavedState> CREATOR = new AnonymousClass1();
        public float mCurrentPosition;
        public int mDotsCount;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.indicator.COUIPageIndicator$IndicatorSavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                IndicatorSavedState indicatorSavedState = new IndicatorSavedState(parcel, IndicatorSavedState.class.getClassLoader());
                indicatorSavedState.mDotsCount = 0;
                indicatorSavedState.mCurrentPosition = 0.0f;
                indicatorSavedState.mDotsCount = parcel.readInt();
                indicatorSavedState.mCurrentPosition = parcel.readFloat();
                return indicatorSavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new IndicatorSavedState[i];
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("IndicatorSavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("mDotsCount = ");
            sb.append(this.mDotsCount);
            sb.append(" mCurrentPosition = ");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.mCurrentPosition, "}", sb);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mDotsCount);
            parcel.writeFloat(this.mCurrentPosition);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnIndicatorDotClickListener {
        void onClick(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class PageIndicatorDotModel {
        public RectF mBounds;
        public float mCenterX;
        public float mCenterY;
        public int mFillColor;
        public int mId;
        public float mOffsetX;
        public float mRadius;

        public final void dump() {
            COUILog.d(COUIPageIndicator.DEBUG, "id = " + this.mId + " dot = (" + this.mCenterX + ", " + this.mCenterY + ", " + this.mRadius + ") bounds = " + this.mBounds + " offsetX = " + this.mOffsetX);
        }

        public RectF getBounds() {
            return this.mBounds;
        }

        public float getCenterX() {
            return this.mCenterX;
        }

        public float getCenterY() {
            return this.mCenterY;
        }

        public int getFillColor() {
            return this.mFillColor;
        }

        public int getId() {
            return this.mId;
        }

        public float getRadius() {
            return this.mRadius;
        }

        public void setCenterX(float f) {
            this.mCenterX = f;
            updateBounds();
        }

        public void setCenterY(float f) {
            this.mCenterY = f;
            updateBounds();
        }

        public void setFillColor(int i) {
            this.mFillColor = i;
        }

        public void setId(int i) {
            this.mId = i;
        }

        public void setOffsetX(float f) {
            this.mOffsetX = f;
            updateBounds();
        }

        public void setRadius(float f) {
            this.mRadius = f;
            updateBounds();
        }

        public final void updateBounds() {
            RectF rectF = this.mBounds;
            float f = this.mOffsetX;
            float f2 = this.mCenterX;
            float f3 = this.mRadius;
            float f4 = this.mCenterY;
            rectF.set((f + f2) - f3, f4 - f3, f + f2 + f3, f4 + f3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class PageIndicatorModel {
        public int mAccessCurrentIndex;
        public int mCurrentIndex;
        public float mCurrentOffset;
        public AnonymousClass1 mCurrentPosition;
        public LinkedList mDots;
        public float mDrawHorizontalOffset;
        public int mIndicatorCount;
        public float mInterval;
        public Matrix mInvertMatrix;
        public float mMaskOffset;
        public Matrix mMatrix;
        public boolean mMovingToEnd;
        public Path mPath;
        public Path mPathDown;
        public Path mPathLeft;
        public Path mPathRight;
        public Path mPathUp;
        public float[] mScaleMaskIndex;
        public float[] mScaleMaskSize;
        public float[] mScaleSize;
        public SpringAnimation mSpringAnimation;
        public Path mTraceRectPath;
        public COUIPageIndicator mViewHost;
        public float[] mVisibleBounds;
        public float mVisibleOffset;
        public RectF mVisibleRect;
        public /* synthetic */ COUIPageIndicator this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.indicator.COUIPageIndicator$PageIndicatorModel$1, reason: invalid class name */
        /* loaded from: classes4.dex */
        public final class AnonymousClass1 extends FloatPropertyCompat {
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return ((PageIndicatorModel) obj).getCurrentPosition();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                int iFloor = (int) Math.floor(f);
                ((PageIndicatorModel) obj).setCurrentPositionInternal(f - iFloor, iFloor);
            }
        }

        private float getColorFactor() {
            float f = this.mCurrentOffset;
            if (f <= 0.05f) {
                return f / 0.05f;
            }
            if (f >= 0.95f) {
                return (1.0f - f) / 0.05f;
            }
            return 1.0f;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private float getMoveFactor() {
            /*
                r7 = this;
                float r0 = r7.mCurrentOffset
                r1 = 1028443341(0x3d4ccccd, float:0.05)
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r3 = 1073741824(0x40000000, float:2.0)
                r4 = 1055286886(0x3ee66666, float:0.45)
                r5 = 1056964608(0x3f000000, float:0.5)
                if (r2 <= 0) goto L1e
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 > 0) goto L1e
                com.coui.appcompat.animation.COUIEaseInterpolator r2 = com.coui.appcompat.indicator.COUIPageIndicator.DEFAULT_INTERPOLATOR
                float r0 = r0 - r1
                float r0 = r0 / r4
                float r0 = r2.getInterpolation(r0)
            L1c:
                float r0 = r0 / r3
                goto L36
            L1e:
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 <= 0) goto L35
                r2 = 1064514355(0x3f733333, float:0.95)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 >= 0) goto L35
                com.coui.appcompat.animation.COUIEaseInterpolator r2 = com.coui.appcompat.indicator.COUIPageIndicator.DEFAULT_INTERPOLATOR
                r6 = 1065353216(0x3f800000, float:1.0)
                float r6 = r6 - r0
                float r6 = r6 - r1
                float r6 = r6 / r4
                float r0 = r2.getInterpolation(r6)
                goto L1c
            L35:
                r0 = 0
            L36:
                com.coui.appcompat.indicator.COUIPageIndicator r7 = r7.this$0
                float r7 = r7.mMoveFactorThreshold
                int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r1 >= 0) goto L3f
                return r7
            L3f:
                float r5 = r5 - r7
                int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r7 <= 0) goto L45
                return r5
            L45:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.indicator.COUIPageIndicator.PageIndicatorModel.getMoveFactor():float");
        }

        public float getCurrentPosition() {
            return this.mCurrentIndex + this.mCurrentOffset;
        }

        public int getDotsCount() {
            return this.mIndicatorCount;
        }

        public RectF getVisibleRect() {
            RectF rectF = this.mVisibleRect;
            float fMin = Math.min(6, this.mIndicatorCount);
            float f = this.mInterval;
            float f2 = this.this$0.mNormalDotSize;
            rectF.set(0.0f, 0.0f, (f + f2) * fMin, f2);
            return this.mVisibleRect;
        }

        public final void onDraw(Canvas canvas) {
            int i;
            canvas.save();
            float[] fArr = this.mVisibleBounds;
            this.mMatrix.reset();
            COUIPageIndicator cOUIPageIndicator = this.this$0;
            boolean zIsLayoutRtl = cOUIPageIndicator.isLayoutRtl();
            Matrix matrix = this.mMatrix;
            if (zIsLayoutRtl) {
                matrix.setTranslate(fArr[0] - this.mDrawHorizontalOffset, 0.0f);
                Matrix matrix2 = this.mMatrix;
                float f = fArr[0];
                matrix2.postRotate(180.0f, ChangeSize$$ExternalSyntheticOutline0.m(fArr[1], f, 2.0f, f), cOUIPageIndicator.mNormalDotSize / 2.0f);
            } else {
                matrix.setTranslate((-fArr[0]) + this.mDrawHorizontalOffset, 0.0f);
            }
            canvas.setMatrix(this.mMatrix);
            this.mMatrix.invert(this.mInvertMatrix);
            boolean z = COUIPageIndicator.DEBUG;
            StringBuilder sb = new StringBuilder("draw rect bounds = ");
            PathSegment$$ExternalSyntheticOutline0.m(fArr, sb, " horizontalOffset = ");
            sb.append(this.mDrawHorizontalOffset);
            COUILog.d(z, sb.toString());
            Iterator it = this.mDots.iterator();
            while (it.hasNext()) {
                PageIndicatorDotModel pageIndicatorDotModel = (PageIndicatorDotModel) it.next();
                int iIndexOf = this.mDots.indexOf(pageIndicatorDotModel);
                if (this.mCurrentOffset == 0.0f || (iIndexOf != (i = this.mCurrentIndex) && iIndexOf - 1 != i)) {
                    float f2 = pageIndicatorDotModel.mCenterX;
                    float f3 = pageIndicatorDotModel.mRadius;
                    if (f2 + f3 >= fArr[0] && f2 - f3 <= fArr[1]) {
                        boolean z2 = COUIPageIndicator.DEBUG;
                        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iIndexOf, "drawDots: dot index = ", " dot radius = ");
                        sbM.append(pageIndicatorDotModel.mRadius);
                        sbM.append(" dot location = (");
                        sbM.append(pageIndicatorDotModel.mCenterX);
                        sbM.append(", ");
                        sbM.append(pageIndicatorDotModel.mCenterY);
                        sbM.append(") left = ");
                        sbM.append(fArr[0]);
                        sbM.append(" right = ");
                        sbM.append(fArr[1]);
                        COUILog.d(z2, sbM.toString());
                        if (iIndexOf == this.mCurrentIndex) {
                            pageIndicatorDotModel.setFillColor(cOUIPageIndicator.mTraceColor);
                        } else {
                            pageIndicatorDotModel.setFillColor(cOUIPageIndicator.mDotColor);
                        }
                        Paint paint = cOUIPageIndicator.mDotPaint;
                        paint.setColor(pageIndicatorDotModel.mFillColor);
                        float f4 = pageIndicatorDotModel.mCenterX;
                        float f5 = pageIndicatorDotModel.mRadius;
                        float f6 = pageIndicatorDotModel.mCenterY;
                        canvas.drawOval(f4 - f5, f6 - f5, f4 + f5, f6 + f5, paint);
                    }
                }
            }
            if (this.mCurrentOffset != 0.0f) {
                float colorFactor = getColorFactor();
                if (colorFactor == 1.0f) {
                    cOUIPageIndicator.mTracePaint.setColor(cOUIPageIndicator.mTraceColor);
                    canvas.drawPath(this.mPath, cOUIPageIndicator.mTracePaint);
                } else {
                    float f7 = this.mCurrentOffset;
                    Paint paint2 = cOUIPageIndicator.mTracePaint;
                    if (f7 <= 0.5f) {
                        paint2.setColor(cOUIPageIndicator.mTraceColor);
                        canvas.drawPath(this.mPathLeft, cOUIPageIndicator.mTracePaint);
                        cOUIPageIndicator.mTracePaint.setColor(((Integer) COUIPageIndicator.COLOR_EVALUATOR.evaluate(colorFactor, Integer.valueOf(cOUIPageIndicator.mDotColor), Integer.valueOf(cOUIPageIndicator.mTraceColor))).intValue());
                    } else {
                        paint2.setColor(((Integer) COUIPageIndicator.COLOR_EVALUATOR.evaluate(colorFactor, Integer.valueOf(cOUIPageIndicator.mDotColor), Integer.valueOf(cOUIPageIndicator.mTraceColor))).intValue());
                        canvas.drawPath(this.mPathLeft, cOUIPageIndicator.mTracePaint);
                        cOUIPageIndicator.mTracePaint.setColor(cOUIPageIndicator.mTraceColor);
                    }
                    canvas.drawPath(this.mPathRight, cOUIPageIndicator.mTracePaint);
                }
            }
            canvas.restore();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x033c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setCurrentPositionInternal(float r37, int r38) {
            /*
                Method dump skipped, instructions count: 1649
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.indicator.COUIPageIndicator.PageIndicatorModel.setCurrentPositionInternal(float, int):void");
        }

        public final void verifyMask(boolean z) {
            if (z) {
                if (this.mIndicatorCount >= 6) {
                    this.mMaskOffset = Math.max(0.0f, this.mMaskOffset - 1.0f);
                } else {
                    this.mMaskOffset = 0.0f;
                }
            }
            int i = this.mIndicatorCount;
            float[] fArr = this.mScaleMaskSize;
            if (i < 6) {
                fArr[0] = 5.0f;
            } else {
                fArr[0] = 3.0f;
            }
        }
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUIPageIndicator", 3);
        DEFAULT_INTERPOLATOR = new COUIEaseInterpolator();
        COLOR_EVALUATOR = new ArgbEvaluator();
    }

    public COUIPageIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTouchPoint = new float[2];
        this.mMoveFactorThreshold = 0.005f;
        this.mDownTime = 0L;
        this.mIndicatorDescriptionID = R.plurals.coui_page_indicator_description;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPageIndicator, i, i2);
        this.mTraceColor = typedArrayObtainStyledAttributes.getColor(9, 0);
        this.mDotColor = typedArrayObtainStyledAttributes.getColor(1, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.mNormalDotSize = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.mIsClickable = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        PageIndicatorModel pageIndicatorModel = new PageIndicatorModel();
        pageIndicatorModel.this$0 = this;
        pageIndicatorModel.mDots = new LinkedList();
        pageIndicatorModel.mTraceRectPath = new Path();
        pageIndicatorModel.mVisibleRect = new RectF();
        pageIndicatorModel.mVisibleBounds = new float[2];
        pageIndicatorModel.mPath = new Path();
        pageIndicatorModel.mPathLeft = new Path();
        pageIndicatorModel.mPathRight = new Path();
        pageIndicatorModel.mPathUp = new Path();
        pageIndicatorModel.mPathDown = new Path();
        pageIndicatorModel.mMatrix = new Matrix();
        pageIndicatorModel.mInvertMatrix = new Matrix();
        PageIndicatorModel.AnonymousClass1 anonymousClass1 = new PageIndicatorModel.AnonymousClass1("currentPosition");
        pageIndicatorModel.mCurrentPosition = anonymousClass1;
        pageIndicatorModel.mIndicatorCount = 0;
        pageIndicatorModel.mDrawHorizontalOffset = 0.0f;
        pageIndicatorModel.mVisibleOffset = 0.0f;
        pageIndicatorModel.mMovingToEnd = false;
        pageIndicatorModel.mViewHost = this;
        pageIndicatorModel.mScaleMaskIndex = new float[]{0.0f, f, f, f - ((9.0f - fArr[2]) / 2.0f)};
        float[] fArr = {3.0f, 5.0f, 7.0f, 9.0f};
        pageIndicatorModel.mScaleMaskSize = fArr;
        pageIndicatorModel.mScaleSize = new float[]{dimension / 2.0f, dimension2 / 2.0f, dimension3 / 2.0f, 0.0f};
        float f = 0.0f - ((5.0f - fArr[0]) / 2.0f);
        float f2 = f - ((7.0f - fArr[1]) / 2.0f);
        pageIndicatorModel.mMaskOffset = 0.0f;
        pageIndicatorModel.mInterval = dimension4 * 2.0f;
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(1500.0f);
        SpringAnimation springAnimation = new SpringAnimation(anonymousClass1, pageIndicatorModel);
        pageIndicatorModel.mSpringAnimation = springAnimation;
        springAnimation.setSpring(springForce);
        pageIndicatorModel.mSpringAnimation.setMinimumVisibleChange(0.005f);
        VarHandle.storeStoreFence();
        this.mModel = pageIndicatorModel;
        Paint paint = new Paint(1);
        this.mDotPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mTracePaint = paint2;
        paint2.setColor(this.mTraceColor);
        setFocusable(false);
    }

    @Override // android.view.View
    public final boolean callOnClick() {
        OnIndicatorDotClickListener onIndicatorDotClickListener;
        if (this.mIsClickable && (onIndicatorDotClickListener = this.mOnDotClickListener) != null) {
            PageIndicatorModel pageIndicatorModel = this.mModel;
            float[] fArr = this.mTouchPoint;
            float[] fArr2 = {fArr[0], fArr[1]};
            pageIndicatorModel.mInvertMatrix.mapPoints(fArr2);
            Iterator it = pageIndicatorModel.mDots.iterator();
            float f = -1.0f;
            int iIndexOf = -1;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PageIndicatorDotModel pageIndicatorDotModel = (PageIndicatorDotModel) it.next();
                if (pageIndicatorDotModel.getBounds().contains(fArr2[0], fArr2[1])) {
                    iIndexOf = pageIndicatorModel.mDots.indexOf(pageIndicatorDotModel);
                    break;
                }
                float fAbs = pageIndicatorModel.this$0.isLayoutRtl() ? Math.abs(fArr2[0] - (pageIndicatorDotModel.getBounds().centerX() - (pageIndicatorDotModel.getBounds().width() / 2.0f))) : Math.abs(fArr2[0] - pageIndicatorDotModel.getBounds().centerX());
                if (iIndexOf == -1 || fAbs < f) {
                    iIndexOf = pageIndicatorModel.mDots.indexOf(pageIndicatorDotModel);
                    f = fAbs;
                }
            }
            onIndicatorDotClickListener.onClick(iIndexOf);
        }
        invalidate();
        return super.callOnClick();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() throws Resources.NotFoundException {
        StringBuilder sb = new StringBuilder();
        String string = getResources().getString(R.string.indicator_content_description);
        if (!TextUtils.isEmpty(this.mStartContentDescription)) {
            string = this.mStartContentDescription;
        }
        sb.append(string);
        sb.append(", ");
        int i = this.mModel.mAccessCurrentIndex + 1;
        sb.append(getResources().getQuantityString(this.mIndicatorDescriptionID, i, Integer.valueOf(i), Integer.valueOf(this.mModel.mDots.size()), Integer.valueOf(this.mModel.mDots.size())));
        sb.append(", ");
        sb.append(getResources().getString(R.string.indicator_content_end));
        return sb.toString();
    }

    public int getDotsCount() {
        return this.mModel.getDotsCount();
    }

    public boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mModel.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        RectF visibleRect = this.mModel.getVisibleRect();
        setMeasuredDimension((int) Math.ceil(visibleRect.width()), (int) Math.ceil(visibleRect.height()));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        IndicatorSavedState indicatorSavedState = (IndicatorSavedState) parcelable;
        super.onRestoreInstanceState(indicatorSavedState.getSuperState());
        setDotsCount(indicatorSavedState.mDotsCount);
        float f = indicatorSavedState.mCurrentPosition;
        int i = (int) f;
        setCurrentPosition(f - i, i);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("onRestoreInstanceState dotsCount = ");
            sb.append(indicatorSavedState.mDotsCount);
            sb.append(" currentPosition = ");
            ChildHelper$$ExternalSyntheticOutline0.m(indicatorSavedState.mCurrentPosition, "COUIPageIndicator", sb);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        IndicatorSavedState indicatorSavedState = new IndicatorSavedState(super.onSaveInstanceState());
        indicatorSavedState.mDotsCount = 0;
        indicatorSavedState.mCurrentPosition = 0.0f;
        indicatorSavedState.mDotsCount = this.mModel.getDotsCount();
        indicatorSavedState.mCurrentPosition = this.mModel.getCurrentPosition();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("onSaveInstanceState dotsCount = ");
            sb.append(indicatorSavedState.mDotsCount);
            sb.append(" currentPosition = ");
            ChildHelper$$ExternalSyntheticOutline0.m(indicatorSavedState.mCurrentPosition, "COUIPageIndicator", sb);
        }
        return indicatorSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mDownTime = System.currentTimeMillis();
        } else if (actionMasked == 1 && System.currentTimeMillis() - this.mDownTime <= ViewConfiguration.getTapTimeout()) {
            this.mTouchPoint[0] = motionEvent.getX();
            this.mTouchPoint[1] = motionEvent.getY();
            callOnClick();
        }
        return true;
    }

    public final void setCurrentPosition(float f, int i) {
        PageIndicatorModel pageIndicatorModel = this.mModel;
        pageIndicatorModel.getClass();
        COUILog.d(DEBUG, "setCurrentPosition: position: " + i + " offset: " + f + " animate: false");
        pageIndicatorModel.setCurrentPositionInternal(f, i);
        invalidate();
    }

    @Deprecated
    public void setDotCornerRadius(int i) {
    }

    @Deprecated
    public void setDotSpacing(int i) {
    }

    @Deprecated
    public void setDotStrokeWidth(int i) {
    }

    public void setDotsCount(int i) {
        int dotsCount = i - getDotsCount();
        for (int i2 = 0; i2 < Math.abs(dotsCount); i2++) {
            PageIndicatorModel pageIndicatorModel = this.mModel;
            if (dotsCount > 0) {
                int dotsCount2 = pageIndicatorModel.getDotsCount();
                PageIndicatorDotModel pageIndicatorDotModel = new PageIndicatorDotModel();
                pageIndicatorDotModel.mRadius = 0.0f;
                pageIndicatorDotModel.mCenterX = 0.0f;
                pageIndicatorDotModel.mCenterY = 0.0f;
                pageIndicatorDotModel.mOffsetX = 0.0f;
                pageIndicatorDotModel.mBounds = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
                pageIndicatorDotModel.mId = dotsCount2;
                COUIPageIndicator cOUIPageIndicator = pageIndicatorModel.this$0;
                pageIndicatorDotModel.setFillColor(cOUIPageIndicator.mDotColor);
                pageIndicatorDotModel.setCenterX(cOUIPageIndicator.mNormalDotSize / 2.0f);
                pageIndicatorDotModel.setCenterY(cOUIPageIndicator.mNormalDotSize / 2.0f);
                pageIndicatorModel.mDots.add(pageIndicatorDotModel);
                pageIndicatorModel.mIndicatorCount = pageIndicatorModel.mDots.size();
                pageIndicatorModel.verifyMask(false);
                pageIndicatorModel.setCurrentPositionInternal(pageIndicatorModel.mCurrentOffset, pageIndicatorModel.mCurrentIndex);
                pageIndicatorModel.mViewHost.requestLayout();
                COUILog.d(DEBUG, "addDot: current index = " + pageIndicatorModel.mCurrentIndex + " mCurrentOffset = " + pageIndicatorModel.mCurrentOffset);
                pageIndicatorDotModel.dump();
            } else if (pageIndicatorModel.mDots.size() == 0) {
                COUILog.e("COUIPageIndicator", "The mDots has no data");
            } else {
                pageIndicatorModel.mDots.removeLast();
                int size = pageIndicatorModel.mDots.size();
                pageIndicatorModel.mIndicatorCount = size;
                int i3 = size - 1;
                if (pageIndicatorModel.mCurrentIndex + pageIndicatorModel.mCurrentOffset > i3) {
                    pageIndicatorModel.mCurrentIndex = i3;
                    pageIndicatorModel.mCurrentOffset = 0.0f;
                }
                pageIndicatorModel.verifyMask(true);
                pageIndicatorModel.setCurrentPositionInternal(pageIndicatorModel.mCurrentOffset, pageIndicatorModel.mCurrentIndex);
                pageIndicatorModel.mViewHost.requestLayout();
                COUILog.d(DEBUG, "removeDot: current index = " + pageIndicatorModel.mCurrentIndex + " currentOffset = " + pageIndicatorModel.mCurrentOffset + " count = " + pageIndicatorModel.mIndicatorCount);
            }
        }
    }

    public void setIndicatorDescriptionID(int i) throws Resources.NotFoundException {
        try {
            getResources().getQuantityString(this.mIndicatorDescriptionID, 1, 1, 1, 1);
            this.mIndicatorDescriptionID = i;
        } catch (Exception e) {
            COUILog.e("COUIPageIndicator", "setIndicatorDescriptionID indicatorDescriptionID error :" + e.getMessage());
        }
    }

    public void setIsClickable(boolean z) {
        this.mIsClickable = z;
    }

    public void setOnDotClickListener(OnIndicatorDotClickListener onIndicatorDotClickListener) {
        this.mOnDotClickListener = onIndicatorDotClickListener;
    }

    public void setPageIndicatorDotsColor(int i) {
        this.mDotColor = i;
        this.mDotPaint.setColor(i);
        invalidate();
    }

    public void setStartContentDescription(String str) {
        this.mStartContentDescription = str;
    }

    public void setTraceDotColor(int i) {
        this.mTraceColor = i;
        this.mTracePaint.setColor(i);
        invalidate();
    }

    public void setCurrentPosition(int i) {
        setCurrentPosition(0.0f, i);
    }

    public COUIPageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiPageIndicatorStyle);
    }

    public COUIPageIndicator(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R.style.Widget_COUI_COUIPageIndicator_Dark : R.style.Widget_COUI_COUIPageIndicator);
    }

    public COUIPageIndicator(Context context) {
        this(context, null);
    }
}
