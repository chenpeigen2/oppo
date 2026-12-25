package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.support.lockview.R$styleable;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SubCOUILockPatternView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AccessibilityManager mAccessibilityManagerService;
    public final COUIMoveEaseInterpolator mAlphaInterpolator;
    public long mAnimatingPeriodStart;
    public final int mCellColor;
    public final CellState[][] mCellStates;
    public final Context mContext;
    public final Path mCurrentPath;
    public final int mDefaultHeight;
    public final int mDefaultWidth;
    public boolean mEnableHapticFeedback;
    public int mErrorColor;
    public final PatternExploreByTouchHelper mExploreByTouchHelper;
    public final Interpolator mFastOutSlowInInterpolator;
    public final float mHitFactor;
    public float mInProgressX;
    public float mInProgressY;
    public boolean mInStealthMode;
    public final Drawable mInnerDrawable;
    public boolean mInputEnabled;
    public final Rect mInvalidate;
    public final boolean mIsLinearMotorVersion;
    public OnPatternListener mOnPatternListener;
    public float mOuterCircleMaxAlpha;
    public final Drawable mOuterDrawable;
    public final Paint mPaint;
    public float mPathAlpha;
    public final Paint mPathPaint;
    public final int mPathWidth;
    public final ArrayList mPattern;
    public COUILockPatternView.DisplayMode mPatternDisplayMode;
    public final boolean[][] mPatternDrawLookup;
    public boolean mPatternInProgress;
    public int mRegularColor;
    public float mSquareHeight;
    public float mSquareWidth;
    public int mSuccessColor;
    public final Rect mTmpInvalidateRect;
    public final COUIMoveEaseInterpolator mTranslateYInterpolator;
    public final AnonymousClass4 mWongAnimatorListener;
    public ValueAnimator mWrongAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnCellDrawListener {
        public /* synthetic */ SubCOUILockPatternView this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    ((SubCOUILockPatternView) this.this$0).mPathAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ArrayList arrayList = ((SubCOUILockPatternView) this.this$0).mPattern;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Cell cell = (Cell) obj;
                        SubCOUILockPatternView subCOUILockPatternView = (SubCOUILockPatternView) this.this$0;
                        CellState cellState = subCOUILockPatternView.mCellStates[cell.row][cell.column];
                        float f = subCOUILockPatternView.mPathAlpha;
                        cellState.innerCircleAlpha = f;
                        cellState.needDrawCircle = f <= 0.1f;
                    }
                    ((SubCOUILockPatternView) this.this$0).invalidate();
                    break;
                case 1:
                    for (int i2 = 0; i2 < 3; i2++) {
                        for (int i3 = 0; i3 < 3; i3++) {
                            CellState cellState2 = ((SubCOUILockPatternView) this.this$0).mCellStates[i2][i3];
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            cellState2.innerCircleAlpha = fFloatValue;
                            cellState2.needDrawCircle = fFloatValue <= 0.1f;
                        }
                    }
                    ((SubCOUILockPatternView) this.this$0).invalidate();
                    break;
                default:
                    ((CellState) this.this$0).innerCircleAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$4, reason: invalid class name */
    public final class AnonymousClass4 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass4(Object obj, int i) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    SubCOUILockPatternView subCOUILockPatternView = (SubCOUILockPatternView) this.this$0;
                    int i = SubCOUILockPatternView.$r8$clinit;
                    subCOUILockPatternView.resetPattern();
                    ValueAnimator valueAnimator = ((SubCOUILockPatternView) this.this$0).mWrongAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        break;
                    }
                    break;
                default:
                    ((CellState) this.this$0).lineAnimator = null;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$5, reason: invalid class name */
    public final class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ SubCOUILockPatternView this$0;
        public /* synthetic */ float val$startX;
        public /* synthetic */ float val$startY;
        public /* synthetic */ CellState val$state;
        public /* synthetic */ float val$targetX;
        public /* synthetic */ float val$targetY;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CellState cellState = this.val$state;
            float f = 1.0f - fFloatValue;
            cellState.lineEndX = (this.val$targetX * fFloatValue) + (this.val$startX * f);
            cellState.lineEndY = (fFloatValue * this.val$targetY) + (f * this.val$startY);
            this.this$0.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$7, reason: invalid class name */
    public final class AnonymousClass7 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SubCOUILockPatternView this$0;
        public /* synthetic */ CellState val$cellState;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.val$cellState.outerCircleScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.this$0.invalidate();
                    break;
                default:
                    this.val$cellState.outerCircleAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.this$0.invalidate();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Cell {
        public static final Cell[][] sCells;
        public int column;
        public int row;

        static {
            Cell[][] cellArr = (Cell[][]) Array.newInstance((Class<?>) Cell.class, 3, 3);
            for (int i = 0; i < 3; i++) {
                for (int i2 = 0; i2 < 3; i2++) {
                    Cell[] cellArr2 = cellArr[i];
                    Cell cell = new Cell();
                    if (i < 0 || i > 2) {
                        Path$$ExternalSyntheticBUOutline0.m("row must be in range 0-2");
                        return;
                    }
                    if (i2 < 0 || i2 > 2) {
                        Path$$ExternalSyntheticBUOutline0.m("column must be in range 0-2");
                        return;
                    }
                    cell.row = i;
                    cell.column = i2;
                    VarHandle.storeStoreFence();
                    cellArr2[i2] = cell;
                }
            }
            sCells = cellArr;
        }

        public int getColumn() {
            return this.column;
        }

        public int getRow() {
            return this.row;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(row=");
            sb.append(this.row);
            sb.append(",clmn=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.column, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CellState {
        public float alpha;
        public OnCellDrawListener cellDrawListener;
        public float innerCircleAlpha;
        public float innerCircleScale;
        public ValueAnimator lineAnimator;
        public float lineEndX;
        public float lineEndY;
        public boolean needDrawCircle;
        public float outerCircleAlpha;
        public float outerCircleScale;
        public float radius;
        public float translationX;
        public float translationY;

        public void setCellDrawListener(OnCellDrawListener onCellDrawListener) {
            this.cellDrawListener = onCellDrawListener;
        }

        public void setCellNumberAlpha(float f) {
            this.alpha = f;
            ((AnonymousClass1) this.cellDrawListener).this$0.invalidate();
        }

        public void setCellNumberTranslateX(int i) {
            this.translationX = i;
            ((AnonymousClass1) this.cellDrawListener).this$0.invalidate();
        }

        public void setCellNumberTranslateY(int i) {
            this.translationY = i;
            ((AnonymousClass1) this.cellDrawListener).this$0.invalidate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCellDrawListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPatternListener {
        void onPatternCellAdded(List list);

        void onPatternDetected(List list);

        void onPatternStart();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PatternExploreByTouchHelper extends ExploreByTouchHelper {
        public final SparseArray mItems;
        public final Rect mTempRect;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class VirtualViewContainer {
            public CharSequence description;
        }

        public PatternExploreByTouchHelper(SubCOUILockPatternView subCOUILockPatternView) throws Resources.NotFoundException {
            super(subCOUILockPatternView);
            this.mTempRect = new Rect();
            this.mItems = new SparseArray();
            for (int i = 1; i < 10; i++) {
                SparseArray sparseArray = this.mItems;
                String string = SubCOUILockPatternView.this.getResources().getString(R.string.lockscreen_access_pattern_cell_added_verbose, String.valueOf(i));
                VirtualViewContainer virtualViewContainer = new VirtualViewContainer();
                virtualViewContainer.description = string;
                sparseArray.put(i, virtualViewContainer);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            int columnHit;
            int i = SubCOUILockPatternView.$r8$clinit;
            SubCOUILockPatternView subCOUILockPatternView = SubCOUILockPatternView.this;
            int rowHit = subCOUILockPatternView.getRowHit(f2);
            if (rowHit < 0 || (columnHit = subCOUILockPatternView.getColumnHit(f)) < 0) {
                return Integer.MIN_VALUE;
            }
            boolean z = subCOUILockPatternView.mPatternDrawLookup[rowHit][columnHit];
            int i2 = (rowHit * 3) + columnHit + 1;
            if (z) {
                return i2;
            }
            return Integer.MIN_VALUE;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            if (SubCOUILockPatternView.this.mPatternInProgress) {
                for (int i = 1; i < 10; i++) {
                    list.add(Integer.valueOf(i));
                }
            }
        }

        public final boolean isClickable(int i) {
            if (i == Integer.MIN_VALUE || i == Integer.MAX_VALUE) {
                return false;
            }
            int i2 = i - 1;
            return !SubCOUILockPatternView.this.mPatternDrawLookup[i2 / 3][i2 % 3];
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            invalidateVirtualView(i);
            sendEventForVirtualView(i, 1);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            SubCOUILockPatternView subCOUILockPatternView = SubCOUILockPatternView.this;
            if (subCOUILockPatternView.mPatternInProgress) {
                return;
            }
            accessibilityEvent.setContentDescription(subCOUILockPatternView.getContext().getText(R.string.lockscreen_access_pattern_area));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            VirtualViewContainer virtualViewContainer = (VirtualViewContainer) this.mItems.get(i);
            if (virtualViewContainer != null) {
                accessibilityEvent.getText().add(virtualViewContainer.description);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            SubCOUILockPatternView subCOUILockPatternView = SubCOUILockPatternView.this;
            accessibilityNodeInfoCompat.setText(subCOUILockPatternView.getResources().getString(R.string.lockscreen_access_pattern_cell_added_verbose, String.valueOf(i)));
            accessibilityNodeInfoCompat.setContentDescription(subCOUILockPatternView.getResources().getString(R.string.lockscreen_access_pattern_cell_added_verbose, String.valueOf(i)));
            if (subCOUILockPatternView.mPatternInProgress) {
                accessibilityNodeInfoCompat.setFocusable(true);
                if (isClickable(i)) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                    accessibilityNodeInfoCompat.setClickable(isClickable(i));
                }
            }
            int i2 = i - 1;
            Rect rect = this.mTempRect;
            int i3 = i2 / 3;
            int i4 = SubCOUILockPatternView.$r8$clinit;
            float centerXForColumn = subCOUILockPatternView.getCenterXForColumn(i2 % 3);
            float centerYForRow = subCOUILockPatternView.getCenterYForRow(i3);
            float f = subCOUILockPatternView.mSquareHeight;
            float f2 = subCOUILockPatternView.mHitFactor;
            float f3 = f * f2 * 0.5f;
            float f4 = subCOUILockPatternView.mSquareWidth * f2 * 0.5f;
            rect.left = (int) (centerXForColumn - f4);
            rect.right = (int) (centerXForColumn + f4);
            rect.top = (int) (centerYForRow - f3);
            rect.bottom = (int) (centerYForRow + f3);
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int mDisplayMode;
        public boolean mInStealthMode;
        public boolean mInputEnabled;
        public String mSerializedPattern;
        public boolean mTactileFeedbackEnabled;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mSerializedPattern = parcel.readString();
                savedState.mDisplayMode = parcel.readInt();
                savedState.mInputEnabled = ((Boolean) parcel.readValue(null)).booleanValue();
                savedState.mInStealthMode = ((Boolean) parcel.readValue(null)).booleanValue();
                savedState.mTactileFeedbackEnabled = ((Boolean) parcel.readValue(null)).booleanValue();
                VarHandle.storeStoreFence();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public int getDisplayMode() {
            return this.mDisplayMode;
        }

        public String getSerializedPattern() {
            return this.mSerializedPattern;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mSerializedPattern);
            parcel.writeInt(this.mDisplayMode);
            parcel.writeValue(Boolean.valueOf(this.mInputEnabled));
            parcel.writeValue(Boolean.valueOf(this.mInStealthMode));
            parcel.writeValue(Boolean.valueOf(this.mTactileFeedbackEnabled));
        }
    }

    public SubCOUILockPatternView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mPathAlpha = 1.0f;
        Paint paint = new Paint();
        this.mPaint = paint;
        Paint paint2 = new Paint();
        this.mPathPaint = paint2;
        this.mPattern = new ArrayList(9);
        this.mPatternDrawLookup = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 3, 3);
        this.mInProgressX = -1.0f;
        this.mInProgressY = -1.0f;
        this.mPatternDisplayMode = COUILockPatternView.DisplayMode.Correct;
        this.mInputEnabled = true;
        this.mInStealthMode = false;
        this.mEnableHapticFeedback = true;
        this.mPatternInProgress = false;
        this.mHitFactor = 0.6f;
        this.mCurrentPath = new Path();
        this.mInvalidate = new Rect();
        this.mTmpInvalidateRect = new Rect();
        this.mAlphaInterpolator = new COUIMoveEaseInterpolator();
        this.mTranslateYInterpolator = new COUIMoveEaseInterpolator();
        this.mWongAnimatorListener = new AnonymousClass4(this, 0);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        this.mContext = context;
        setForceDarkAllowed(false);
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockPatternView, R.attr.couiLockPatternViewStyle, 0);
        this.mErrorColor = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.mSuccessColor = typedArrayObtainStyledAttributes.getColor(4, 0);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(2, this.mRegularColor));
        this.mOuterCircleMaxAlpha = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.mCellColor = context.getColor(R.color.sub_pattern_bg_color);
        this.mRegularColor = -1;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sub_lock_pattern_dot_line_width);
        this.mPathWidth = dimensionPixelSize;
        paint2.setStrokeWidth(dimensionPixelSize);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sub_lock_pattern_dot_size);
        paint.setAntiAlias(true);
        paint.setDither(true);
        getResources().getDimensionPixelSize(R.dimen.color_lock_pattern_view_max_translate_y);
        this.mCellStates = (CellState[][]) Array.newInstance((Class<?>) CellState.class, 3, 3);
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                CellState[][] cellStateArr = this.mCellStates;
                CellState[] cellStateArr2 = cellStateArr[i];
                CellState cellState = new CellState();
                cellState.lineEndX = Float.MIN_VALUE;
                cellState.lineEndY = Float.MIN_VALUE;
                cellStateArr2[i2] = cellState;
                CellState cellState2 = cellStateArr[i][i2];
                cellState2.radius = dimensionPixelSize2 / 2;
                cellState2.getClass();
                this.mCellStates[i][i2].alpha = Color.alpha(this.mRegularColor) / 255.0f;
                CellState cellState3 = this.mCellStates[i][i2];
                cellState3.innerCircleAlpha = 0.0f;
                cellState3.innerCircleScale = 1.0f;
                cellState3.outerCircleAlpha = 0.0f;
                cellState3.outerCircleScale = 1.0f;
                cellState3.needDrawCircle = true;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                cellState3.setCellDrawListener(anonymousClass1);
            }
        }
        this.mInnerDrawable = getResources().getDrawable(R.drawable.coui_lock_pattern_inner_circle);
        this.mOuterDrawable = getResources().getDrawable(R.drawable.coui_lock_pattern_outer_circle);
        this.mDefaultWidth = getResources().getDimensionPixelSize(R.dimen.coui_lock_pattern_view_width);
        this.mDefaultHeight = getResources().getDimensionPixelSize(R.dimen.coui_lock_pattern_view_height);
        this.mFastOutSlowInInterpolator = AnimationUtils.loadInterpolator(context, android.R.interpolator.fast_out_slow_in);
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, patternExploreByTouchHelper);
        this.mAccessibilityManagerService = (AccessibilityManager) this.mContext.getSystemService("accessibility");
        this.mIsLinearMotorVersion = VibrateUtils.isLinearMotorVersion();
    }

    private void setPatternInProgress(boolean z) {
        this.mPatternInProgress = z;
        this.mExploreByTouchHelper.invalidateRoot();
    }

    public final void addCellToPattern(Cell cell) {
        boolean[][] zArr = this.mPatternDrawLookup;
        int row = cell.getRow();
        int i = cell.row;
        int i2 = 1;
        zArr[row][cell.getColumn()] = true;
        this.mPattern.add(cell);
        if (!this.mInStealthMode) {
            CellState[] cellStateArr = this.mCellStates[i];
            int i3 = cell.column;
            CellState cellState = cellStateArr[i3];
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(460L);
            animatorSet.setInterpolator(new COUIInEaseInterpolator());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 7.0f);
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(0);
            anonymousClass7.this$0 = this;
            anonymousClass7.val$cellState = cellState;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(anonymousClass7);
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.5f, this.mOuterCircleMaxAlpha), Keyframe.ofFloat(1.0f, 0.0f)));
            AnonymousClass7 anonymousClass72 = new AnonymousClass7(i2);
            anonymousClass72.this$0 = this;
            anonymousClass72.val$cellState = cellState;
            VarHandle.storeStoreFence();
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(anonymousClass72);
            animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfPropertyValuesHolder);
            animatorSet.start();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(new COUIEaseInterpolator());
            valueAnimatorOfFloat2.setDuration(230L);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
            anonymousClass2.this$0 = cellState;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(anonymousClass2);
            valueAnimatorOfFloat2.start();
            float f = this.mInProgressX;
            float f2 = this.mInProgressY;
            float centerXForColumn = getCenterXForColumn(i3);
            float centerYForRow = getCenterYForRow(i);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$0 = this;
            anonymousClass5.val$state = cellState;
            anonymousClass5.val$startX = f;
            anonymousClass5.val$targetX = centerXForColumn;
            anonymousClass5.val$startY = f2;
            anonymousClass5.val$targetY = centerYForRow;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(anonymousClass5);
            valueAnimatorOfFloat3.addListener(new AnonymousClass4(cellState, i2));
            valueAnimatorOfFloat3.setInterpolator(this.mFastOutSlowInInterpolator);
            valueAnimatorOfFloat3.setDuration(100L);
            valueAnimatorOfFloat3.start();
            cellState.lineAnimator = valueAnimatorOfFloat3;
        }
        OnPatternListener onPatternListener = this.mOnPatternListener;
        if (onPatternListener != null) {
            onPatternListener.onPatternCellAdded(this.mPattern);
        }
        this.mExploreByTouchHelper.invalidateRoot();
    }

    public final void clearPattern() {
        ValueAnimator valueAnimator = this.mWrongAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            resetPattern();
        } else {
            this.mWrongAnimator.addListener(this.mWongAnimatorListener);
        }
    }

    public final void clearPatternDrawLookup() {
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.mPatternDrawLookup[i][i2] = false;
            }
        }
    }

    public final Cell detectAndAddHit(float f, float f2) {
        int columnHit;
        Cell cell;
        int rowHit = getRowHit(f2);
        Cell cell2 = null;
        if (rowHit >= 0 && (columnHit = getColumnHit(f)) >= 0 && !this.mPatternDrawLookup[rowHit][columnHit]) {
            Cell[][] cellArr = Cell.sCells;
            if (rowHit < 0 || rowHit > 2) {
                Path$$ExternalSyntheticBUOutline0.m("row must be in range 0-2");
                return null;
            }
            if (columnHit < 0 || columnHit > 2) {
                Path$$ExternalSyntheticBUOutline0.m("column must be in range 0-2");
                return null;
            }
            cell = Cell.sCells[rowHit][columnHit];
        } else {
            cell = null;
        }
        if (cell == null) {
            return null;
        }
        ArrayList arrayList = this.mPattern;
        if (!arrayList.isEmpty()) {
            Cell cell3 = (Cell) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 1);
            int i = cell.row;
            int i2 = cell3.row;
            int i3 = cell3.column;
            int i4 = i - i2;
            int i5 = cell.column - i3;
            if (Math.abs(i4) == 2 && Math.abs(i5) != 1) {
                i2 = (i4 > 0 ? 1 : -1) + cell3.row;
            }
            if (Math.abs(i5) == 2 && Math.abs(i4) != 1) {
                i3 += i5 > 0 ? 1 : -1;
            }
            if (i2 < 0 || i2 > 2) {
                Path$$ExternalSyntheticBUOutline0.m("row must be in range 0-2");
                return null;
            }
            if (i3 < 0 || i3 > 2) {
                Path$$ExternalSyntheticBUOutline0.m("column must be in range 0-2");
                return null;
            }
            cell2 = Cell.sCells[i2][i3];
        }
        if (cell2 != null && !this.mPatternDrawLookup[cell2.row][cell2.column]) {
            addCellToPattern(cell2);
        }
        addCellToPattern(cell);
        if (this.mEnableHapticFeedback) {
            if (this.mIsLinearMotorVersion) {
                performHapticFeedback(302);
                return cell;
            }
            performHapticFeedback(1);
        }
        return cell;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public CellState[][] getCellStates() {
        return this.mCellStates;
    }

    public final float getCenterXForColumn(int i) {
        float paddingLeft = getPaddingLeft();
        float f = this.mSquareWidth;
        return (f / 2.0f) + (i * f) + paddingLeft;
    }

    public final float getCenterYForRow(int i) {
        float paddingTop = getPaddingTop();
        float f = this.mSquareHeight;
        return (f / 2.0f) + (i * f) + paddingTop;
    }

    public final int getColumnHit(float f) {
        float f2 = this.mSquareWidth;
        float f3 = this.mHitFactor * f2;
        float fM = ChangeSize$$ExternalSyntheticOutline0.m(f2, f3, 2.0f, getPaddingLeft());
        for (int i = 0; i < 3; i++) {
            float f4 = (i * f2) + fM;
            if (f >= f4 && f <= f4 + f3) {
                return i;
            }
        }
        return -1;
    }

    public final int getCurrentColor() {
        COUILockPatternView.DisplayMode displayMode = this.mPatternDisplayMode;
        if (displayMode == COUILockPatternView.DisplayMode.Wrong || displayMode == COUILockPatternView.DisplayMode.FingerprintNoMatch) {
            return this.mErrorColor;
        }
        if (displayMode == COUILockPatternView.DisplayMode.Correct || displayMode == COUILockPatternView.DisplayMode.Animate || displayMode == COUILockPatternView.DisplayMode.FingerprintMatch) {
            return this.mSuccessColor;
        }
        if (this.mInStealthMode || this.mPatternInProgress) {
            return this.mRegularColor;
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m(this.mPatternDisplayMode, "unknown display mode ");
        return 0;
    }

    public AnimatorSet getEnterAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                CellState cellState = this.mCellStates[i][i2];
                cellState.setCellNumberAlpha(0.0f);
                cellState.setCellNumberTranslateY(37);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cellState, "cellNumberAlpha", 0.0f, 1.0f);
                long j = i * 16;
                objectAnimatorOfFloat.setStartDelay(j);
                objectAnimatorOfFloat.setDuration(400L);
                objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
                arrayList.add(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(cellState, "cellNumberTranslateY", 37, 0);
                objectAnimatorOfInt.setStartDelay(j);
                objectAnimatorOfInt.setDuration(400L);
                objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
                arrayList.add(objectAnimatorOfInt);
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Deprecated
    public Animator getFailAnimator() {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public final int getRowHit(float f) {
        float f2 = this.mSquareHeight;
        float f3 = this.mHitFactor * f2;
        float fM = ChangeSize$$ExternalSyntheticOutline0.m(f2, f3, 2.0f, getPaddingTop());
        for (int i = 0; i < 3; i++) {
            float f4 = (i * f2) + fM;
            if (f >= f4 && f <= f4 + f3) {
                return i;
            }
        }
        return -1;
    }

    @Deprecated
    public Animator getSuccessAnimator() {
        return ValueAnimator.ofInt(255, 0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mWrongAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mWrongAnimator.removeAllListeners();
            this.mWrongAnimator = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7) {
                motionEvent.setAction(2);
            } else if (action == 9) {
                motionEvent.setAction(0);
            } else if (action == 10) {
                motionEvent.setAction(1);
            }
            onTouchEvent(motionEvent);
            motionEvent.setAction(action);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            size = this.mDefaultWidth;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = this.mDefaultHeight;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws UnsupportedEncodingException {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        COUILockPatternView.DisplayMode displayMode = COUILockPatternView.DisplayMode.Correct;
        String serializedPattern = savedState.getSerializedPattern();
        int i = 0;
        ArrayList arrayList = null;
        byte[] bytes = null;
        if (serializedPattern != null) {
            ArrayList arrayList2 = new ArrayList();
            try {
                bytes = serializedPattern.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                Log.e("COUILockPatternUtils", "stringToPattern e:" + e.getMessage());
            }
            if (bytes != null) {
                for (byte b : bytes) {
                    byte b2 = (byte) (b - 49);
                    int i2 = b2 / 3;
                    int i3 = b2 % 3;
                    Cell[][] cellArr = Cell.sCells;
                    if (i2 < 0 || i2 > 2) {
                        Path$$ExternalSyntheticBUOutline0.m("row must be in range 0-2");
                        return;
                    } else {
                        if (i3 < 0 || i3 > 2) {
                            Path$$ExternalSyntheticBUOutline0.m("column must be in range 0-2");
                            return;
                        }
                        arrayList2.add(Cell.sCells[i2][i3]);
                    }
                }
            }
            arrayList = arrayList2;
        }
        this.mPattern.clear();
        this.mPattern.addAll(arrayList);
        clearPatternDrawLookup();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Cell cell = (Cell) obj;
            this.mPatternDrawLookup[cell.getRow()][cell.getColumn()] = true;
        }
        setDisplayMode(displayMode);
        this.mPatternDisplayMode = COUILockPatternView.DisplayMode.values()[savedState.getDisplayMode()];
        this.mInputEnabled = savedState.mInputEnabled;
        this.mInStealthMode = savedState.mInStealthMode;
        this.mEnableHapticFeedback = savedState.mTactileFeedbackEnabled;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        String strPatternToString = SubCOUILockPatternUtils.patternToString(this.mPattern);
        int iOrdinal = this.mPatternDisplayMode.ordinal();
        boolean z = this.mInputEnabled;
        boolean z2 = this.mInStealthMode;
        boolean z3 = this.mEnableHapticFeedback;
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.mSerializedPattern = strPatternToString;
        savedState.mDisplayMode = iOrdinal;
        savedState.mInputEnabled = z;
        savedState.mInStealthMode = z2;
        savedState.mTactileFeedbackEnabled = z3;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.mSquareWidth = ((i - getPaddingLeft()) - getPaddingRight()) / 3.0f;
        this.mSquareHeight = ((i2 - getPaddingTop()) - getPaddingBottom()) / 3.0f;
        this.mExploreByTouchHelper.invalidateRoot();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (this.mInputEnabled && isEnabled()) {
            int action = motionEvent.getAction();
            int i2 = R.string.lockscreen_access_pattern_start;
            if (action == 0) {
                ValueAnimator valueAnimator = this.mWrongAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.mWrongAnimator.end();
                }
                this.mPathAlpha = 1.0f;
                resetPattern();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Cell cellDetectAndAddHit = detectAndAddHit(x, y);
                if (cellDetectAndAddHit != null) {
                    setPatternInProgress(true);
                    this.mPatternDisplayMode = COUILockPatternView.DisplayMode.Correct;
                    announceForAccessibility(this.mContext.getString(R.string.lockscreen_access_pattern_start));
                    OnPatternListener onPatternListener = this.mOnPatternListener;
                    if (onPatternListener != null) {
                        onPatternListener.onPatternStart();
                    }
                } else if (this.mPatternInProgress) {
                    setPatternInProgress(false);
                    announceForAccessibility(this.mContext.getString(R.string.lockscreen_access_pattern_cleared));
                }
                if (cellDetectAndAddHit != null) {
                    float centerXForColumn = getCenterXForColumn(cellDetectAndAddHit.column);
                    float centerYForRow = getCenterYForRow(cellDetectAndAddHit.row);
                    float f = this.mSquareWidth / 2.0f;
                    float f2 = this.mSquareHeight / 2.0f;
                    invalidate((int) (centerXForColumn - f), (int) (centerYForRow - f2), (int) (centerXForColumn + f), (int) (centerYForRow + f2));
                }
                this.mInProgressX = x;
                this.mInProgressY = y;
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    float f3 = this.mPathWidth;
                    int historySize = motionEvent.getHistorySize();
                    this.mTmpInvalidateRect.setEmpty();
                    boolean z = false;
                    while (i < historySize + 1) {
                        float historicalX = i < historySize ? motionEvent.getHistoricalX(i) : motionEvent.getX();
                        float historicalY = i < historySize ? motionEvent.getHistoricalY(i) : motionEvent.getY();
                        Cell cellDetectAndAddHit2 = detectAndAddHit(historicalX, historicalY);
                        int size = this.mPattern.size();
                        if (cellDetectAndAddHit2 != null && size == 1) {
                            setPatternInProgress(true);
                            announceForAccessibility(this.mContext.getString(i2));
                            OnPatternListener onPatternListener2 = this.mOnPatternListener;
                            if (onPatternListener2 != null) {
                                onPatternListener2.onPatternStart();
                            }
                        }
                        float fAbs = Math.abs(historicalX - this.mInProgressX);
                        float fAbs2 = Math.abs(historicalY - this.mInProgressY);
                        if (fAbs > 0.0f || fAbs2 > 0.0f) {
                            z = true;
                        }
                        if (this.mPatternInProgress && size > 0) {
                            Cell cell = (Cell) this.mPattern.get(size - 1);
                            float centerXForColumn2 = getCenterXForColumn(cell.column);
                            float centerYForRow2 = getCenterYForRow(cell.row);
                            float fMin = Math.min(centerXForColumn2, historicalX) - f3;
                            float fMax = Math.max(centerXForColumn2, historicalX) + f3;
                            float fMin2 = Math.min(centerYForRow2, historicalY) - f3;
                            float fMax2 = Math.max(centerYForRow2, historicalY) + f3;
                            if (cellDetectAndAddHit2 != null) {
                                float f4 = this.mSquareWidth * 0.5f;
                                float f5 = this.mSquareHeight * 0.5f;
                                float centerXForColumn3 = getCenterXForColumn(cellDetectAndAddHit2.column);
                                float centerYForRow3 = getCenterYForRow(cellDetectAndAddHit2.row);
                                fMin = Math.min(centerXForColumn3 - f4, fMin);
                                fMax = Math.max(centerXForColumn3 + f4, fMax);
                                fMin2 = Math.min(centerYForRow3 - f5, fMin2);
                                fMax2 = Math.max(centerYForRow3 + f5, fMax2);
                            }
                            this.mTmpInvalidateRect.union(Math.round(fMin), Math.round(fMin2), Math.round(fMax), Math.round(fMax2));
                        }
                        i++;
                        i2 = R.string.lockscreen_access_pattern_start;
                    }
                    this.mInProgressX = motionEvent.getX();
                    this.mInProgressY = motionEvent.getY();
                    if (z) {
                        this.mInvalidate.union(this.mTmpInvalidateRect);
                        invalidate(this.mInvalidate);
                        this.mInvalidate.set(this.mTmpInvalidateRect);
                        return true;
                    }
                } else if (action == 3) {
                    if (this.mPatternInProgress) {
                        setPatternInProgress(false);
                        resetPattern();
                        announceForAccessibility(this.mContext.getString(R.string.lockscreen_access_pattern_cleared));
                        return true;
                    }
                }
            } else if (!this.mPattern.isEmpty()) {
                setPatternInProgress(false);
                for (int i3 = 0; i3 < 3; i3++) {
                    for (int i4 = 0; i4 < 3; i4++) {
                        CellState cellState = this.mCellStates[i3][i4];
                        ValueAnimator valueAnimator2 = cellState.lineAnimator;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                            cellState.lineEndX = Float.MIN_VALUE;
                            cellState.lineEndY = Float.MIN_VALUE;
                        }
                    }
                }
                announceForAccessibility(this.mContext.getString(R.string.lockscreen_access_pattern_detected));
                OnPatternListener onPatternListener3 = this.mOnPatternListener;
                if (onPatternListener3 != null) {
                    onPatternListener3.onPatternDetected(this.mPattern);
                }
                invalidate();
            }
            return true;
        }
        return false;
    }

    public final void resetPattern() {
        this.mPattern.clear();
        clearPatternDrawLookup();
        this.mPatternDisplayMode = COUILockPatternView.DisplayMode.Correct;
        invalidate();
    }

    public void setDisplayMode(COUILockPatternView.DisplayMode displayMode) {
        char c;
        String str;
        this.mPatternDisplayMode = displayMode;
        int i = 0;
        if (displayMode == COUILockPatternView.DisplayMode.Animate) {
            if (this.mPattern.size() == 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("you must have a pattern to animate if you want to set the display mode to animate");
                return;
            }
            this.mAnimatingPeriodStart = SystemClock.elapsedRealtime();
            Cell cell = (Cell) this.mPattern.get(0);
            this.mInProgressX = getCenterXForColumn(cell.getColumn());
            this.mInProgressY = getCenterYForRow(cell.getRow());
            clearPatternDrawLookup();
        }
        int i2 = 1;
        if (displayMode == COUILockPatternView.DisplayMode.Wrong) {
            if (this.mPattern.size() > 1 && this.mEnableHapticFeedback) {
                if (this.mIsLinearMotorVersion) {
                    performHapticFeedback(304, 3);
                } else {
                    performHapticFeedback(300, 3);
                }
            }
            c = 3;
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("pathAlpha", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.2f, 0.35f), Keyframe.ofFloat(0.4f, 1.0f), Keyframe.ofFloat(0.6f, 0.15f), Keyframe.ofFloat(0.8f, 0.5f), Keyframe.ofFloat(1.0f, 0.0f)));
            this.mWrongAnimator = valueAnimatorOfPropertyValuesHolder;
            str = "pathAlpha";
            valueAnimatorOfPropertyValuesHolder.setDuration(1000L);
            ValueAnimator valueAnimator = this.mWrongAnimator;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(anonymousClass2);
            this.mWrongAnimator.start();
        } else {
            c = 3;
            str = "pathAlpha";
        }
        if (displayMode == COUILockPatternView.DisplayMode.FingerprintNoMatch) {
            Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 1.0f);
            Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.2f, 0.35f);
            Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.4f, 1.0f);
            Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.6f, 0.15f);
            Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.8f, 0.5f);
            Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 0.0f);
            Keyframe[] keyframeArr = new Keyframe[6];
            keyframeArr[0] = keyframeOfFloat;
            keyframeArr[1] = keyframeOfFloat2;
            keyframeArr[2] = keyframeOfFloat3;
            keyframeArr[c] = keyframeOfFloat4;
            keyframeArr[4] = keyframeOfFloat5;
            keyframeArr[5] = keyframeOfFloat6;
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe(str, keyframeArr));
            valueAnimatorOfPropertyValuesHolder2.setDuration(1000L);
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfPropertyValuesHolder2.addUpdateListener(anonymousClass22);
            valueAnimatorOfPropertyValuesHolder2.start();
        }
        invalidate();
    }

    public void setErrorColor(int i) {
        this.mErrorColor = i;
    }

    public void setInStealthMode(boolean z) {
        this.mInStealthMode = z;
    }

    public void setLockPassword(boolean z) {
    }

    public void setOnPatternListener(OnPatternListener onPatternListener) {
        this.mOnPatternListener = onPatternListener;
    }

    public void setOuterCircleMaxAlpha(int i) {
        this.mOuterCircleMaxAlpha = i;
    }

    public void setPathColor(int i) {
        this.mPathPaint.setColor(i);
    }

    public void setRegularColor(int i) {
        this.mRegularColor = i;
    }

    public void setSuccessColor(int i) {
        this.mSuccessColor = i;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.mEnableHapticFeedback = z;
    }

    public SubCOUILockPatternView(Context context) {
        this(context, null);
    }
}
