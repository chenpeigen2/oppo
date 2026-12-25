package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.text.LineBreaker;
import android.graphics.text.MeasuredText;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialHKMessageView extends PictorialMessageView implements View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public double mBaseDisplayScreenWidth;
    public String mCanNotShowString;
    public String mCanShowString;
    public int mClickBtnMaxWidth;
    public TextView mClickMoreDownTextView;
    public StateListDrawable mClickMoreDrawable;
    public int mClickMoreMargin;
    public TextView mClickMoreUpTextView;
    public int mClickMoreWidth;
    public String mContentString;
    public HKPictorialWallpaperInfo mCurrentInfo;
    public TextView mDescribeContentView;
    public int mDescribeMaxLength;
    public TextView mDescribeTitleView;
    public int mFirstContentMaxWidth;
    public String mLastFontVariation;
    public int mPaddingLeftRight;
    public double mPhysicScreenWidth;
    public final PictorialMediator mPictorialMediator;

    public PictorialHKMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    private StateListDrawable getClickMoreDrawable() {
        if (this.mClickMoreDrawable == null) {
            initClickMoreBgDrawable$1();
        }
        return this.mClickMoreDrawable;
    }

    public final void applyContentView$1(PictorialWallpaperInfo pictorialWallpaperInfo) {
        this.mContentString = null;
        initClickMoreBgDrawable$1();
        if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
            this.mContentString = pictorialWallpaperInfo.getTextContent();
        }
        if (this.mFirstContentMaxWidth == 0) {
            this.mFirstContentMaxWidth = getMeasuredWidth() != 0 ? getMeasuredWidth() : this.mDescribeMaxLength;
        }
        updateTextView(pictorialWallpaperInfo);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            setVisibility(8);
            this.mContentString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (keyguardWallpaperInfo instanceof HKPictorialWallpaperInfo) {
            PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) keyguardWallpaperInfo;
            HKPictorialWallpaperInfo hKPictorialWallpaperInfo = new HKPictorialWallpaperInfo(pictorialWallpaperInfo);
            hKPictorialWallpaperInfo.setColor(pictorialWallpaperInfo.getMColor());
            hKPictorialWallpaperInfo.setImageId(pictorialWallpaperInfo.getImageId());
            hKPictorialWallpaperInfo.setGroupId(pictorialWallpaperInfo.getGroupId());
            hKPictorialWallpaperInfo.setGroupType(pictorialWallpaperInfo.getGroupType());
            hKPictorialWallpaperInfo.setFileUri(pictorialWallpaperInfo.getFileUri());
            hKPictorialWallpaperInfo.setClickText(pictorialWallpaperInfo.getClickText());
            hKPictorialWallpaperInfo.setTextTitle(pictorialWallpaperInfo.getTextTitle());
            hKPictorialWallpaperInfo.setTextContent(pictorialWallpaperInfo.getTextContent());
            hKPictorialWallpaperInfo.setWebUrl(pictorialWallpaperInfo.getWebUrl());
            hKPictorialWallpaperInfo.setDeepLink(pictorialWallpaperInfo.getDeepLink());
            hKPictorialWallpaperInfo.setInstantAppLink(pictorialWallpaperInfo.getInstantAppLink());
            hKPictorialWallpaperInfo.setFilePath(pictorialWallpaperInfo.getFilePath());
            hKPictorialWallpaperInfo.setCopyrightDesc(pictorialWallpaperInfo.getCopyrightDesc());
            hKPictorialWallpaperInfo.setTitleSize(pictorialWallpaperInfo.getTitleSize());
            hKPictorialWallpaperInfo.setTitleColor(pictorialWallpaperInfo.getTitleColor());
            hKPictorialWallpaperInfo.setContentSize(pictorialWallpaperInfo.getContentSize());
            hKPictorialWallpaperInfo.setContentColor(pictorialWallpaperInfo.getContentColor());
            hKPictorialWallpaperInfo.setMoreButtonSize(pictorialWallpaperInfo.getMoreButtonSize());
            hKPictorialWallpaperInfo.setMoreButtonColor(pictorialWallpaperInfo.getMoreButtonColor());
            hKPictorialWallpaperInfo.setMoreButtonBgRes(pictorialWallpaperInfo.getMoreButtonBgRes());
            hKPictorialWallpaperInfo.setMoreButtonBg(pictorialWallpaperInfo.getMoreButtonBg());
            hKPictorialWallpaperInfo.setMoreButtonBgRes(pictorialWallpaperInfo.getMoreButtonPressedBgRes());
            hKPictorialWallpaperInfo.setMoreButtonPressedBg(pictorialWallpaperInfo.getMoreButtonPressedBg());
            hKPictorialWallpaperInfo.setMoreButtonMarginLeft(pictorialWallpaperInfo.getMoreButtonMarginLeft());
            hKPictorialWallpaperInfo.setNextWallpaper(pictorialWallpaperInfo.getPreloadWallpaper());
            hKPictorialWallpaperInfo.setWallpaperDrawable(pictorialWallpaperInfo.getWallpaperDrawable());
            hKPictorialWallpaperInfo.setClickDetailIntent(pictorialWallpaperInfo.getClickDetailIntent());
            hKPictorialWallpaperInfo.setSourceName(pictorialWallpaperInfo.getSourceName());
            if (pictorialWallpaperInfo instanceof HKPictorialWallpaperInfo) {
                HKPictorialWallpaperInfo hKPictorialWallpaperInfo2 = (HKPictorialWallpaperInfo) pictorialWallpaperInfo;
                hKPictorialWallpaperInfo.setNeedPWD(hKPictorialWallpaperInfo2.getNeedPWD());
                hKPictorialWallpaperInfo.setUuid(hKPictorialWallpaperInfo2.getUuid());
                hKPictorialWallpaperInfo.setIsValidWallpaper(hKPictorialWallpaperInfo2.getIsValidWallpaper());
            }
            if (!hKPictorialWallpaperInfo.isPictorialType()) {
                setVisibility(8);
                this.mContentString = null;
                this.mCurrentInfo = null;
            } else if (PictorialUtils.isSameImage(hKPictorialWallpaperInfo, this.mCurrentInfo)) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("PictorialHKMessageView", "applyWallpaperChange is same info, no need to update!");
                }
            } else {
                this.mCurrentInfo = hKPictorialWallpaperInfo;
                setVisibility(0);
                applyContentView$1(hKPictorialWallpaperInfo);
            }
        }
    }

    public final void initClickMoreBgDrawable$1() {
        if (this.mCurrentInfo == null) {
            return;
        }
        this.mClickMoreDrawable = new StateListDrawable();
        Drawable drawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.kg_hk_more_bg);
        Drawable drawable2 = ((LinearLayout) this).mContext.getDrawable(R.drawable.kg_hk_more_bg);
        if (drawable == null || drawable2 == null) {
            return;
        }
        this.mClickMoreDrawable.addState(new int[]{android.R.attr.state_pressed}, drawable2);
        this.mClickMoreDrawable.addState(new int[]{-16842919}, drawable);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (getAlpha() != 1.0f) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHKMessageView", "isForbidClick : alpha is not 1, return");
            }
        } else {
            if (!this.mPictorialMediator.isKeyguardOccluded()) {
                HKPictorialWallpaperInfo hKPictorialWallpaperInfo = this.mCurrentInfo;
                if (hKPictorialWallpaperInfo == null || hKPictorialWallpaperInfo.getClickDetailIntent() == null || TextUtils.isEmpty(this.mContentString)) {
                    return;
                }
                Intent clickDetailIntent = this.mCurrentInfo.getClickDetailIntent();
                clickDetailIntent.putExtra("click_action", "more");
                this.mPictorialMediator.notifyPictorialFinish();
                clickDetailIntent.addFlags(268435456);
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("PictorialHKMessageView", "mCurrentInfo needPullUpPwd = " + this.mCurrentInfo.getNeedPWD());
                }
                if (this.mCurrentInfo.getNeedPWD()) {
                    this.mActivityStarter.startActivity(clickDetailIntent, true);
                } else {
                    getContext().startActivityAsUser(clickDetailIntent, ActivityOptions.makeCustomAnimation(getContext(), 0, 0).toBundle(), new UserHandle(-2));
                }
                this.mPictorialMediator.clickDetail(this.mCurrentInfo, this.mCurrentInfo.getClickDetailIntent().getIntExtra("type", -1));
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHKMessageView", "isForbidClick : isOccluded state, return");
            }
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialHKMessageView", "clickDetail : isForbidClick, return");
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (fontVariationSettings == null) {
            this.mDescribeContentView.setFontVariationSettings(null);
            this.mDescribeTitleView.setFontVariationSettings(null);
            this.mClickMoreUpTextView.setFontVariationSettings(null);
            this.mClickMoreDownTextView.setFontVariationSettings(null);
            return;
        }
        if (fontVariationSettings.equals(this.mLastFontVariation)) {
            return;
        }
        this.mLastFontVariation = fontVariationSettings;
        this.mDescribeContentView.setFontVariationSettings(fontVariationSettings);
        this.mDescribeTitleView.setFontVariationSettings(fontVariationSettings);
        this.mClickMoreUpTextView.setFontVariationSettings(fontVariationSettings);
        this.mClickMoreDownTextView.setFontVariationSettings(fontVariationSettings);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mDescribeContentView = (TextView) findViewById(R.id.tv_describe_content);
        this.mDescribeTitleView = (TextView) findViewById(R.id.tv_describe_title);
        this.mClickMoreUpTextView = (TextView) findViewById(R.id.click_more_text1);
        this.mClickMoreDownTextView = (TextView) findViewById(R.id.click_more_text2);
        Resources resources = getContext().getResources();
        this.mClickMoreMargin = (int) resources.getDimension(R.dimen.kgd_pictorial_click_more_view_margin_start);
        this.mPaddingLeftRight = (int) resources.getDimension(R.dimen.kg_hk_more_padding_left);
        this.mClickBtnMaxWidth = (int) resources.getDimension(R.dimen.kgd_pictorial_hk_more_button_max_width);
        this.mBaseDisplayScreenWidth = ScreenSizeHelper.getInstance(getContext()).getBaseDisplayWidthSize();
        this.mPhysicScreenWidth = ScreenSizeHelper.getInstance(getContext()).getStableDisplayWidthSize(((LinearLayout) this).mContext);
        this.mDescribeMaxLength = (int) this.mBaseDisplayScreenWidth;
        TextView textView = this.mDescribeContentView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.mDescribeTitleView;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.mClickMoreUpTextView;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        TextView textView4 = this.mClickMoreDownTextView;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        HKPictorialWallpaperInfo hKPictorialWallpaperInfo = this.mCurrentInfo;
        if (hKPictorialWallpaperInfo != null) {
            applyContentView$1(hKPictorialWallpaperInfo);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void setOnFingprint(boolean z) {
        updateTextView(this.mCurrentInfo);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void setTipsWidth(int i) {
        this.mFirstContentMaxWidth = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (PictorialUtils.hasWorkProfile()) {
            super.setVisibility(8);
            return;
        }
        if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isSupportPictorialTips()) {
            super.setVisibility(8);
            return;
        }
        HKPictorialWallpaperInfo hKPictorialWallpaperInfo = this.mCurrentInfo;
        if (hKPictorialWallpaperInfo == null) {
            super.setVisibility(8);
        } else if (hKPictorialWallpaperInfo.isPictorialType()) {
            super.setVisibility(i);
        } else {
            super.setVisibility(8);
        }
    }

    public final void updateTextView(PictorialWallpaperInfo pictorialWallpaperInfo) {
        this.mDescribeContentView.setVisibility(8);
        this.mDescribeTitleView.setVisibility(8);
        this.mClickMoreUpTextView.setVisibility(8);
        this.mClickMoreDownTextView.setVisibility(8);
        String str = this.mContentString;
        float f = this.mFirstContentMaxWidth;
        if (TextUtils.isEmpty(str)) {
            this.mCanShowString = null;
            this.mCanNotShowString = null;
        } else {
            MeasuredText measuredTextBuild = new MeasuredText.Builder(str.toCharArray()).appendStyleRun(this.mDescribeContentView.getPaint(), str.length(), false).build();
            LineBreaker lineBreakerBuild = new LineBreaker.Builder().setBreakStrategy(this.mDescribeContentView.getBreakStrategy()).setHyphenationFrequency(this.mDescribeContentView.getHyphenationFrequency()).build();
            LineBreaker.ParagraphConstraints paragraphConstraints = new LineBreaker.ParagraphConstraints();
            paragraphConstraints.setWidth(f);
            LineBreaker.Result resultComputeLineBreaks = lineBreakerBuild.computeLineBreaks(measuredTextBuild, paragraphConstraints, 0);
            if (resultComputeLineBreaks.getLineCount() <= 1) {
                this.mCanShowString = str;
                this.mCanNotShowString = null;
            } else {
                int lineBreakOffset = resultComputeLineBreaks.getLineBreakOffset(0);
                this.mCanShowString = str.substring(0, lineBreakOffset).trim();
                this.mCanNotShowString = str.substring(lineBreakOffset).trim();
            }
        }
        if (TextUtils.isEmpty(this.mCanShowString)) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHKMessageView", "mCanShowString is null do nothing");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialHKMessageView", "show content : " + this.mCanShowString + ";show next line : " + this.mCanNotShowString);
        }
        TextView textView = this.mClickMoreUpTextView;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        this.mClickMoreDownTextView.setTypeface(typeface);
        this.mDescribeContentView.setVisibility(0);
        this.mDescribeContentView.setText(this.mContentString);
        int iMeasureText = (int) this.mDescribeContentView.getPaint().measureText(this.mCanShowString);
        String clickText = pictorialWallpaperInfo.getClickText();
        this.mClickMoreWidth = 0;
        if (!TextUtils.isEmpty(clickText)) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialHKMessageView", "clickText : " + clickText);
            }
            this.mClickMoreWidth = Math.min(((int) (((this.mPhysicScreenWidth / this.mBaseDisplayScreenWidth) * this.mClickMoreUpTextView.getPaint().measureText(clickText)) + (this.mPaddingLeftRight * 2))) + 1, this.mClickBtnMaxWidth) + this.mClickMoreMargin;
        } else if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialHKMessageView", "clickText : is null");
        }
        if (this.mClickMoreWidth > 0) {
            if (!TextUtils.isEmpty(this.mCanNotShowString) || iMeasureText + this.mClickMoreWidth >= this.mFirstContentMaxWidth) {
                if (!TextUtils.isEmpty(this.mCanNotShowString)) {
                    this.mDescribeTitleView.setMaxWidth(this.mFirstContentMaxWidth - this.mClickMoreWidth);
                }
                this.mClickMoreDownTextView.setBackground(getClickMoreDrawable());
                this.mClickMoreDownTextView.setText(clickText);
                this.mClickMoreDownTextView.setVisibility(0);
            } else {
                this.mClickMoreUpTextView.setBackground(getClickMoreDrawable());
                this.mClickMoreUpTextView.setText(clickText);
                this.mClickMoreUpTextView.setVisibility(0);
            }
        }
        this.mDescribeContentView.setVisibility(0);
        this.mDescribeContentView.setText(this.mCanShowString);
        boolean zIsEmpty = TextUtils.isEmpty(this.mCanNotShowString);
        TextView textView2 = this.mDescribeTitleView;
        if (zIsEmpty) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            this.mDescribeTitleView.setText(this.mCanNotShowString);
        }
    }

    public PictorialHKMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public PictorialHKMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
