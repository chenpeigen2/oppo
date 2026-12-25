package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICustomListSelectedLinearLayout extends COUICardListSelectedItemLayout {
    public boolean mIconMarginDependOnImageView;
    public final int mMarginBetweenLine;
    public final int mTextContentPaddingTop;
    public final boolean mWithDividerItem;

    public COUICustomListSelectedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWithDividerItem = false;
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomListSelectedLinearLayout);
        this.mWithDividerItem = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mTextContentPaddingTop = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_text_content_padding_top);
        this.mMarginBetweenLine = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_margin_between_line);
    }

    public static int checkFirstTwoLineCenter(TextView textView, int i, int i2, float[] fArr) {
        if (i2 == 0 || textView == null || textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) {
            return i2;
        }
        int lineCount = textView.getLayout().getLineCount();
        if (i2 != 2) {
            if (i2 != 1) {
                return i2;
            }
            fArr[1] = r5.getLineBottom(0) + i;
            return i2 - 1;
        }
        fArr[0] = r5.getLineTop(0) + i;
        int i3 = i2 - 1;
        if (lineCount < 2) {
            return i3;
        }
        fArr[1] = r5.getLineBottom(1) + i;
        return i2 - 2;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        AppCompatImageView appCompatImageView;
        int measuredHeight;
        int lineCount;
        int measuredHeight2;
        int lineCount2;
        int iPx2dip;
        super.onMeasure(i, i2);
        View viewFindViewById = findViewById(R.id.img_layout);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || (appCompatImageView = (AppCompatImageView) findViewById(android.R.id.icon)) == null) {
            return;
        }
        boolean z = findViewById(R.id.messageLayout) != null;
        TextView textView = (TextView) findViewById(android.R.id.title);
        TextView textView2 = (TextView) findViewById(android.R.id.summary);
        if (textView == null || textView.getVisibility() != 0) {
            measuredHeight = 0;
            lineCount = 0;
        } else {
            lineCount = textView.getLineCount();
            measuredHeight = textView.getMeasuredHeight() + this.mMarginBetweenLine;
        }
        if (textView2 == null || textView2.getVisibility() != 0) {
            measuredHeight2 = 0;
            lineCount2 = 0;
        } else {
            lineCount2 = textView2.getLineCount();
            measuredHeight2 = textView2.getMeasuredHeight() + this.mMarginBetweenLine;
        }
        TextView textView3 = (TextView) findViewById(R.id.assignment);
        int lineCount3 = (z || textView3 == null || textView3.getVisibility() != 0) ? 0 : textView3.getLineCount();
        if (this.mIconMarginDependOnImageView) {
            iPx2dip = UIUtil.px2dip(appCompatImageView.getMeasuredHeight(), getContext());
        } else {
            iPx2dip = UIUtil.px2dip(appCompatImageView.getDrawable() == null ? 0 : appCompatImageView.getDrawable().getIntrinsicHeight(), getContext());
        }
        int i3 = lineCount + lineCount2 + lineCount3;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (i3 > 2) {
            layoutParams.gravity = 48;
            float[] fArr = new float[2];
            int i4 = this.mTextContentPaddingTop;
            int i5 = measuredHeight + i4;
            checkFirstTwoLineCenter((TextView) findViewById(R.id.assignment), measuredHeight2 + i5, checkFirstTwoLineCenter((TextView) findViewById(android.R.id.summary), i5, checkFirstTwoLineCenter((TextView) findViewById(android.R.id.title), i4, 2, fArr), fArr), fArr);
            int iMax = Math.max((int) (((fArr[0] + fArr[1]) / 2.0f) - (viewFindViewById.getMeasuredHeight() / 2.0f)), getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_50icon_margin_vertical_default));
            if (layoutParams.topMargin != iMax) {
                layoutParams.topMargin = iMax;
            }
        } else {
            layoutParams.gravity = 16;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_icon_margin_top);
            if (iPx2dip == 24) {
                dimensionPixelSize = i3 <= 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_24icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_24icon_margin_top_multiline);
            } else if (iPx2dip == 32) {
                dimensionPixelSize = i3 <= 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_32icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_32icon_margin_top_multiline);
            } else if (iPx2dip == 36) {
                dimensionPixelSize = i3 <= 1 ? getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_36icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_36icon_margin_top_multiline);
            } else if (iPx2dip == 50) {
                dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_50icon_margin_vertical_default);
            }
            if (layoutParams.topMargin != dimensionPixelSize || layoutParams.bottomMargin != dimensionPixelSize) {
                layoutParams.topMargin = dimensionPixelSize;
                layoutParams.bottomMargin = dimensionPixelSize;
            }
        }
        viewFindViewById.setLayoutParams(layoutParams);
        super.onMeasure(i, i2);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mWithDividerItem) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIconMarginDependOnImageView(boolean z) {
        this.mIconMarginDependOnImageView = z;
    }

    public COUICustomListSelectedLinearLayout(Context context) {
        this(context, null);
    }
}
