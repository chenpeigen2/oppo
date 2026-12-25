package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import com.google.android.setupdesign.util.TextViewPartnerStyler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HeaderMixin implements Mixin {
    public int defaultLineHeight;
    public float defaultTextSize;
    public float headerAutoSizeLineExtraSpacingInPx;
    public int headerAutoSizeMaxLineOfMaxSize;
    public float headerAutoSizeMaxTextSizeInPx;
    public float headerAutoSizeMinTextSizeInPx;
    public final GlifLayout templateLayout;
    boolean autoTextSizeEnabled = false;
    public final ArrayList titlePreDrawListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.template.HeaderMixin$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ HeaderMixin this$0;
        public /* synthetic */ TextView val$titleView;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.val$titleView.getViewTreeObserver().removeOnPreDrawListener(this);
            int lineCount = this.val$titleView.getLineCount();
            HeaderMixin headerMixin = this.this$0;
            if (lineCount <= headerMixin.headerAutoSizeMaxLineOfMaxSize) {
                return true;
            }
            this.val$titleView.setTextSize(0, headerMixin.headerAutoSizeMinTextSizeInPx);
            TextView textView = this.val$titleView;
            HeaderMixin headerMixin2 = this.this$0;
            textView.setLineHeight(Math.round(headerMixin2.headerAutoSizeLineExtraSpacingInPx + headerMixin2.headerAutoSizeMinTextSizeInPx));
            this.val$titleView.invalidate();
            return false;
        }
    }

    public HeaderMixin(GlifLayout glifLayout, AttributeSet attributeSet, int i) {
        this.defaultTextSize = 0.0f;
        this.defaultLineHeight = 0;
        this.templateLayout = glifLayout;
        TypedArray typedArrayObtainStyledAttributes = glifLayout.getContext().obtainStyledAttributes(attributeSet, R$styleable.SucHeaderMixin, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(4);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(5);
        typedArrayObtainStyledAttributes.recycle();
        if (getTextView() != null) {
            this.defaultTextSize = getTextView().getTextSize();
            this.defaultLineHeight = getTextView().getLineHeight();
        }
        tryUpdateAutoTextSizeFlagWithPartnerConfig();
        if (text != null) {
            setText(text);
        }
        if (colorStateList != null) {
            setTextColor(colorStateList);
        }
    }

    public final void autoAdjustTextSize(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextSize(0, this.headerAutoSizeMaxTextSizeInPx);
        this.defaultTextSize = textView.getTextSize();
        textView.setLineHeight(Math.round(this.headerAutoSizeLineExtraSpacingInPx + this.headerAutoSizeMaxTextSizeInPx));
        this.defaultLineHeight = textView.getLineHeight();
        textView.setMaxLines(6);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$titleView = textView;
        VarHandle.storeStoreFence();
        textView.getViewTreeObserver().addOnPreDrawListener(anonymousClass1);
        this.titlePreDrawListeners.add(anonymousClass1);
    }

    public CharSequence getText() {
        TextView textView = getTextView();
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public ColorStateList getTextColor() {
        TextView textView = getTextView();
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public TextView getTextView() {
        return (TextView) this.templateLayout.findManagedViewById(R.id.suc_layout_title);
    }

    public void setAutoTextSizeEnabled(boolean z) {
        this.autoTextSizeEnabled = z;
        if (z) {
            tryUpdateAutoTextConfigWithPartnerConfig();
            if (z) {
                autoAdjustTextSize(getTextView());
                return;
            }
            return;
        }
        TextView textView = getTextView();
        if (textView == null) {
            return;
        }
        int i = 0;
        textView.setTextSize(0, this.defaultTextSize);
        textView.setLineHeight(this.defaultLineHeight);
        ArrayList arrayList = this.titlePreDrawListeners;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            textView.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) obj);
        }
        this.titlePreDrawListeners.clear();
    }

    public void setBackgroundColor(int i) {
        TextView textView = getTextView();
        if (textView != null) {
            ViewParent parent = textView.getParent();
            if (parent instanceof LinearLayout) {
                ((LinearLayout) parent).setBackgroundColor(i);
            }
        }
    }

    public void setText(int i) {
        TextView textView = getTextView();
        if (textView != null) {
            if (this.autoTextSizeEnabled) {
                autoAdjustTextSize(textView);
            }
            textView.setText(i);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        TextView textView = getTextView();
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setVisibility(int i) {
        TextView textView = getTextView();
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    public final void tryApplyPartnerCustomizationStyle() {
        GlifLayout glifLayout = this.templateLayout;
        TextView textView = (TextView) glifLayout.findManagedViewById(R.id.suc_layout_title);
        if (PartnerStyleHelper.shouldApplyPartnerResource(glifLayout)) {
            View viewFindManagedViewById = glifLayout.findManagedViewById(R.id.sud_layout_header);
            LayoutStyler.applyPartnerCustomizationExtraPaddingStyle(viewFindManagedViewById);
            if (textView != null) {
                int layoutGravity = PartnerStyleHelper.getLayoutGravity(textView.getContext());
                TextViewPartnerStyler.TextPartnerConfigs textPartnerConfigs = new TextViewPartnerStyler.TextPartnerConfigs();
                textPartnerConfigs.textColorConfig = PartnerConfig.CONFIG_HEADER_TEXT_COLOR;
                textPartnerConfigs.textLinkedColorConfig = null;
                textPartnerConfigs.textSizeConfig = PartnerConfig.CONFIG_HEADER_TEXT_SIZE;
                textPartnerConfigs.textFontFamilyConfig = PartnerConfig.CONFIG_HEADER_FONT_FAMILY;
                textPartnerConfigs.textFontWeightConfig = PartnerConfig.CONFIG_HEADER_FONT_WEIGHT;
                textPartnerConfigs.textLinkFontFamilyConfig = null;
                textPartnerConfigs.textMarginTopConfig = PartnerConfig.CONFIG_HEADER_TEXT_MARGIN_TOP;
                textPartnerConfigs.textMarginBottomConfig = PartnerConfig.CONFIG_HEADER_TEXT_MARGIN_BOTTOM;
                textPartnerConfigs.textFontVariationSettingsConfig = PartnerConfig.CONFIG_HEADER_FONT_VARIATION_SETTINGS;
                textPartnerConfigs.textGravity = layoutGravity;
                VarHandle.storeStoreFence();
                TextViewPartnerStyler.applyPartnerCustomizationStyle(textView, textPartnerConfigs);
            }
            ViewGroup viewGroup = (ViewGroup) viewFindManagedViewById;
            if (viewGroup != null) {
                Context context = viewGroup.getContext();
                viewGroup.setBackgroundColor(PartnerConfigHelper.get(context).getColor(context, PartnerConfig.CONFIG_HEADER_AREA_BACKGROUND_COLOR));
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_HEADER_CONTAINER_MARGIN_BOTTOM;
                if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f));
                        viewGroup.setLayoutParams(layoutParams);
                    }
                }
            }
        }
        tryUpdateAutoTextSizeFlagWithPartnerConfig();
        if (this.autoTextSizeEnabled) {
            autoAdjustTextSize(textView);
        }
    }

    public final void tryUpdateAutoTextConfigWithPartnerConfig() {
        Context context = this.templateLayout.getContext();
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            this.headerAutoSizeMaxTextSizeInPx = PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f);
        }
        PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE;
        if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
            this.headerAutoSizeMinTextSizeInPx = PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, 0.0f);
        }
        PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA;
        if (partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3)) {
            this.headerAutoSizeLineExtraSpacingInPx = PartnerConfigHelper.get(context).getDimension(context, partnerConfig3, 0.0f);
        }
        PartnerConfigHelper partnerConfigHelper4 = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig4 = PartnerConfig.CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE;
        if (partnerConfigHelper4.isPartnerConfigAvailable(partnerConfig4)) {
            this.headerAutoSizeMaxLineOfMaxSize = PartnerConfigHelper.get(context).getInteger(context, partnerConfig4, 0);
        }
        if (this.headerAutoSizeMaxLineOfMaxSize >= 1) {
            float f = this.headerAutoSizeMinTextSizeInPx;
            if (f > 0.0f && this.headerAutoSizeMaxTextSizeInPx >= f) {
                return;
            }
        }
        Log.w("HeaderMixin", "Invalid configs, disable auto text size.");
        this.autoTextSizeEnabled = false;
    }

    public final void tryUpdateAutoTextSizeFlagWithPartnerConfig() {
        GlifLayout glifLayout = this.templateLayout;
        Context context = glifLayout.getContext();
        if (!PartnerStyleHelper.shouldApplyPartnerResource(glifLayout)) {
            this.autoTextSizeEnabled = false;
            return;
        }
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_HEADER_AUTO_SIZE_ENABLED;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            this.autoTextSizeEnabled = PartnerConfigHelper.get(context).getBoolean(context, partnerConfig, this.autoTextSizeEnabled);
        }
        if (this.autoTextSizeEnabled) {
            tryUpdateAutoTextConfigWithPartnerConfig();
        }
    }

    public void setText(CharSequence charSequence) {
        TextView textView = getTextView();
        if (textView != null) {
            if (this.autoTextSizeEnabled) {
                autoAdjustTextSize(textView);
            }
            textView.setText(charSequence);
        }
    }
}
