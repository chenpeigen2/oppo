package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.systemui.R;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.support.lockview.R$styleable;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SubCOUINumericKeyboard extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AccessibilityManager mAccessibilityManagerService;
    public final COUIMoveEaseInterpolator mAlphaInterpolator;
    public Paint mBackgroundPaint;
    public final Drawable mBlurCircle;
    public int mCellHeight;
    public int mCellWidth;
    public float mCircleMaxAlpha;
    public int mCircleRadius;
    public final Context mContext;
    public final int mDefaultHeight;
    public final int mDefaultWidth;
    public final SideStyle mDeleteStyle;
    public boolean mDownState;
    public float mDrawableAlpha;
    public int mDrawableTranslateX;
    public int mDrawableTranslateY;
    public boolean mEnableHapticFeedback;
    public final PatternExploreByTouchHelper mExploreByTouchHelper;
    public AnimatorSet mFadeAnimator;
    public final SideStyle mFinishStyle;
    public int mIndex;
    public final boolean mIsLinearMotorVersion;
    public final Drawable mKeyboardDelete;
    public int mKeyboardLineColor;
    public int mKeyboardNumberTextColor;
    public final float mKeyboardNumberTextSize;
    public final int[] mKeyboardNumbers;
    public SideStyle mLeftStyle;
    public final Paint mLinePaint;
    public float mNormalAlpha;
    public final Drawable mNormalCircle;
    public float mNormalScale;
    public boolean mNumBackgroundColorInitialized;
    public Paint.FontMetricsInt mNumberTextFontMetrics;
    public final TextPaint mNumberTextPaint;
    public COUINumericKeyboard.OnClickItemListener mOnClickItemListener;
    public Paint mPaint;
    public int mPreVariation;
    public int mPressedColor;
    public SideStyle mRightStyle;
    public AnimatorSet mShowAnimator;
    public final AnonymousClass1 mShowAnimatorListener;
    public final int mStyle;
    public float mTextAlpha;
    public int mTextTranslateX;
    public int mTextTranslateY;
    public Cell mTouchCell;
    public final COUIMoveEaseInterpolator mTranslateYInterpolator;
    public Paint.FontMetricsInt mWordTextFontMetrics;
    public final TextPaint mWordTextPaint;
    public final Cell[][] sCells;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Cell {
        public float cellNumberAlpha;
        public String cellNumberStr;
        public int cellNumberTranslateX;
        public int cellNumberTranslateY;
        public int column;
        public int row;
        public /* synthetic */ SubCOUINumericKeyboard this$0;

        public int getColumn() {
            return this.column;
        }

        public int getRow() {
            return this.row;
        }

        public void setCellNumberAlpha(float f) {
            this.cellNumberAlpha = f;
            this.this$0.invalidate();
        }

        public void setCellNumberTranslateX(int i) {
            this.cellNumberTranslateX = i;
            this.this$0.invalidate();
        }

        public void setCellNumberTranslateY(int i) {
            this.cellNumberTranslateY = i;
            this.this$0.invalidate();
        }

        public final String toString() {
            return "row " + this.row + "column " + this.column;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemTouchListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTouchTextListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTouchUpListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PatternExploreByTouchHelper extends ExploreByTouchHelper {
        public final Rect mTempRect;

        public PatternExploreByTouchHelper(SubCOUINumericKeyboard subCOUINumericKeyboard) {
            super(subCOUINumericKeyboard);
            this.mTempRect = new Rect();
        }

        public int getItemCounts() {
            return 12;
        }

        public final CharSequence getItemDescription(int i) {
            SubCOUINumericKeyboard subCOUINumericKeyboard = SubCOUINumericKeyboard.this;
            if (i == 9 && !SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mLeftStyle)) {
                return subCOUINumericKeyboard.mLeftStyle.mDescription;
            }
            if (i == 11 && !SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mRightStyle)) {
                return subCOUINumericKeyboard.mRightStyle.mDescription;
            }
            if (i == -1) {
                return PatternExploreByTouchHelper.class.getSimpleName();
            }
            return SurfaceContainer$$ExternalSyntheticOutline0.m(subCOUINumericKeyboard.mKeyboardNumbers[i], "", new StringBuilder());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            int i = SubCOUINumericKeyboard.$r8$clinit;
            SubCOUINumericKeyboard subCOUINumericKeyboard = SubCOUINumericKeyboard.this;
            Cell cellCheckForNewHit = subCOUINumericKeyboard.checkForNewHit(f, f2);
            if (cellCheckForNewHit != null) {
                int row = (cellCheckForNewHit.getRow() * 3) + cellCheckForNewHit.getColumn();
                if (row == 9 && SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mLeftStyle)) {
                    row = -1;
                }
                if (row != 11 || !SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mRightStyle)) {
                    return row;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            for (int i = 0; i < getItemCounts(); i++) {
                SubCOUINumericKeyboard subCOUINumericKeyboard = SubCOUINumericKeyboard.this;
                if (i == 9 && SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mLeftStyle)) {
                    list.add(-1);
                } else if (i == 11 && SubCOUINumericKeyboard.isEmptyStyle(subCOUINumericKeyboard.mRightStyle)) {
                    list.add(-1);
                } else {
                    list.add(Integer.valueOf(i));
                }
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            invalidateVirtualView(i);
            SubCOUINumericKeyboard subCOUINumericKeyboard = SubCOUINumericKeyboard.this;
            if (subCOUINumericKeyboard.isEnabled()) {
                int i3 = SubCOUINumericKeyboard.$r8$clinit;
                subCOUINumericKeyboard.callback(i);
                subCOUINumericKeyboard.announceForAccessibility(getItemDescription(i));
            }
            sendEventForVirtualView(i, 1);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int centerXForColumn;
            int centerYForRow;
            accessibilityNodeInfoCompat.setContentDescription(getItemDescription(i));
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            accessibilityNodeInfoCompat.setClickable(true);
            Rect rect = this.mTempRect;
            SubCOUINumericKeyboard subCOUINumericKeyboard = SubCOUINumericKeyboard.this;
            if (i != -1) {
                Cell cellOf = subCOUINumericKeyboard.of(i / 3, i % 3);
                centerXForColumn = (int) subCOUINumericKeyboard.getCenterXForColumn(cellOf.column);
                centerYForRow = (int) subCOUINumericKeyboard.getCenterYForRow(cellOf.row);
            } else {
                centerXForColumn = 0;
                centerYForRow = 0;
            }
            int i2 = subCOUINumericKeyboard.mCircleRadius;
            rect.left = centerXForColumn - i2;
            rect.right = centerXForColumn + i2;
            rect.top = centerYForRow - i2;
            rect.bottom = centerYForRow + i2;
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SideStyle {
        public String mDescription;
        public Drawable mDrawable;
        public String mText;
        public int mTextColor;
        public float mTextSize;
        public int mType;
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard$1] */
    public SubCOUINumericKeyboard(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int color;
        super(context, attributeSet, i);
        this.mPaint = null;
        this.mTouchCell = null;
        int i2 = -1;
        this.mIndex = -1;
        this.mEnableHapticFeedback = true;
        this.mDownState = false;
        int i3 = 3;
        this.sCells = (Cell[][]) Array.newInstance((Class<?>) Cell.class, 4, 3);
        this.mKeyboardDelete = null;
        this.mKeyboardNumbers = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, -1, 0, -1};
        this.mNumberTextPaint = new TextPaint();
        this.mNumberTextFontMetrics = null;
        this.mWordTextFontMetrics = null;
        this.mLinePaint = new Paint();
        this.mKeyboardNumberTextSize = -1.0f;
        this.mKeyboardNumberTextColor = -1;
        this.mKeyboardLineColor = -1;
        this.mWordTextPaint = new TextPaint();
        this.mNormalAlpha = 0.12f;
        this.mShowAnimatorListener = new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SubCOUINumericKeyboard.this.mFadeAnimator.start();
            }
        };
        this.mDrawableAlpha = 1.0f;
        this.mTextAlpha = 1.0f;
        this.mAlphaInterpolator = new COUIMoveEaseInterpolator();
        this.mTranslateYInterpolator = new COUIMoveEaseInterpolator();
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        this.mContext = context;
        int[] iArr = R$styleable.COUINumericKeyboard;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        this.mPressedColor = typedArrayObtainStyledAttributes.getColor(8, 0);
        Resources resources = context.getResources();
        this.mDefaultWidth = resources.getDimensionPixelSize(R.dimen.coui_numeric_keyboard_view_width);
        this.mDefaultHeight = resources.getDimensionPixelSize(R.dimen.coui_numeric_keyboard_view_height);
        this.mKeyboardNumberTextSize = getTextSize(typedArrayObtainStyledAttributes, resources);
        try {
            resources.getDimensionPixelSize(R.dimen.coui_numeric_keyboard_max_translate_y);
        } catch (Resources.NotFoundException e) {
            Log.e("SubCOUINumericKeyboard", "coui_numeric_keyboard_max_translate_y Resources NotFoundException " + e);
        } catch (Exception e2) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("coui_numeric_keyboard_max_translate_y Exception ", "SubCOUINumericKeyboard", e2);
        }
        if (this.mStyle == 2132019625) {
            color = typedArrayObtainStyledAttributes.getColor(10, 0);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = this.mContext.obtainStyledAttributes(R.style.LauncherNumericKeyboardStyle, iArr);
            try {
                color = typedArrayObtainStyledAttributes2.getColor(10, 0);
            } finally {
                typedArrayObtainStyledAttributes2.recycle();
            }
        }
        this.mKeyboardNumberTextColor = color;
        this.mKeyboardLineColor = typedArrayObtainStyledAttributes.getColor(6, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(17, 0);
        this.mCircleMaxAlpha = 0.5f;
        typedArrayObtainStyledAttributes.recycle();
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, patternExploreByTouchHelper);
        setImportantForAccessibility(1);
        patternExploreByTouchHelper.invalidateRoot();
        String[] stringArray = context.getResources().getStringArray(R.array.coui_number_keyboard_letters);
        this.mKeyboardDelete = context.getDrawable(getDeleteIcon());
        Drawable drawable = context.getDrawable(R.drawable.coui_number_keyboard_normal_circle);
        this.mNormalCircle = drawable;
        Drawable drawable2 = context.getDrawable(R.drawable.coui_number_keyboard_blur_circle);
        this.mBlurCircle = drawable2;
        drawable.setTint(this.mPressedColor);
        drawable2.setTint(this.mPressedColor);
        this.mIsLinearMotorVersion = VibrateUtils.isLinearMotorVersion();
        int i4 = 0;
        while (i4 < 4) {
            int i5 = 0;
            while (i5 < i3) {
                Cell[] cellArr = this.sCells[i4];
                Cell cell = new Cell();
                cell.this$0 = this;
                cell.cellNumberStr = "";
                cell.cellNumberAlpha = 1.0f;
                checkRange(i4, i5);
                cell.row = i4;
                cell.column = i5;
                VarHandle.storeStoreFence();
                cellArr[i5] = cell;
                Cell cell2 = this.sCells[i4][i5];
                int i6 = (i4 * 3) + i5;
                String str = stringArray[i6];
                cell2.getClass();
                int i7 = this.mKeyboardNumbers[i6];
                if (i7 > i2) {
                    this.sCells[i4][i5].cellNumberStr = String.format(Locale.getDefault(), "%d", Integer.valueOf(i7));
                }
                i5++;
                i2 = -1;
                i3 = 3;
            }
            i4++;
            i2 = -1;
            i3 = 3;
        }
        String string = getResources().getString(R.string.qs_personality_dialog_negative);
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.coui_number_keyboard_finish_text_size);
        SideStyle sideStyle = new SideStyle();
        sideStyle.mDrawable = null;
        sideStyle.mText = string;
        sideStyle.mTextColor = color2;
        sideStyle.mTextSize = dimensionPixelSize;
        sideStyle.mDescription = string;
        sideStyle.mType = 2;
        this.mFinishStyle = sideStyle;
        this.mKeyboardDelete.setTint(this.mKeyboardNumberTextColor);
        Drawable drawable3 = this.mKeyboardDelete;
        String string2 = getResources().getString(R.string.coui_number_keyboard_delete);
        SideStyle sideStyle2 = new SideStyle();
        sideStyle2.mDrawable = drawable3;
        sideStyle2.mText = null;
        sideStyle2.mTextColor = 0;
        sideStyle2.mTextSize = 0.0f;
        sideStyle2.mDescription = string2;
        sideStyle2.mType = 1;
        this.mDeleteStyle = sideStyle2;
        this.mAccessibilityManagerService = (AccessibilityManager) context.getSystemService("accessibility");
        initPaint();
        initAnimator();
    }

    public static void checkRange(int i, int i2) {
        if (i < 0 || i > 3) {
            Path$$ExternalSyntheticBUOutline0.m("row must be in range 0-3");
        } else if (i2 < 0 || i2 > 2) {
            Path$$ExternalSyntheticBUOutline0.m("column must be in range 0-2");
        }
    }

    private int[] getDeleteCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 1) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 1) {
            return null;
        }
        return new int[]{2, 3};
    }

    private int[] getFinishCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 2) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 2) {
            return null;
        }
        return new int[]{2, 3};
    }

    private int[] getStatusAndVariation() {
        int i = Settings.System.getInt(this.mContext.getContentResolver(), "font_variation_settings", COUINumericKeyboard.FONT_VARIATION_DEFAULT);
        return new int[]{(61440 & i) >> 12, i & 4095};
    }

    public static boolean isEmptyStyle(SideStyle sideStyle) {
        if (sideStyle != null) {
            return sideStyle.mDrawable == null && TextUtils.isEmpty(sideStyle.mText);
        }
        return true;
    }

    private void setBlurAlpha(float f) {
        invalidate();
    }

    private void setBlurScale(float f) {
        invalidate();
    }

    private void setNormalAlpha(float f) {
        this.mNormalAlpha = f;
        invalidate();
    }

    private void setNormalScale(float f) {
        this.mNormalScale = f;
        invalidate();
    }

    public final void callback(int i) {
        COUINumericKeyboard.OnClickItemListener onClickItemListener = this.mOnClickItemListener;
        if (onClickItemListener != null) {
            if (i >= 0 && i <= 8) {
                onClickItemListener.onClickNumber(i + 1);
            }
            if (i == 10) {
                this.mOnClickItemListener.onClickNumber(0);
            }
            if (i == 9) {
                this.mOnClickItemListener.onClickLeft();
            }
            if (i == 11) {
                this.mOnClickItemListener.onClickRight();
            }
        }
    }

    public final Cell checkForNewHit(float f, float f2) {
        int columnHit;
        int rowHit = getRowHit(f2);
        if (rowHit >= 0 && (columnHit = getColumnHit(f)) >= 0) {
            return of(rowHit, columnHit);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public final void drawSide(SideStyle sideStyle, Canvas canvas, float f, float f2) {
        if (isEmptyStyle(sideStyle)) {
            return;
        }
        Drawable drawable = sideStyle.mDrawable;
        String string = sideStyle.mText;
        if (drawable != null) {
            int intrinsicWidth = (int) (f - (drawable.getIntrinsicWidth() / 2));
            int intrinsicWidth2 = sideStyle.mDrawable.getIntrinsicWidth() + intrinsicWidth;
            int intrinsicHeight = (int) (f2 - (sideStyle.mDrawable.getIntrinsicHeight() / 2));
            int intrinsicHeight2 = sideStyle.mDrawable.getIntrinsicHeight() + intrinsicHeight;
            Drawable drawable2 = sideStyle.mDrawable;
            int i = this.mDrawableTranslateX;
            int i2 = this.mDrawableTranslateY;
            drawable2.setBounds(intrinsicWidth + i, intrinsicHeight + i2, intrinsicWidth2 + i, intrinsicHeight2 + i2);
            sideStyle.mDrawable.setAlpha((int) (this.mDrawableAlpha * 255.0f));
            sideStyle.mDrawable.draw(canvas);
            return;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.mWordTextPaint.setTextSize(sideStyle.mTextSize);
        this.mWordTextPaint.setColor(sideStyle.mTextColor);
        this.mWordTextPaint.setAlpha((int) (this.mTextAlpha * 255.0f));
        float fMeasureText = this.mWordTextPaint.measureText(string);
        this.mWordTextFontMetrics = this.mWordTextPaint.getFontMetricsInt();
        float f3 = f - (fMeasureText / 2.0f);
        if (102.0f < fMeasureText) {
            string = TextUtils.ellipsize(string, this.mWordTextPaint, 102.0f, TextUtils.TruncateAt.END).toString();
            f3 = f - 51.0f;
        }
        Paint.FontMetricsInt fontMetricsInt = this.mWordTextFontMetrics;
        canvas.drawText(string, f3 + this.mTextTranslateX, (f2 - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2)) + this.mTextTranslateY, this.mWordTextPaint);
    }

    public final float getCenterXForColumn(int i) {
        return (this.mCellWidth / 2.0f) + getPaddingLeft() + (r3 * i);
    }

    public final float getCenterYForRow(int i) {
        return (this.mCellHeight / 2.0f) + getPaddingTop() + (r3 * i) + 0;
    }

    public final int getColumnHit(float f) {
        for (int i = 0; i < 3; i++) {
            int centerXForColumn = (int) getCenterXForColumn(i);
            int i2 = this.mCellWidth;
            int i3 = centerXForColumn - (i2 / 2);
            int i4 = (i2 / 2) + centerXForColumn;
            if (i3 <= f && f <= i4) {
                return i;
            }
        }
        return -1;
    }

    public int getDeleteIcon() {
        return R.drawable.coui_number_keyboard_delete;
    }

    public AnimatorSet getEnterAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                Cell cellOf = of(i, i2);
                int i3 = (i * 3) + i2;
                if (i3 == 9) {
                    initSideAnim(this.mLeftStyle, arrayList, false);
                } else if (i3 == 11) {
                    initSideAnim(this.mRightStyle, arrayList, false);
                } else {
                    initCellAnim(cellOf, arrayList, i, false);
                }
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public AnimatorSet getExitAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                Cell cellOf = of(i, i2);
                int i3 = (i * 3) + i2;
                if (i3 == 9) {
                    initSideAnim(this.mLeftStyle, arrayList, true);
                } else if (i3 == 11) {
                    initSideAnim(this.mRightStyle, arrayList, true);
                } else {
                    initCellAnim(cellOf, arrayList, i, true);
                }
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public int getNumBackground(Context context) {
        return 0;
    }

    public final int getRowHit(float f) {
        for (int i = 0; i < 4; i++) {
            int centerYForRow = (int) getCenterYForRow(i);
            int i2 = this.mCellHeight;
            int i3 = centerYForRow - (i2 / 2);
            int i4 = (i2 / 2) + centerYForRow;
            if (i3 <= f && f <= i4) {
                return i;
            }
        }
        return -1;
    }

    public float getTextSize(TypedArray typedArray, Resources resources) {
        return typedArray.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.number_keyboard_number_size));
    }

    public final int getTouchIndex(Cell cell) {
        int row = (cell.getRow() * 3) + cell.getColumn();
        this.mIndex = row;
        if (row == 9 && isEmptyStyle(this.mLeftStyle)) {
            this.mIndex = -1;
        }
        if (this.mIndex == 11 && isEmptyStyle(this.mRightStyle)) {
            this.mIndex = -1;
        }
        return this.mIndex;
    }

    public final Typeface getTypeface(int[] iArr) {
        this.mPreVariation = iArr[1];
        Typeface typeface = Typeface.DEFAULT;
        if (iArr[0] == 0) {
            return new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf").build();
        }
        return new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf").setFontVariationSettings("'wght' " + iArr[1]).build();
    }

    public final void handleActionDown(float f, float f2) {
        if (!this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            Cell cellCheckForNewHit = checkForNewHit(f, f2);
            this.mTouchCell = cellCheckForNewHit;
            if (cellCheckForNewHit != null) {
                int touchIndex = getTouchIndex(cellCheckForNewHit);
                this.mExploreByTouchHelper.invalidateRoot();
                if (this.mEnableHapticFeedback && touchIndex != -1) {
                    if (this.mIsLinearMotorVersion) {
                        performHapticFeedback(302);
                    } else {
                        performHapticFeedback(HierarchySnapshot.CHANGED_INSETS);
                    }
                }
            } else {
                this.mIndex = -1;
            }
        }
        this.mShowAnimator.removeAllListeners();
        if (this.mFadeAnimator.isRunning()) {
            this.mFadeAnimator.end();
        }
        if (this.mShowAnimator.isRunning()) {
            this.mShowAnimator.end();
        }
        this.mShowAnimator.start();
        invalidate();
    }

    public final void handleActionUp(float f, float f2) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            Cell cellCheckForNewHit = checkForNewHit(f, f2);
            this.mTouchCell = cellCheckForNewHit;
            if (cellCheckForNewHit != null) {
                int touchIndex = getTouchIndex(cellCheckForNewHit);
                this.mExploreByTouchHelper.invalidateRoot();
                if (this.mEnableHapticFeedback && touchIndex != -1) {
                    if (this.mIsLinearMotorVersion) {
                        performHapticFeedback(302);
                    } else {
                        performHapticFeedback(HierarchySnapshot.CHANGED_INSETS);
                    }
                }
            } else {
                this.mIndex = -1;
            }
        }
        if (this.mShowAnimator.isRunning()) {
            this.mShowAnimator.addListener(this.mShowAnimatorListener);
        } else {
            this.mFadeAnimator.start();
        }
        if (getRowHit(f2) != -1 && getColumnHit(f) != -1) {
            callback(this.mIndex);
        }
        if (this.mIndex != -1 && isEnabled() && !hasOnClickListeners()) {
            playSoundEffect(0);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleKeyEvent(int r13, boolean r14) {
        /*
            r12 = this;
            r0 = 160(0xa0, float:2.24E-43)
            r1 = 66
            r2 = 67
            r3 = 153(0x99, float:2.14E-43)
            r4 = 144(0x90, float:2.02E-43)
            r5 = 16
            r6 = 7
            if (r13 < r6) goto L11
            if (r13 <= r5) goto L1d
        L11:
            if (r13 < r4) goto L15
            if (r13 <= r3) goto L1d
        L15:
            if (r13 == r2) goto L1d
            if (r13 == r1) goto L1d
            if (r13 != r0) goto L1c
            goto L1d
        L1c:
            return
        L1d:
            r7 = 2
            r8 = 1
            r9 = 0
            r10 = 3
            r11 = 8
            if (r13 < r11) goto L2d
            if (r13 > r5) goto L2d
            int r13 = r13 - r11
            int r0 = r13 % 3
            int r10 = r13 / 3
            goto L74
        L2d:
            r5 = 145(0x91, float:2.03E-43)
            if (r13 < r5) goto L39
            if (r13 > r3) goto L39
            int r13 = r13 - r5
            int r0 = r13 % 3
            int r10 = r13 / 3
            goto L74
        L39:
            if (r13 != r2) goto L50
            int[] r13 = r12.getDeleteCellIndex()
            if (r13 == 0) goto L4a
            int r0 = r13.length
            if (r0 == r7) goto L45
            goto L4a
        L45:
            r0 = r13[r9]
            r10 = r13[r8]
            goto L74
        L4a:
            float[] r13 = new float[r7]
            r13 = {x00ac: FILL_ARRAY_DATA , data: [-1082130432, -1082130432} // fill-array
            goto L9a
        L50:
            if (r13 == r6) goto L73
            if (r13 == r4) goto L73
            if (r13 == r1) goto L5e
            if (r13 == r0) goto L5e
            float[] r13 = new float[r7]
            r13 = {x00b4: FILL_ARRAY_DATA , data: [-1082130432, -1082130432} // fill-array
            goto L9a
        L5e:
            int[] r13 = r12.getFinishCellIndex()
            if (r13 == 0) goto L6d
            int r0 = r13.length
            if (r0 == r7) goto L68
            goto L6d
        L68:
            r0 = r13[r9]
            r10 = r13[r8]
            goto L74
        L6d:
            float[] r13 = new float[r7]
            r13 = {x00bc: FILL_ARRAY_DATA , data: [-1082130432, -1082130432} // fill-array
            goto L9a
        L73:
            r0 = r8
        L74:
            com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard$Cell[][] r13 = r12.sCells
            r13 = r13[r10]
            r13 = r13[r0]
            float r0 = r12.getCenterXForColumn(r0)
            float r1 = r12.getCenterYForRow(r10)
            android.graphics.Paint$FontMetricsInt r2 = r12.mNumberTextFontMetrics
            int r3 = r2.descent
            int r2 = r2.ascent
            int r3 = r3 + r2
            int r3 = r3 / r7
            float r2 = (float) r3
            float r1 = r1 - r2
            int r2 = r13.cellNumberTranslateX
            float r2 = (float) r2
            float r0 = r0 + r2
            int r13 = r13.cellNumberTranslateY
            float r13 = (float) r13
            float r1 = r1 + r13
            float[] r13 = new float[r7]
            r13[r9] = r0
            r13[r8] = r1
        L9a:
            if (r14 == 0) goto La4
            r14 = r13[r9]
            r13 = r13[r8]
            r12.handleActionDown(r14, r13)
            return
        La4:
            r14 = r13[r9]
            r13 = r13[r8]
            r12.handleActionUp(r14, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.security.SubCOUINumericKeyboard.handleKeyEvent(int, boolean):void");
    }

    public final void initAnimator() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.mShowAnimator = animatorSet;
        animatorSet.setDuration(100L);
        this.mShowAnimator.setInterpolator(new COUIOutEaseInterpolator());
        this.mShowAnimator.play(ObjectAnimator.ofFloat(this, "normalScale", 1.0f, 2.0f)).with(ObjectAnimator.ofFloat(this, "normalAlpha", 0.0f, this.mCircleMaxAlpha));
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f);
        this.mFadeAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "normalAlpha", this.mCircleMaxAlpha, 0.0f);
        objectAnimatorOfFloat.setDuration(160L);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        this.mFadeAnimator.play(objectAnimatorOfFloat);
    }

    public final void initCellAnim(Cell cell, List list, int i, boolean z) {
        int i2;
        float f;
        int i3;
        float f2 = 1.0f;
        if (z) {
            f = 0.0f;
            i3 = -37;
            i2 = 0;
        } else {
            i2 = 37;
            f = 1.0f;
            f2 = 0.0f;
            i3 = 0;
        }
        cell.setCellNumberAlpha(f2);
        cell.setCellNumberTranslateY(i2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cell, "cellNumberAlpha", f2, f);
        long j = i * 16;
        objectAnimatorOfFloat.setStartDelay(j);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
        list.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(cell, "cellNumberTranslateY", i2, i3);
        objectAnimatorOfInt.setStartDelay(j);
        objectAnimatorOfInt.setDuration(400L);
        objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
        list.add(objectAnimatorOfInt);
    }

    public final void initPaint() {
        Typeface typeface;
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setColor(this.mPressedColor);
        this.mPaint.setMaskFilter(new BlurMaskFilter(20.0f, BlurMaskFilter.Blur.NORMAL));
        this.mPaint.setAlpha(0);
        this.mNumberTextPaint.setTextSize(this.mKeyboardNumberTextSize);
        this.mNumberTextPaint.setColor(this.mKeyboardNumberTextColor);
        this.mNumberTextPaint.setAntiAlias(true);
        try {
            typeface = getTypeface(getStatusAndVariation());
        } catch (Exception unused) {
            typeface = Typeface.DEFAULT;
        }
        this.mNumberTextPaint.setTypeface(typeface);
        this.mNumberTextFontMetrics = this.mNumberTextPaint.getFontMetricsInt();
        this.mLinePaint.setColor(this.mKeyboardLineColor);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mLinePaint.setStrokeWidth(0.0f);
        this.mWordTextPaint.setFakeBoldText(true);
        this.mWordTextPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mBackgroundPaint = paint2;
        paint2.setAntiAlias(true);
        this.mNumBackgroundColorInitialized = false;
    }

    public final void initSideAnim(SideStyle sideStyle, List list, boolean z) {
        int i;
        float f;
        int i2;
        if (isEmptyStyle(sideStyle)) {
            return;
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            i2 = -37;
            i = 0;
        } else {
            i = 37;
            f = 1.0f;
            i2 = 0;
        }
        if (sideStyle.mDrawable != null) {
            setDrawableAlpha(f2);
            setDrawableTranslateY(i);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawableAlpha", f2, f);
            objectAnimatorOfFloat.setStartDelay(48L);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
            list.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "drawableTranslateY", i, i2);
            objectAnimatorOfInt.setStartDelay(48L);
            objectAnimatorOfInt.setDuration(400L);
            objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
            list.add(objectAnimatorOfInt);
            return;
        }
        if (TextUtils.isEmpty(sideStyle.mText)) {
            return;
        }
        setTextAlpha(f2);
        setTextTranslateY(i);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "textAlpha", f2, f);
        objectAnimatorOfFloat2.setStartDelay(48L);
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(this.mAlphaInterpolator);
        list.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this, "textTranslateY", i, i2);
        objectAnimatorOfInt2.setStartDelay(48L);
        objectAnimatorOfInt2.setDuration(400L);
        objectAnimatorOfInt2.setInterpolator(this.mTranslateYInterpolator);
        list.add(objectAnimatorOfInt2);
    }

    public final synchronized Cell of(int i, int i2) {
        checkRange(i, i2);
        return this.sCells[i][i2];
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int[] statusAndVariation = getStatusAndVariation();
        if (this.mPreVariation != statusAndVariation[1]) {
            this.mNumberTextPaint.setTypeface(getTypeface(statusAndVariation));
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mPaint != null) {
            this.mPaint = null;
        }
        if (this.mTouchCell != null) {
            this.mTouchCell = null;
        }
        this.mDownState = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Cell cell = this.mTouchCell;
        if (cell != null) {
            float centerXForColumn = getCenterXForColumn(cell.column);
            float centerYForRow = getCenterYForRow(this.mTouchCell.row);
            if (getTouchIndex(this.mTouchCell) != -1) {
                this.mCircleRadius = 55;
                canvas.save();
                float f = this.mNormalScale;
                canvas.scale(f, f, centerXForColumn, centerYForRow);
                this.mNormalCircle.setAlpha((int) (this.mNormalAlpha * 255.0f));
                this.mNormalCircle.setBounds((int) (centerXForColumn - 55.0f), (int) (centerYForRow - 55.0f), (int) (centerXForColumn + 55.0f), (int) (55.0f + centerYForRow));
                this.mNormalCircle.draw(canvas);
                canvas.restore();
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                Cell cell2 = this.sCells[i][i2];
                float centerXForColumn2 = getCenterXForColumn(i2);
                float centerYForRow2 = getCenterYForRow(i);
                int i3 = (i * 3) + i2;
                if (i3 == 9) {
                    drawSide(this.mLeftStyle, canvas, centerXForColumn2, centerYForRow2);
                } else if (i3 == 11) {
                    drawSide(this.mRightStyle, canvas, centerXForColumn2, centerYForRow2);
                } else if (i3 != -1) {
                    if (!this.mNumBackgroundColorInitialized) {
                        int numBackground = getNumBackground(this.mContext);
                        Paint paint = this.mBackgroundPaint;
                        if (paint != null) {
                            paint.setColor(numBackground);
                            this.mNumBackgroundColorInitialized = true;
                        }
                    }
                    float centerXForColumn3 = getCenterXForColumn(i2);
                    float centerYForRow3 = getCenterYForRow(i);
                    this.mBackgroundPaint.setAlpha((int) (cell2.cellNumberAlpha * 255.0f * 0.3f));
                    canvas.drawCircle(centerXForColumn3, centerYForRow3 + cell2.cellNumberTranslateY, 51.180252f, this.mBackgroundPaint);
                    float fMeasureText = this.mNumberTextPaint.measureText(cell2.cellNumberStr);
                    Paint.FontMetricsInt fontMetricsInt = this.mNumberTextFontMetrics;
                    this.mNumberTextPaint.setAlpha((int) (cell2.cellNumberAlpha * 255.0f));
                    canvas.drawText(cell2.cellNumberStr, (centerXForColumn2 - (fMeasureText / 2.0f)) + cell2.cellNumberTranslateX, (centerYForRow2 - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2)) + cell2.cellNumberTranslateY, this.mNumberTextPaint);
                }
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int numBackground = getNumBackground(this.mContext);
        Paint paint = this.mBackgroundPaint;
        if (paint != null) {
            paint.setColor(numBackground);
            this.mNumBackgroundColorInitialized = true;
        }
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

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            handleKeyEvent(i, true);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (keyEvent.getScanCode() != 0) {
            handleKeyEvent(i, false);
        }
        return super.onKeyUp(i, keyEvent);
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
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.mCellWidth = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / 3;
        int height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) / 4;
        this.mCellHeight = height;
        this.mCircleRadius = height / 2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerId(motionEvent.getActionIndex()) <= 0) {
            int action = motionEvent.getAction();
            if (!isEnabled()) {
                if (this.mNormalAlpha > 0.0f && (1 == action || 3 == action || action == 0)) {
                    if (this.mShowAnimator.isRunning()) {
                        this.mShowAnimator.addListener(this.mShowAnimatorListener);
                        return false;
                    }
                    this.mFadeAnimator.start();
                }
                return false;
            }
            if (action == 0) {
                this.mDownState = true;
                handleActionDown(motionEvent.getX(), motionEvent.getY());
                return true;
            }
            if (action == 1 || action == 3 || action == 6) {
                this.mDownState = false;
                handleActionUp(motionEvent.getX(), motionEvent.getY());
                return true;
            }
        }
        return true;
    }

    public void setCircleMaxAlpha(int i) {
        this.mCircleMaxAlpha = i;
        initAnimator();
    }

    public void setDrawableAlpha(float f) {
        this.mDrawableAlpha = f;
        invalidate();
    }

    public void setDrawableTranslateX(int i) {
        this.mDrawableTranslateX = i;
        invalidate();
    }

    public void setDrawableTranslateY(int i) {
        this.mDrawableTranslateY = i;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Paint paint;
        if (!z && this.mDownState && (paint = this.mPaint) != null) {
            paint.setAlpha(0);
            this.mDownState = false;
            invalidate();
        }
        super.setEnabled(z);
    }

    @Deprecated
    public void setHasFinishButton(boolean z) {
    }

    @Deprecated
    public void setItemTouchListener(OnItemTouchListener onItemTouchListener) {
    }

    public void setKeyboardLineColor(int i) {
        this.mKeyboardLineColor = i;
        initPaint();
    }

    public void setKeyboardNumberTextColor(int i) {
        this.mKeyboardNumberTextColor = i;
        this.mKeyboardDelete.setTint(i);
    }

    public void setLeftStyle(SideStyle sideStyle) {
        this.mLeftStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(9);
        invalidate();
    }

    public void setOnClickItemListener(COUINumericKeyboard.OnClickItemListener onClickItemListener) {
        this.mOnClickItemListener = onClickItemListener;
    }

    public void setPressedColor(int i) {
        this.mPressedColor = i;
        this.mNormalCircle.setTint(i);
        this.mBlurCircle.setTint(this.mPressedColor);
        initPaint();
    }

    public void setRightStyle(SideStyle sideStyle) {
        this.mRightStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(11);
        invalidate();
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.mEnableHapticFeedback = z;
    }

    public void setTextAlpha(float f) {
        this.mTextAlpha = f;
        invalidate();
    }

    public void setTextTranslateX(int i) {
        this.mTextTranslateX = i;
        invalidate();
    }

    public void setTextTranslateY(int i) {
        this.mTextTranslateY = i;
        invalidate();
    }

    @Deprecated
    public void setTouchTextListener(OnTouchTextListener onTouchTextListener) {
    }

    @Deprecated
    public void setTouchUpListener(OnTouchUpListener onTouchUpListener) {
    }

    @Deprecated
    public void setType(int i) {
    }

    public void setWordTextNormalColor(int i) {
        this.mFinishStyle.mTextColor = i;
    }

    @Deprecated
    public int getTouchIndex() {
        return 0;
    }

    public SubCOUINumericKeyboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiNumericKeyboardStyle);
    }

    public SubCOUINumericKeyboard(Context context) {
        this(context, null);
    }
}
