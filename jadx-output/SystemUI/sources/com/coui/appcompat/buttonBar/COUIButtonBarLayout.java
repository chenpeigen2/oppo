package com.coui.appcompat.buttonBar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.app.ActivityCompat;
import com.android.systemui.R;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.dialog.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIButtonBarLayout extends LinearLayout {
    public final int mButtonParentPaddingBottom;
    public final int mButtonParentPaddingHorizontalCentral;
    public final int mButtonParentPaddingHorizontalEdge;
    public final int mButtonParentPaddingTop;
    public View mContentPanel;
    public final Context mContext;
    public final int mCouiBottomAlertDialogButtonbarMargintop;
    public View mCustomPanel;
    public final int mDialogMaxWidth;
    public boolean mDynamicLayout;
    public final int mHorButHorPadding;
    public final int mHorButPanelMinHeight;
    public final int mHorizontalButtonPaddingBottom;
    public final int mHorizontalButtonPaddingTop;
    public COUIButton mNegButton;
    public COUIButton mNeuButton;
    public View mParentView;
    public COUIButton mPosButton;
    public int mRecommendButtonId;
    public COUIButton.ButtonType mRecommendButtonType;
    public boolean mSetTopMarginFlag;
    public final int[] mTextWidthCache;
    public final boolean[] mTextWidthCached;
    public View mTopPanel;
    public final int mVerButMinHeightBottom;
    public final int mVerButMinHeightMultiline;
    public final int mVerButMinHeightNormal;
    public final int mVerButtonVecPaddingNew;
    public int mVerPaddingBottom;
    public final int mVerPaddingBottomExtraNew;
    public final int mVerPaddingTopExtraNew;

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mDynamicLayout = true;
        this.mRecommendButtonId = -1;
        this.mRecommendButtonType = COUIButton.ButtonType.PRIMARY;
        this.mSetTopMarginFlag = true;
        this.mTextWidthCache = new int[3];
        this.mTextWidthCached = new boolean[3];
        this.mContext = context;
        this.mHorButHorPadding = context.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_horizontal_padding);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_vertical_button_min_height);
        this.mVerButMinHeightNormal = dimensionPixelSize;
        this.mVerButMinHeightBottom = dimensionPixelSize;
        this.mHorButPanelMinHeight = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_height);
        this.mVerButMinHeightMultiline = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_min_height_multiline);
        this.mDialogMaxWidth = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_dialog_max_width);
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonBarLayout);
        this.mVerPaddingTopExtraNew = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_vertical_button_padding_top_extra_new);
        this.mVerPaddingBottomExtraNew = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        this.mVerButtonVecPaddingNew = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new);
        this.mHorizontalButtonPaddingTop = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_horizontal_button_padding_top_extra_new);
        this.mHorizontalButtonPaddingBottom = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_horizontal_button_padding_bottom_extra_new);
        this.mCouiBottomAlertDialogButtonbarMargintop = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.mButtonParentPaddingHorizontalEdge = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_horizontal);
        this.mButtonParentPaddingHorizontalCentral = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_horizontal_inside);
        this.mButtonParentPaddingTop = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_vertical);
        this.mButtonParentPaddingBottom = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_button_parent_padding_bottom);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static boolean hasContent(View view) {
        return view != null && view.getVisibility() == 0;
    }

    private void setButHorizontal(COUIButton cOUIButton) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((LinearLayout) cOUIButton.getParent()).getLayoutParams();
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        layoutParams.gravity = 16;
        ((LinearLayout) cOUIButton.getParent()).setLayoutParams(layoutParams);
        int i = this.mHorButHorPadding;
        int i2 = this.mHorizontalButtonPaddingTop;
        int i3 = this.mHorizontalButtonPaddingBottom;
        cOUIButton.setMinimumHeight(this.mHorButPanelMinHeight);
        cOUIButton.setPaddingRelative(i, i2, i, i3);
    }

    public final void applyRecommendStyle(COUIButton cOUIButton) throws Resources.NotFoundException {
        if (hasContent(cOUIButton)) {
            int id = cOUIButton.getId();
            int i = this.mRecommendButtonId;
            COUIButton.ButtonType buttonType = COUIButton.ButtonType.AI_PAYMENT;
            if (id == i) {
                if (this.mRecommendButtonType == buttonType) {
                    cOUIButton.setButtonType(buttonType);
                    cOUIButton.setDrawableRadius(-1);
                    int color = this.mContext.getColor(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(this.mContext) ? R.color.coui_color_label_primary_light : R.color.coui_color_label_on_color_light);
                    int attrColor = COUIContextUtil.getAttrColor(R.attr.couiBtnDefaultTextColorDisable, 0, this.mContext);
                    if (attrColor == 0) {
                        attrColor = this.mContext.getColor(R.color.coui_btn_default_text_color_disable);
                    }
                    cOUIButton.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{attrColor, color}));
                    return;
                }
                if (cOUIButton.getDrawableColor() == cOUIButton.getSecondaryCompositeColors(this.mContext)) {
                    cOUIButton.setDrawableColor(COUIContextUtil.getAttrColor(R.attr.couiColorLabelTheme, 0, getContext()));
                }
                cOUIButton.setButtonType(COUIButton.ButtonType.PRIMARY);
                cOUIButton.setTextColor(ActivityCompat.getColorStateList(R.color.coui_btn_default_text_color, this.mContext));
                cOUIButton.setAnimType(1);
                cOUIButton.setAnimEnable(true);
                cOUIButton.setDisabledColor(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDisable));
            } else if (i == -1 || this.mRecommendButtonType != buttonType) {
                cOUIButton.setButtonType(COUIButton.ButtonType.SECONDARY);
            } else {
                cOUIButton.setButtonType(COUIButton.ButtonType.AI_PAYMENT_SECONDARY);
            }
            cOUIButton.setDrawableRadius(-1);
        }
    }

    public final COUIButton.ButtonType getBlurWindowButtonType(COUIButton cOUIButton) {
        int id = cOUIButton.getId();
        int i = this.mRecommendButtonId;
        COUIButton.ButtonType buttonType = COUIButton.ButtonType.AI_PAYMENT;
        return id == i ? this.mRecommendButtonType == buttonType ? buttonType : COUIButton.ButtonType.PRIMARY : (i == -1 || this.mRecommendButtonType != buttonType) ? COUIButton.ButtonType.SECONDARY : COUIButton.ButtonType.AI_PAYMENT_SECONDARY;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        r0 = (int) r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getBtnTextMeasureLength(android.widget.Button r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto Lc5
            int r1 = r10.getVisibility()
            if (r1 == 0) goto Lb
            goto Lc5
        Lb:
            com.coui.appcompat.button.COUIButton r1 = r9.mPosButton
            r2 = -1
            r3 = 1
            if (r10 != r1) goto L13
            r1 = 2
            goto L20
        L13:
            com.coui.appcompat.button.COUIButton r1 = r9.mNegButton
            if (r10 != r1) goto L19
            r1 = r3
            goto L20
        L19:
            com.coui.appcompat.button.COUIButton r1 = r9.mNeuButton
            if (r10 != r1) goto L1f
            r1 = r0
            goto L20
        L1f:
            r1 = r2
        L20:
            if (r1 < 0) goto L2d
            boolean[] r4 = r9.mTextWidthCached
            boolean r4 = r4[r1]
            if (r4 == 0) goto L2d
            int[] r9 = r9.mTextWidthCache
            r9 = r9[r1]
            return r9
        L2d:
            java.lang.CharSequence r4 = r10.getText()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L39
            goto Lbb
        L39:
            android.text.TextPaint r10 = r10.getPaint()
            android.text.BoringLayout$Metrics r5 = android.text.BoringLayout.isBoring(r4, r10)
            if (r5 == 0) goto L45
            int r2 = r5.width
        L45:
            if (r2 < 0) goto L4a
            r0 = r2
            goto Lbb
        L4a:
            boolean r2 = r4 instanceof android.text.Spanned
            if (r2 == 0) goto Lb2
            android.text.Spanned r4 = (android.text.Spanned) r4
            int r2 = r4.length()
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            java.lang.Object[] r2 = r4.getSpans(r0, r2, r5)
            int r5 = r2.length
            r6 = r0
        L5c:
            if (r6 >= r5) goto La8
            r7 = r2[r6]
            boolean r7 = r7 instanceof android.text.style.ReplacementSpan
            if (r7 == 0) goto La5
            int r2 = r4.length()
            long r5 = (long) r2
            float r2 = r10.getTextSize()
            double r7 = (double) r2
            double r7 = java.lang.Math.ceil(r7)
            long r7 = (long) r7
            long r5 = r5 * r7
            int r2 = r9.mDialogMaxWidth
            long r7 = (long) r2
            long r5 = java.lang.Math.min(r7, r5)
            int r2 = (int) r5
            int r5 = r4.length()
            android.text.StaticLayout$Builder r10 = android.text.StaticLayout.Builder.obtain(r4, r0, r5, r10, r2)
            android.text.StaticLayout$Builder r10 = r10.setIncludePad(r0)
            r2 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            android.text.StaticLayout$Builder r10 = r10.setLineSpacing(r2, r4)
            android.text.StaticLayout r10 = r10.build()
            int r2 = r10.getLineCount()
            if (r2 > 0) goto L9a
            goto Lbb
        L9a:
            float r10 = r10.getLineWidth(r0)
            double r4 = (double) r10
            double r4 = java.lang.Math.ceil(r4)
        La3:
            int r0 = (int) r4
            goto Lbb
        La5:
            int r6 = r6 + 1
            goto L5c
        La8:
            float r10 = android.text.Layout.getDesiredWidth(r4, r10)
            double r4 = (double) r10
            double r4 = java.lang.Math.ceil(r4)
            goto La3
        Lb2:
            java.lang.String r0 = r4.toString()
            float r10 = r10.measureText(r0)
            int r0 = (int) r10
        Lbb:
            if (r1 < 0) goto Lc5
            int[] r10 = r9.mTextWidthCache
            r10[r1] = r0
            boolean[] r9 = r9.mTextWidthCached
            r9[r1] = r3
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.buttonBar.COUIButtonBarLayout.getBtnTextMeasureLength(android.widget.Button):int");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public int getButtonCount() {
        ?? HasContent = hasContent(this.mPosButton);
        int i = HasContent;
        if (hasContent(this.mNegButton)) {
            i = HasContent + 1;
        }
        return hasContent(this.mNeuButton) ? i + 1 : i;
    }

    public final boolean isVerButtonTextMultiline(COUIButton cOUIButton) {
        if (!hasContent(cOUIButton) || TextUtils.isEmpty(cOUIButton.getText())) {
            return false;
        }
        int measuredWidth = (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.mButtonParentPaddingHorizontalEdge * 2)) - (this.mHorButHorPadding * 2);
        return measuredWidth > 0 && getBtnTextMeasureLength(cOUIButton) > measuredWidth;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        if (this.mParentView == null || this.mTopPanel == null || this.mContentPanel == null || this.mCustomPanel == null) {
            View view = (View) getParent().getParent();
            this.mParentView = view;
            this.mTopPanel = view.findViewById(R.id.topPanel);
            this.mContentPanel = this.mParentView.findViewById(R.id.contentPanel);
            this.mCustomPanel = this.mParentView.findViewById(R.id.customPanel);
        }
        COUIButton cOUIButton = this.mPosButton;
        if (hasContent(cOUIButton)) {
            ((ViewGroup) cOUIButton.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton2 = this.mNeuButton;
        if (hasContent(cOUIButton2)) {
            ((ViewGroup) cOUIButton2.getParent()).setVisibility(0);
        }
        COUIButton cOUIButton3 = this.mNegButton;
        if (hasContent(cOUIButton3)) {
            ((ViewGroup) cOUIButton3.getParent()).setVisibility(0);
        }
        if (this.mRecommendButtonId != -1) {
            applyRecommendStyle(this.mPosButton);
            applyRecommendStyle(this.mNegButton);
            applyRecommendStyle(this.mNeuButton);
        }
        COUIButton cOUIButton4 = this.mPosButton;
        if (cOUIButton4 != null && cOUIButton4.getVisibility() == 0) {
            UIUtil.setViewClipExpandSize(cOUIButton4, 100, 100, 100, 100);
            for (ViewParent parent = cOUIButton4.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    UIUtil.setViewClipExpandSize((View) parent, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton5 = this.mNegButton;
        if (cOUIButton5 != null && cOUIButton5.getVisibility() == 0) {
            UIUtil.setViewClipExpandSize(cOUIButton5, 100, 100, 100, 100);
            for (ViewParent parent2 = cOUIButton5.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    UIUtil.setViewClipExpandSize((View) parent2, 100, 100, 100, 100);
                }
            }
        }
        COUIButton cOUIButton6 = this.mNeuButton;
        if (cOUIButton6 == null || cOUIButton6.getVisibility() != 0) {
            return;
        }
        UIUtil.setViewClipExpandSize(cOUIButton6, 100, 100, 100, 100);
        for (ViewParent parent3 = cOUIButton6.getParent(); parent3 != null; parent3 = parent3.getParent()) {
            if (parent3 instanceof View) {
                UIUtil.setViewClipExpandSize((View) parent3, 100, 100, 100, 100);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        COUIButton cOUIButton = this.mPosButton;
        if (cOUIButton != null) {
            UIUtil.setViewClipExpandSize(cOUIButton, 0, 0, 0, 0);
            for (ViewParent parent = cOUIButton.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    UIUtil.setViewClipExpandSize((View) parent, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton2 = this.mNegButton;
        if (cOUIButton2 != null) {
            UIUtil.setViewClipExpandSize(cOUIButton2, 0, 0, 0, 0);
            for (ViewParent parent2 = cOUIButton2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 instanceof View) {
                    UIUtil.setViewClipExpandSize((View) parent2, 0, 0, 0, 0);
                }
            }
        }
        COUIButton cOUIButton3 = this.mNeuButton;
        if (cOUIButton3 != null) {
            UIUtil.setViewClipExpandSize(cOUIButton3, 0, 0, 0, 0);
            for (ViewParent parent3 = cOUIButton3.getParent(); parent3 != null; parent3 = parent3.getParent()) {
                if (parent3 instanceof View) {
                    UIUtil.setViewClipExpandSize((View) parent3, 0, 0, 0, 0);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.mPosButton == null || this.mNegButton == null || this.mNeuButton == null) {
            this.mPosButton = (COUIButton) findViewById(android.R.id.button1);
            this.mNegButton = (COUIButton) findViewById(android.R.id.button2);
            this.mNeuButton = (COUIButton) findViewById(android.R.id.button3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (wouldButtonTextExceedWidth(r9.mNeuButton, r1) == false) goto L149;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.buttonBar.COUIButtonBarLayout.onMeasure(int, int):void");
    }

    public void setBlurBackgroundWindow(boolean z) {
        COUIButton cOUIButton = this.mPosButton;
        COUIButton.MaterialEffectState materialEffectState = COUIButton.MaterialEffectState.FORCE_DISABLE;
        COUIButton.MaterialEffectState materialEffectState2 = COUIButton.MaterialEffectState.FOLLOW_SYSTEM;
        if (cOUIButton != null) {
            cOUIButton.setUseMaterialEffectAttr(z ? materialEffectState2 : materialEffectState, getBlurWindowButtonType(cOUIButton));
        }
        COUIButton cOUIButton2 = this.mNegButton;
        if (cOUIButton2 != null) {
            cOUIButton2.setUseMaterialEffectAttr(z ? materialEffectState2 : materialEffectState, getBlurWindowButtonType(cOUIButton2));
        }
        COUIButton cOUIButton3 = this.mNeuButton;
        if (cOUIButton3 != null) {
            if (z) {
                materialEffectState = materialEffectState2;
            }
            cOUIButton3.setUseMaterialEffectAttr(materialEffectState, getBlurWindowButtonType(cOUIButton3));
        }
    }

    public void setDynamicLayout(boolean z) {
        this.mDynamicLayout = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            super.setOrientation(i);
            if (hasContent(this.mPosButton) || hasContent(this.mNegButton) || hasContent(this.mNeuButton)) {
                if (getOrientation() == 1) {
                    bringChildToFront((View) this.mNeuButton.getParent());
                    bringChildToFront((View) this.mPosButton.getParent());
                    bringChildToFront((View) this.mNegButton.getParent());
                } else {
                    bringChildToFront((View) this.mNegButton.getParent());
                    bringChildToFront((View) this.mNeuButton.getParent());
                    bringChildToFront((View) this.mPosButton.getParent());
                }
            }
        }
    }

    public void setRecommendButtonId(int i) {
        this.mRecommendButtonId = i;
    }

    public void setRecommendButtonType(COUIButton.ButtonType buttonType) {
        COUIButton.ButtonType buttonType2 = COUIButton.ButtonType.AI_PAYMENT;
        if (buttonType == buttonType2) {
            this.mRecommendButtonType = buttonType2;
        } else {
            this.mRecommendButtonType = COUIButton.ButtonType.PRIMARY;
        }
    }

    @Deprecated
    public void setShowDividerWhenHasItems(boolean z) {
    }

    public void setTopMarginFlag(boolean z) {
        this.mSetTopMarginFlag = z;
    }

    @Deprecated
    public void setVerButDividerVerMargin(int i) {
    }

    @Deprecated
    public void setVerButPaddingOffset(int i) {
    }

    @Deprecated
    public void setVerButVerPadding(int i) {
    }

    @Deprecated
    public void setVerNegButVerPaddingOffset(int i) {
    }

    public void setVerPaddingBottom(int i) {
        this.mVerPaddingBottom = i;
    }

    public final boolean wouldButtonTextExceedWidth(Button button, int i) {
        return button != null && button.getVisibility() == 0 && !TextUtils.isEmpty(button.getText()) && getBtnTextMeasureLength(button) > i;
    }

    public COUIButtonBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIButtonBarLayout(Context context) {
        super(context, null);
        this.mDynamicLayout = true;
        this.mRecommendButtonId = -1;
        this.mRecommendButtonType = COUIButton.ButtonType.PRIMARY;
        this.mSetTopMarginFlag = true;
        this.mTextWidthCache = new int[3];
        this.mTextWidthCached = new boolean[3];
    }
}
