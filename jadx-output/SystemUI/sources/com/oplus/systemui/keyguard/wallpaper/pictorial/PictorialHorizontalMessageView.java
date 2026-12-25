package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.SystemProperties;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.util.ChangeTextSizeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.TextShadowUtils;
import com.oplusos.systemui.common.utils.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialHorizontalMessageView extends PictorialMessageView implements View.OnClickListener, ColorChangeCallback {
    public int mAdTagMargin;
    public TextView mAdTagTextView;
    public double mBaseDisplayScreenWidth;
    public StateListDrawable mClickMoreDrawable;
    public int mClickMoreMargin;
    public TextView mClickMoreTextView;
    public int mClickMoreWidth;
    public String mContentString;
    public int mCurrDescribeContentColor;
    public int mCurrSceneDefaultTextColor;
    public PictorialWallpaperInfo mCurrentInfo;
    public int mDescribeMaxLength;
    public int mFirstContentMaxWidth;
    public String mLastFontVariation;
    public int mPaddingLeftRight;
    public double mPhysicScreenWidth;
    public String mSpace;
    public TextView mTvDescribeContent;

    public PictorialHorizontalMessageView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        int color = getResources().getColor(R.color.kgd_bottom_text_light_color, ((LinearLayout) this).mContext.getTheme());
        this.mCurrSceneDefaultTextColor = color;
        this.mCurrDescribeContentColor = color;
    }

    private StateListDrawable getClickMoreDrawable() {
        if (this.mClickMoreDrawable == null) {
            initClickMoreBgDrawable();
        }
        return this.mClickMoreDrawable;
    }

    public void applyContentView(PictorialWallpaperInfo pictorialWallpaperInfo) {
        initClickMoreBgDrawable();
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextTitle())) {
            sb.append(pictorialWallpaperInfo.getTextTitle());
            sb.append(this.mSpace);
        }
        if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
            sb.append(pictorialWallpaperInfo.getTextContent());
        }
        this.mTvDescribeContent.setTextColor(pictorialWallpaperInfo.getContentColor());
        this.mTvDescribeContent.setTextSize(0, ChangeTextSizeUtil.getG3FontSize(pictorialWallpaperInfo.getContentSize(), getResources().getConfiguration().fontScale));
        this.mClickMoreTextView.setTextColor(pictorialWallpaperInfo.getMoreButtonColor());
        this.mClickMoreTextView.setTextSize(0, ChangeTextSizeUtil.getG3FontSize(pictorialWallpaperInfo.getMoreButtonSize(), getResources().getConfiguration().fontScale));
        this.mClickMoreTextView.setBackground(getClickMoreDrawable());
        String string = sb.toString();
        this.mTvDescribeContent.setVisibility(8);
        TextView textView = this.mAdTagTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.mClickMoreTextView.setVisibility(8);
        if (TextUtils.isEmpty(string)) {
            this.mContentString = null;
            return;
        }
        this.mContentString = string;
        if (this.mAdTagTextView != null) {
            StringBuilder sb2 = PictorialUtils.sStringBuilder;
            if ((pictorialWallpaperInfo.getGroupType() == 1 || pictorialWallpaperInfo.getGroupType() == 2) && !TextUtils.isEmpty(pictorialWallpaperInfo.getCopyrightDesc())) {
                this.mAdTagTextView.setVisibility(0);
                this.mAdTagTextView.setText(pictorialWallpaperInfo.getCopyrightDesc());
            } else {
                this.mAdTagTextView.setVisibility(8);
            }
        }
        setDescribeText(pictorialWallpaperInfo);
        updateViewsLp(pictorialWallpaperInfo);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            setVisibility(8);
            this.mTvDescribeContent.setVisibility(8);
            this.mContentString = null;
            this.mCurrentInfo = null;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "show horialzontal messageview return wallpaperInfo null");
                return;
            }
            return;
        }
        if (!(keyguardWallpaperInfo instanceof PictorialWallpaperInfo)) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "show horialzontal messageview return not pictorial");
                return;
            }
            return;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = new PictorialWallpaperInfo((PictorialWallpaperInfo) keyguardWallpaperInfo);
        if (!pictorialWallpaperInfo.isPictorialType()) {
            setVisibility(8);
            this.mTvDescribeContent.setVisibility(8);
            this.mContentString = null;
            this.mCurrentInfo = null;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "show horialzontal messageview return not pictorial type");
                return;
            }
            return;
        }
        if (PictorialUtils.isSameImage(pictorialWallpaperInfo, this.mCurrentInfo)) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "applyWallpaperChange is same info, no need to update!");
            }
        } else {
            this.mCurrentInfo = pictorialWallpaperInfo;
            setVisibility(0);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "show horialzontal messageview");
            }
            applyContentView(pictorialWallpaperInfo);
        }
    }

    public final void clickDetail() {
        if (getAlpha() != 1.0f) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "isForbidClick : alpha is not 1, return");
            }
        } else {
            if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isKeyguardOccluded()) {
                PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
                if (pictorialWallpaperInfo == null || pictorialWallpaperInfo.getClickDetailIntent() == null) {
                    return;
                }
                Intent clickDetailIntent = this.mCurrentInfo.getClickDetailIntent();
                clickDetailIntent.putExtra("click_action", "more");
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).notifyPictorialFinish();
                PictorialUtils.seePictorialDetails(getContext(), clickDetailIntent, (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class));
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).clickDetail(this.mCurrentInfo, this.mCurrentInfo.getClickDetailIntent().getIntExtra("type", -1));
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).brightBottomTxtClick(this.mCurrentInfo);
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "isForbidClick : isOccluded state, return");
            }
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialHorizontalMessageView", "clickDetail : isForbidClick, return");
        }
    }

    public final SpannableString getContentSpannableString(String str) {
        if (this.mCurrentInfo != null && !TextUtils.isEmpty(str)) {
            int length = str.length();
            SpannableString spannableString = new SpannableString(str);
            String textTitle = this.mCurrentInfo.getTextTitle();
            if (!TextUtils.isEmpty(textTitle)) {
                int titleColor = this.mCurrentInfo.getTitleColor();
                if (titleColor == -1) {
                    titleColor = this.mCurrSceneDefaultTextColor;
                }
                this.mCurrDescribeContentColor = titleColor;
                spannableString.setSpan(new ForegroundColorSpan(titleColor), 0, Math.min(textTitle.length(), length), 17);
                spannableString.setSpan(new AbsoluteSizeSpan((int) ChangeTextSizeUtil.getG3FontSize(this.mCurrentInfo.getTitleSize(), getResources().getConfiguration().fontScale)), 0, Math.min(textTitle.length(), length), 17);
            }
            return spannableString;
        }
        return new SpannableString("");
    }

    public final void initClickMoreBgDrawable() {
        if (this.mCurrentInfo == null) {
            return;
        }
        this.mClickMoreDrawable = new StateListDrawable();
        Drawable moreButtonBg = this.mCurrentInfo.getMoreButtonBg();
        Drawable moreButtonPressedBg = this.mCurrentInfo.getMoreButtonPressedBg();
        if (moreButtonBg == null || moreButtonPressedBg == null) {
            return;
        }
        this.mClickMoreDrawable.addState(new int[]{android.R.attr.state_pressed}, moreButtonPressedBg);
        this.mClickMoreDrawable.addState(new int[]{-16842919}, moreButtonBg);
    }

    public void initViews() {
        this.mAdTagTextView = (TextView) findViewById(R.id.ad_tag_text);
        TextView textView = (TextView) findViewById(R.id.tv_describe_content);
        this.mTvDescribeContent = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(R.id.click_more_text);
        this.mClickMoreTextView = textView2;
        textView2.setOnClickListener(this);
        ChangeTextSizeUtil.adaptG3FontSize(this.mAdTagTextView);
        ChangeTextSizeUtil.adaptG3FontSize(this.mTvDescribeContent);
        ChangeTextSizeUtil.adaptG3FontSize(this.mClickMoreTextView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().addColorChangeCallback(this);
    }

    public void onClick(View view) {
        if (view != null && view.getId() == R.id.click_more_text) {
            clickDetail();
        }
    }

    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        if (z) {
            this.mCurrSceneDefaultTextColor = getResources().getColor(R.color.kgd_bottom_text_dark_color, ((LinearLayout) this).mContext.getTheme());
        } else {
            this.mCurrSceneDefaultTextColor = getResources().getColor(R.color.kgd_bottom_text_light_color, ((LinearLayout) this).mContext.getTheme());
        }
        this.mTvDescribeContent.setText(getContentSpannableString(this.mContentString));
        Drawable[] compoundDrawablesRelative = this.mClickMoreTextView.getCompoundDrawablesRelative();
        Drawable drawable = compoundDrawablesRelative[0];
        if (drawable != null) {
            drawable.setTint(this.mCurrDescribeContentColor);
            this.mClickMoreTextView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
        }
        TextShadowUtils.setInverseColorTextShadow(this.mTvDescribeContent, z);
        TextShadowUtils.setInverseColorTextShadow(this.mClickMoreTextView, z);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (fontVariationSettings == null) {
            TextView textView = this.mAdTagTextView;
            if (textView != null) {
                textView.setFontVariationSettings(null);
            }
            this.mTvDescribeContent.setFontVariationSettings(null);
            this.mClickMoreTextView.setFontVariationSettings(null);
            return;
        }
        if (fontVariationSettings.equals(this.mLastFontVariation)) {
            return;
        }
        this.mLastFontVariation = fontVariationSettings;
        TextView textView2 = this.mAdTagTextView;
        if (textView2 != null) {
            textView2.setFontVariationSettings(fontVariationSettings);
        }
        this.mTvDescribeContent.setFontVariationSettings(fontVariationSettings);
        this.mClickMoreTextView.setFontVariationSettings(fontVariationSettings);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().removeColorChangeCallback(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        initViews();
        Resources resources = getContext().getResources();
        this.mClickMoreMargin = (int) resources.getDimension(R.dimen.kgd_pictorial_click_more_view_margin_start);
        this.mPaddingLeftRight = (int) resources.getDimension(R.dimen.kgd_pictorial_click_more_padding_left_right);
        this.mAdTagMargin = (int) resources.getDimension(R.dimen.kgd_pictorial_message_ad_margin_end);
        this.mSpace = ((LinearLayout) this).mContext.getString(R.string.kgd_pictorial_space);
        this.mBaseDisplayScreenWidth = ScreenSizeHelper.getInstance(((LinearLayout) this).mContext).getBaseDisplayWidthSize();
        this.mPhysicScreenWidth = ScreenSizeHelper.getInstance(((LinearLayout) this).mContext).getStableDisplayWidthSize(((LinearLayout) this).mContext);
        this.mDescribeMaxLength = (int) this.mBaseDisplayScreenWidth;
        Resources resources2 = getContext().getResources();
        try {
            if (Integer.parseInt(SystemProperties.get("persist.vendor.fingerprint.optical.iconlocation")) < 278) {
                this.mTvDescribeContent.setTextSize(0, resources2.getDimension(R.dimen.kgd_pictorial_text_size_small));
            }
        } catch (Exception unused) {
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
        if (pictorialWallpaperInfo != null) {
            applyContentView(pictorialWallpaperInfo);
        }
    }

    public void setDescribeText(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (TextUtils.isEmpty(this.mContentString) || pictorialWallpaperInfo == null) {
            return;
        }
        this.mTvDescribeContent.setVisibility(0);
        TextPaint paint = this.mTvDescribeContent.getPaint();
        TextView textView = this.mTvDescribeContent;
        if (paint == null) {
            textView.setVisibility(8);
            KgdLogUtil.w("PictorialHorizontalMessageView", "text paint is null, why?");
        } else {
            paint.setTextSize(textView.getTextSize());
            this.mTvDescribeContent.setText(getContentSpannableString(this.mContentString));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isSupportPictorialTips()) {
            super.setVisibility(8);
            return;
        }
        if (OplusSceneModeObserver.Companion.getInstance(((LinearLayout) this).mContext).isInBrickMode) {
            super.setVisibility(8);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHorizontalMessageView", "do not show pictorial message as in brick mode");
                return;
            }
            return;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
        if (pictorialWallpaperInfo == null) {
            super.setVisibility(8);
        } else if (pictorialWallpaperInfo.isPictorialType()) {
            super.setVisibility(i);
        } else {
            super.setVisibility(8);
        }
    }

    public void updateViewsLp(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        if (pictorialWallpaperInfo.getClickDetailIntent() == null || TextUtils.isEmpty(pictorialWallpaperInfo.getClickText())) {
            StringBuilder sb = new StringBuilder("detail Intent is ");
            sb.append(pictorialWallpaperInfo.getClickDetailIntent() == null ? "null" : "not null");
            sb.append(",Click Text ");
            sb.append(pictorialWallpaperInfo.getClickText() == null ? " is null" : " not null");
            KgdLogUtil.w("PictorialHorizontalMessageView", sb.toString());
            this.mClickMoreTextView.setVisibility(8);
            this.mClickMoreWidth = 0;
        } else {
            int intExtra = pictorialWallpaperInfo.getClickDetailIntent().getIntExtra("type", -1);
            if (((intExtra == 3 || intExtra == 2) && Util.isChildrenOrStudyCenterMode()) || FocusModeSettingsObserver.getsInstance().mIsFocusMode) {
                KgdLogUtil.w("PictorialHorizontalMessageView", "gone for other reason");
                this.mClickMoreTextView.setVisibility(8);
                this.mClickMoreWidth = 0;
            } else {
                this.mClickMoreTextView.setVisibility(0);
                this.mClickMoreTextView.setText(pictorialWallpaperInfo.getClickText());
                if (this.mBaseDisplayScreenWidth >= 1080.0d) {
                    this.mBaseDisplayScreenWidth = 1080.0d;
                }
                this.mClickMoreWidth = (int) (((this.mPhysicScreenWidth / this.mBaseDisplayScreenWidth) * this.mClickMoreTextView.getPaint().measureText(pictorialWallpaperInfo.getClickText())) + (this.mPaddingLeftRight * 2));
            }
        }
        this.mFirstContentMaxWidth = getMeasuredWidth() != 0 ? getMeasuredWidth() : this.mDescribeMaxLength;
        TextView textView = this.mAdTagTextView;
        if (textView != null && textView.getVisibility() == 0) {
            this.mFirstContentMaxWidth = (this.mFirstContentMaxWidth - this.mAdTagMargin) - this.mAdTagTextView.getMeasuredWidth();
        }
        if (this.mClickMoreTextView.getVisibility() == 0) {
            this.mFirstContentMaxWidth = (this.mFirstContentMaxWidth - this.mClickMoreWidth) - this.mClickMoreMargin;
        }
        ((LinearLayout.LayoutParams) this.mTvDescribeContent.getLayoutParams()).width = -2;
        this.mTvDescribeContent.setMaxWidth(this.mFirstContentMaxWidth);
    }

    public PictorialHorizontalMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public PictorialHorizontalMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public PictorialHorizontalMessageView(Context context) {
        this(context, null);
    }
}
