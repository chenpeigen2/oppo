package com.android.systemui.screenshot.scroll;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.MathUtils;
import android.util.Range;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.systemui.res.R$styleable;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class CropView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActivePointerId;
    public final Paint mContainerBackgroundPaint;
    public RectF mCrop;
    public CropInteractionListener mCropInteractionListener;
    public final float mCropTouchMargin;
    public CropBoundary mCurrentDraggingBoundary;
    public float mEntranceInterpolation;
    public final AccessibilityHelper mExploreByTouchHelper;
    public int mExtraBottomPadding;
    public int mExtraTopPadding;
    public final Paint mHandlePaint;
    public int mImageWidth;
    public Range mMotionRange;
    public float mMovementStartValue;
    public final Paint mShadePaint;
    public float mStartingX;
    public float mStartingY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AccessibilityHelper extends ExploreByTouchHelper {
        public AccessibilityHelper() {
            super(CropView.this);
        }

        public static CropBoundary viewIdToBoundary(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? CropBoundary.NONE : CropBoundary.RIGHT : CropBoundary.LEFT : CropBoundary.BOTTOM : CropBoundary.TOP;
        }

        public final CharSequence getBoundaryContentDescription(CropBoundary cropBoundary) {
            int i;
            int iOrdinal = cropBoundary.ordinal();
            if (iOrdinal == 1) {
                i = R.string.screenshot_top_boundary_pct;
            } else if (iOrdinal == 2) {
                i = R.string.screenshot_bottom_boundary_pct;
            } else if (iOrdinal == 3) {
                i = R.string.screenshot_left_boundary_pct;
            } else {
                if (iOrdinal != 4) {
                    return "";
                }
                i = R.string.screenshot_right_boundary_pct;
            }
            CropView cropView = CropView.this;
            Resources resources = cropView.getResources();
            int i2 = CropView.$r8$clinit;
            return resources.getString(i, Integer.valueOf(Math.round(cropView.getBoundaryPosition(cropBoundary) * 100.0f)));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            CropView cropView = CropView.this;
            if (Math.abs(f2 - cropView.fractionToVerticalPixels(cropView.mCrop.top)) < cropView.mCropTouchMargin) {
                return 1;
            }
            if (Math.abs(f2 - cropView.fractionToVerticalPixels(cropView.mCrop.bottom)) < cropView.mCropTouchMargin) {
                return 2;
            }
            if (f2 <= cropView.fractionToVerticalPixels(cropView.mCrop.top) || f2 >= cropView.fractionToVerticalPixels(cropView.mCrop.bottom)) {
                return -1;
            }
            if (Math.abs(f - cropView.fractionToHorizontalPixels(cropView.mCrop.left)) < cropView.mCropTouchMargin) {
                return 3;
            }
            return Math.abs(f - ((float) cropView.fractionToHorizontalPixels(cropView.mCrop.right))) < cropView.mCropTouchMargin ? 4 : -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            list.add(1);
            list.add(3);
            list.add(4);
            list.add(2);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 4096 && i2 != 8192) {
                return false;
            }
            CropBoundary cropBoundaryViewIdToBoundary = viewIdToBoundary(i);
            CropView cropView = CropView.this;
            float fPixelDistanceToFraction = cropView.pixelDistanceToFraction(cropView.mCropTouchMargin, cropBoundaryViewIdToBoundary);
            if (i2 == 4096) {
                fPixelDistanceToFraction = -fPixelDistanceToFraction;
            }
            cropView.setBoundaryPosition(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary) + fPixelDistanceToFraction, cropBoundaryViewIdToBoundary);
            invalidateVirtualView(i);
            sendEventForVirtualView(i, 4);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(getBoundaryContentDescription(viewIdToBoundary(i)));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Rect rect;
            CropBoundary cropBoundaryViewIdToBoundary = viewIdToBoundary(i);
            accessibilityNodeInfoCompat.setContentDescription(getBoundaryContentDescription(cropBoundaryViewIdToBoundary));
            boolean zIsVertical = CropView.isVertical(cropBoundaryViewIdToBoundary);
            CropView cropView = CropView.this;
            if (zIsVertical) {
                float fFractionToVerticalPixels = cropView.fractionToVerticalPixels(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary));
                rect = new Rect(0, (int) (fFractionToVerticalPixels - cropView.mCropTouchMargin), cropView.getWidth(), (int) (fFractionToVerticalPixels + cropView.mCropTouchMargin));
                int i2 = rect.top;
                if (i2 < 0) {
                    rect.offset(0, -i2);
                }
            } else {
                float fFractionToHorizontalPixels = cropView.fractionToHorizontalPixels(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary));
                int i3 = (int) (fFractionToHorizontalPixels - cropView.mCropTouchMargin);
                float fFractionToVerticalPixels2 = cropView.fractionToVerticalPixels(cropView.mCrop.top);
                float f = cropView.mCropTouchMargin;
                rect = new Rect(i3, (int) (fFractionToVerticalPixels2 + f), (int) (fFractionToHorizontalPixels + f), (int) (cropView.fractionToVerticalPixels(cropView.mCrop.bottom) - cropView.mCropTouchMargin));
            }
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
            int[] iArr = new int[2];
            cropView.getLocationOnScreen(iArr);
            rect.offset(iArr[0], iArr[1]);
            accessibilityNodeInfoCompat.setBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            accessibilityNodeInfoCompat.addAction(4096);
            accessibilityNodeInfoCompat.addAction(8192);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CropBoundary {
        public static final /* synthetic */ CropBoundary[] $VALUES;
        public static final CropBoundary BOTTOM;
        public static final CropBoundary LEFT;
        public static final CropBoundary NONE;
        public static final CropBoundary RIGHT;
        public static final CropBoundary TOP;

        static {
            CropBoundary cropBoundary = new CropBoundary("NONE", 0);
            NONE = cropBoundary;
            CropBoundary cropBoundary2 = new CropBoundary("TOP", 1);
            TOP = cropBoundary2;
            CropBoundary cropBoundary3 = new CropBoundary("BOTTOM", 2);
            BOTTOM = cropBoundary3;
            CropBoundary cropBoundary4 = new CropBoundary("LEFT", 3);
            LEFT = cropBoundary4;
            CropBoundary cropBoundary5 = new CropBoundary("RIGHT", 4);
            RIGHT = cropBoundary5;
            $VALUES = new CropBoundary[]{cropBoundary, cropBoundary2, cropBoundary3, cropBoundary4, cropBoundary5};
        }

        public static CropBoundary valueOf(String str) {
            return (CropBoundary) Enum.valueOf(CropBoundary.class, str);
        }

        public static CropBoundary[] values() {
            return (CropBoundary[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CropInteractionListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public RectF mCrop;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.scroll.CropView$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mCrop = (RectF) parcel.readTypedObject(RectF.CREATOR);
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeTypedObject(this.mCrop, i);
        }
    }

    public CropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCrop = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.mCurrentDraggingBoundary = CropBoundary.NONE;
        this.mEntranceInterpolation = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CropView, 0, 0);
        Paint paint = new Paint();
        this.mShadePaint = paint;
        paint.setColor(ColorUtils.setAlphaComponent(typedArrayObtainStyledAttributes.getColor(4, 0), typedArrayObtainStyledAttributes.getInteger(3, 255)));
        Paint paint2 = new Paint();
        this.mContainerBackgroundPaint = paint2;
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        Paint paint3 = new Paint();
        this.mHandlePaint = paint3;
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(1, -16777216));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 20));
        typedArrayObtainStyledAttributes.recycle();
        this.mCropTouchMargin = getResources().getDisplayMetrics().density * 24.0f;
        AccessibilityHelper accessibilityHelper = new AccessibilityHelper();
        this.mExploreByTouchHelper = accessibilityHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityHelper);
    }

    private int getImageHeight() {
        return (getHeight() - this.mExtraTopPadding) - this.mExtraBottomPadding;
    }

    public static boolean isVertical(CropBoundary cropBoundary) {
        return cropBoundary == CropBoundary.TOP || cropBoundary == CropBoundary.BOTTOM;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.mExploreByTouchHelper.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final void drawHorizontalHandle(Canvas canvas, float f, boolean z) {
        float fFractionToVerticalPixels = fractionToVerticalPixels(f);
        canvas.drawLine(fractionToHorizontalPixels(this.mCrop.left), fFractionToVerticalPixels, fractionToHorizontalPixels(this.mCrop.right), fFractionToVerticalPixels, this.mHandlePaint);
        float f2 = getResources().getDisplayMetrics().density * 8.0f;
        float fFractionToHorizontalPixels = (fractionToHorizontalPixels(this.mCrop.right) + fractionToHorizontalPixels(this.mCrop.left)) / 2;
        canvas.drawArc(fFractionToHorizontalPixels - f2, fFractionToVerticalPixels - f2, fFractionToHorizontalPixels + f2, fFractionToVerticalPixels + f2, z ? 180.0f : 0.0f, 180.0f, true, this.mHandlePaint);
    }

    public final void drawShade(Canvas canvas, float f, float f2, float f3, float f4) {
        canvas.drawRect(fractionToHorizontalPixels(f), fractionToVerticalPixels(f2), fractionToHorizontalPixels(f3), fractionToVerticalPixels(f4), this.mShadePaint);
    }

    public final void drawVerticalHandle(Canvas canvas, float f, boolean z) {
        float fFractionToHorizontalPixels = fractionToHorizontalPixels(f);
        canvas.drawLine(fFractionToHorizontalPixels, fractionToVerticalPixels(this.mCrop.top), fFractionToHorizontalPixels, fractionToVerticalPixels(this.mCrop.bottom), this.mHandlePaint);
        float f2 = getResources().getDisplayMetrics().density * 8.0f;
        float f3 = fFractionToHorizontalPixels - f2;
        float fFractionToVerticalPixels = (fractionToVerticalPixels(getBoundaryPosition(CropBoundary.BOTTOM)) + fractionToVerticalPixels(getBoundaryPosition(CropBoundary.TOP))) / 2;
        canvas.drawArc(f3, fFractionToVerticalPixels - f2, fFractionToHorizontalPixels + f2, fFractionToVerticalPixels + f2, z ? 90.0f : 270.0f, 180.0f, true, this.mHandlePaint);
    }

    public final int fractionToHorizontalPixels(float f) {
        int width = getWidth();
        return (int) ((f * this.mImageWidth) + ((width - r1) / 2));
    }

    public final int fractionToVerticalPixels(float f) {
        return (int) ((f * getImageHeight()) + this.mExtraTopPadding);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Range getAllowedValues(com.android.systemui.screenshot.scroll.CropView.CropBoundary r4) {
        /*
            r3 = this;
            int r4 = r4.ordinal()
            r0 = 1
            r1 = 0
            if (r4 == r0) goto L41
            r0 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r4 == r0) goto L34
            r0 = 3
            if (r4 == r0) goto L26
            r0 = 4
            if (r4 == r0) goto L16
            r4 = r1
            r1 = r2
            goto L4e
        L16:
            android.graphics.RectF r4 = r3.mCrop
            float r4 = r4.left
            float r0 = r3.mCropTouchMargin
            com.android.systemui.screenshot.scroll.CropView$CropBoundary r1 = com.android.systemui.screenshot.scroll.CropView.CropBoundary.LEFT
            float r3 = r3.pixelDistanceToFraction(r0, r1)
        L22:
            float r1 = r3 + r4
            r4 = r2
            goto L4e
        L26:
            android.graphics.RectF r4 = r3.mCrop
            float r4 = r4.right
            float r0 = r3.mCropTouchMargin
            com.android.systemui.screenshot.scroll.CropView$CropBoundary r2 = com.android.systemui.screenshot.scroll.CropView.CropBoundary.RIGHT
            float r3 = r3.pixelDistanceToFraction(r0, r2)
        L32:
            float r4 = r4 - r3
            goto L4e
        L34:
            android.graphics.RectF r4 = r3.mCrop
            float r4 = r4.top
            float r0 = r3.mCropTouchMargin
            com.android.systemui.screenshot.scroll.CropView$CropBoundary r1 = com.android.systemui.screenshot.scroll.CropView.CropBoundary.TOP
            float r3 = r3.pixelDistanceToFraction(r0, r1)
            goto L22
        L41:
            android.graphics.RectF r4 = r3.mCrop
            float r4 = r4.bottom
            float r0 = r3.mCropTouchMargin
            com.android.systemui.screenshot.scroll.CropView$CropBoundary r2 = com.android.systemui.screenshot.scroll.CropView.CropBoundary.BOTTOM
            float r3 = r3.pixelDistanceToFraction(r0, r2)
            goto L32
        L4e:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 < 0) goto L66
            java.lang.String r3 = ", "
            java.lang.String r0 = "]"
            java.lang.String r2 = "getAllowedValues computed an invalid range ["
            java.lang.String r3 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r2, r1, r3, r4, r0)
            java.lang.String r0 = "CropView"
            android.util.Log.wtf(r0, r3)
            float r1 = java.lang.Math.min(r1, r4)
            r4 = r1
        L66:
            android.util.Range r3 = new android.util.Range
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r3.<init>(r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.scroll.CropView.getAllowedValues(com.android.systemui.screenshot.scroll.CropView$CropBoundary):android.util.Range");
    }

    public final float getBoundaryPosition(CropBoundary cropBoundary) {
        int iOrdinal = cropBoundary.ordinal();
        if (iOrdinal == 1) {
            return this.mCrop.top;
        }
        if (iOrdinal == 2) {
            return this.mCrop.bottom;
        }
        if (iOrdinal == 3) {
            return this.mCrop.left;
        }
        if (iOrdinal != 4) {
            return 0.0f;
        }
        return this.mCrop.right;
    }

    public final Rect getCropBoundaries(int i, int i2) {
        RectF rectF = this.mCrop;
        float f = i;
        float f2 = i2;
        return new Rect((int) (rectF.left * f), (int) (rectF.top * f2), (int) (rectF.right * f), (int) (rectF.bottom * f2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fLerp = MathUtils.lerp(this.mCrop.top, 0.0f, this.mEntranceInterpolation);
        float fLerp2 = MathUtils.lerp(this.mCrop.bottom, 1.0f, this.mEntranceInterpolation);
        drawShade(canvas, 0.0f, fLerp, 1.0f, this.mCrop.top);
        drawShade(canvas, 0.0f, this.mCrop.bottom, 1.0f, fLerp2);
        RectF rectF = this.mCrop;
        drawShade(canvas, 0.0f, rectF.top, rectF.left, rectF.bottom);
        RectF rectF2 = this.mCrop;
        drawShade(canvas, rectF2.right, rectF2.top, 1.0f, rectF2.bottom);
        canvas.drawRect(fractionToHorizontalPixels(0.0f), fractionToVerticalPixels(0.0f), fractionToHorizontalPixels(1.0f), fractionToVerticalPixels(fLerp), this.mContainerBackgroundPaint);
        canvas.drawRect(fractionToHorizontalPixels(0.0f), fractionToVerticalPixels(fLerp2), fractionToHorizontalPixels(1.0f), fractionToVerticalPixels(1.0f), this.mContainerBackgroundPaint);
        this.mHandlePaint.setAlpha((int) (this.mEntranceInterpolation * 255.0f));
        drawHorizontalHandle(canvas, this.mCrop.top, true);
        drawHorizontalHandle(canvas, this.mCrop.bottom, false);
        drawVerticalHandle(canvas, this.mCrop.left, true);
        drawVerticalHandle(canvas, this.mCrop.right, false);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        this.mExploreByTouchHelper.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Log.d("CropView", "onRestoreInstanceState");
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        Log.d("CropView", "restoring mCrop=" + savedState.mCrop + " (was " + this.mCrop + ")");
        this.mCrop = savedState.mCrop;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Log.d("CropView", "onSaveInstanceState");
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mCrop = this.mCrop;
        Log.d("CropView", "saving mCrop=" + this.mCrop);
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.scroll.CropView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float pixelDistanceToFraction(float f, CropBoundary cropBoundary) {
        return f / (isVertical(cropBoundary) ? getImageHeight() : this.mImageWidth);
    }

    public final void setBoundaryPosition(float f, CropBoundary cropBoundary) {
        Log.i("CropView", "setBoundaryPosition: " + cropBoundary + ", position=" + f);
        float fFloatValue = ((Float) getAllowedValues(cropBoundary).clamp(Float.valueOf(f))).floatValue();
        int iOrdinal = cropBoundary.ordinal();
        if (iOrdinal == 0) {
            Log.w("CropView", "No boundary selected");
        } else if (iOrdinal == 1) {
            this.mCrop.top = fFloatValue;
        } else if (iOrdinal == 2) {
            this.mCrop.bottom = fFloatValue;
        } else if (iOrdinal == 3) {
            this.mCrop.left = fFloatValue;
        } else if (iOrdinal == 4) {
            this.mCrop.right = fFloatValue;
        }
        Log.i("CropView", "Updated mCrop: " + this.mCrop);
        invalidate();
    }

    public void setCropInteractionListener(CropInteractionListener cropInteractionListener) {
        this.mCropInteractionListener = cropInteractionListener;
    }

    public void setImageWidth(int i) {
        this.mImageWidth = i;
        invalidate();
    }

    public final void updateListener(float f, int i) {
        if (this.mCropInteractionListener == null || !isVertical(this.mCurrentDraggingBoundary)) {
            return;
        }
        float boundaryPosition = getBoundaryPosition(this.mCurrentDraggingBoundary);
        if (i == 0) {
            CropInteractionListener cropInteractionListener = this.mCropInteractionListener;
            CropBoundary cropBoundary = this.mCurrentDraggingBoundary;
            int iFractionToVerticalPixels = fractionToVerticalPixels(boundaryPosition);
            RectF rectF = this.mCrop;
            ((MagnifierView) cropInteractionListener).onCropDragStarted(cropBoundary, boundaryPosition, iFractionToVerticalPixels, (rectF.left + rectF.right) / 2.0f, f);
            return;
        }
        if (i == 1) {
            ((MagnifierView) this.mCropInteractionListener).onCropDragComplete();
        } else {
            if (i != 2) {
                return;
            }
            CropInteractionListener cropInteractionListener2 = this.mCropInteractionListener;
            int iFractionToVerticalPixels2 = fractionToVerticalPixels(boundaryPosition);
            float f2 = this.mCrop.left;
            ((MagnifierView) cropInteractionListener2).onCropDragMoved(boundaryPosition, f, iFractionToVerticalPixels2);
        }
    }

    public CropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
