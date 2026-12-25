package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPathAdapter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILockScreenPwdInputView extends COUIInputView {
    public final Path mBackgroundPath;
    public int mBorderLineColor;
    public Paint mBorderPaint;
    public float mButtonBorderWidth;
    public Bitmap mInnerShadowBitmap;
    public InnerShadowHelper mInnerShadowHelper;
    public final RectF mInputViewRect;
    public View mLockScreenPwdCard;
    public int mLowerInnerShadowColor;
    public int mMinInputCount;
    public final Rect mOplusOutLineRect;
    public OplusOutlineAdapter mOplusOutline;
    public int mScenesMode;
    public SmoothRoundCornerHelper mSmoothRoundCornerHelper;
    public int mUpperInnerShadowColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothRoundCornerHelper {
        public OplusPathAdapter mPathAdapter;
        public int mSmoothType;
        public /* synthetic */ COUILockScreenPwdInputView this$0;

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothType() {
            return this.mSmoothType;
        }
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        getResources().getDimensionPixelOffset(R.dimen.coui_input_lock_screen_pwd_edit_margin);
        this.mOplusOutLineRect = new Rect();
        this.mBackgroundPath = new Path();
        this.mInputViewRect = new RectF();
        this.mMinInputCount = 6;
        this.mScenesMode = 0;
        this.mSmoothRoundCornerHelper = null;
        this.mBorderLineColor = 0;
    }

    public final void cropBeyondFont() {
        String couiEditTexttNoEllipsisText = this.mEditText.getCouiEditTexttNoEllipsisText();
        if (this.mMaxCount <= 0 || this.mEditText.getText() == null) {
            return;
        }
        int length = couiEditTexttNoEllipsisText.length();
        int i = this.mMaxCount;
        if (length > i) {
            this.mEditText.setText(couiEditTexttNoEllipsisText.subSequence(0, i));
        }
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingBottom() {
        return getResources().getDimensionPixelSize(R.dimen.coui_input_lock_screen_pwd_title_padding_bottom);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingEnd() {
        return this.mButtonLayout.getWidth();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingTop() {
        return getResources().getDimensionPixelSize(R.dimen.coui_input_lock_screen_pwd_title_padding_top);
    }

    public int getInputCount() {
        String couiEditTexttNoEllipsisText = this.mEditText.getCouiEditTexttNoEllipsisText();
        if (this.mEditText.getText() == null || couiEditTexttNoEllipsisText.length() <= 0) {
            return 0;
        }
        return couiEditTexttNoEllipsisText.length();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getLayoutResId() {
        return R.layout.coui_input_lock_screen_pwd_view;
    }

    public int getMinInputCount() {
        return this.mMinInputCount;
    }

    @Deprecated
    public View getmLockScreenPwdCard() {
        return this.mLockScreenPwdCard;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void handleWithCountTextView() {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final COUIEditText instanceCOUIEditText(Context context, AttributeSet attributeSet) {
        return this.mScenesMode == 1 ? new COUIEditText(context, attributeSet, R.attr.COUICardLockScreenPwdInputStyleEditDesktop) : new COUIEditText(context, attributeSet, R.attr.COUICardLockScreenPwdInputStyleEdit);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public final void nowInit(Context context, AttributeSet attributeSet) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mScenesMode == 1 && UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            int iSave = canvas.save();
            if (this.mBorderPaint == null) {
                Paint paint = new Paint();
                this.mBorderPaint = paint;
                paint.setColor(this.mBorderLineColor);
                this.mBorderPaint.setStyle(Paint.Style.STROKE);
                this.mBorderPaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
            }
            canvas.drawPath(this.mBackgroundPath, this.mBorderPaint);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            canvas.drawBitmap(this.mInnerShadowBitmap, 0.0f, 0.0f, (Paint) null);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.mInputViewRect;
        rectF.right = i;
        rectF.bottom = i2;
        float fHeight = rectF.height() / 2.0f;
        if (this.mSmoothRoundCornerHelper == null) {
            SmoothRoundCornerHelper smoothRoundCornerHelper = new SmoothRoundCornerHelper();
            smoothRoundCornerHelper.this$0 = this;
            smoothRoundCornerHelper.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            smoothRoundCornerHelper.mSmoothType = smoothStyleType;
            if (smoothStyleType == 1) {
                smoothRoundCornerHelper.mPathAdapter = new OplusPathAdapter(this.mBackgroundPath, smoothStyleType);
            }
            VarHandle.storeStoreFence();
            this.mSmoothRoundCornerHelper = smoothRoundCornerHelper;
        }
        int smoothType = this.mSmoothRoundCornerHelper.getSmoothType();
        if (smoothType == 0) {
            this.mBackgroundPath.reset();
            COUIShapePath.getRoundRectPath(this.mSmoothRoundCornerHelper.this$0.mBackgroundPath, rectF, fHeight);
        } else if (smoothType != 1) {
            this.mBackgroundPath.reset();
            this.mBackgroundPath.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CCW);
        } else {
            OplusPathAdapter pathAdapter = this.mSmoothRoundCornerHelper.getPathAdapter();
            this.mBackgroundPath.reset();
            pathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, fHeight, fHeight, Path.Direction.CCW);
        }
        if (i <= 0 || i2 <= 0 || this.mScenesMode != 1 || !UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            return;
        }
        InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
        if (innerShadowHelper == null) {
            this.mInnerShadowHelper = new InnerShadowHelper(getWidth(), getHeight());
        } else {
            List list = innerShadowHelper.mShadowLayerPaints;
            if (list != null) {
                list.clear();
            }
            List list2 = innerShadowHelper.mShadowLayerPaths;
            if (list2 != null) {
                list2.clear();
            }
        }
        this.mInnerShadowHelper.addInnerShadowLayer(32.0f, -8.0f, this.mUpperInnerShadowColor, 20.0f, this.mBackgroundPath);
        this.mInnerShadowHelper.addInnerShadowLayer(8.0f, 2.0f, this.mLowerInnerShadowColor, 12.0f, this.mBackgroundPath);
        this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
    }

    @Deprecated
    public void setDefaultInputLockScreenPwdWidth(int i) {
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setEnableInputCount(boolean z) {
        this.mEnableInputCount = z;
        cropBeyondFont();
        handleWithCount();
    }

    public void setInputType(int i) {
        if (this.mInputType == i) {
            return;
        }
        this.mInputType = i;
        handleWithPassword();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setMaxCount(int i) {
        this.mMaxCount = i;
        cropBeyondFont();
        handleWithCount();
    }

    public void setMinInputCount(int i) {
        this.mMinInputCount = i;
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputView(Context context) {
        this(context, null);
    }
}
