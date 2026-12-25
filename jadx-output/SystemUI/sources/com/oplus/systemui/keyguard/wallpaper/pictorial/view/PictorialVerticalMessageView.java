package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.VerticalPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialVerticalMessageView extends PictorialMessageView implements View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public double mBaseDisplayScreenWidth;
    public int mClickMoreMargin;
    public TextView mClickMoreTextView;
    public int mClickMoreWidth;
    public String mContentString;
    public VerticalPictorialWallpaperInfo mCurrentInfo;
    public TextView mDescribeContentView;
    public int mDescribeMaxLength;
    public TextView mDescribeTitleView;
    public int mFirstContentMaxWidth;
    public boolean mIsOnFingprint;
    public String mLastFontVariation;
    public int mPaddingLeftRight;
    public double mPhysicScreenWidth;
    public final PictorialMediator mPictorialMediator;
    public String mTitleString;

    public PictorialVerticalMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mIsOnFingprint = false;
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    public final void applyContentView$2(VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo) throws Resources.NotFoundException {
        Drawable drawable = null;
        this.mTitleString = null;
        this.mContentString = null;
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTextTitle())) {
            this.mTitleString = verticalPictorialWallpaperInfo.getTextTitle();
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTextContent())) {
            this.mContentString = verticalPictorialWallpaperInfo.getTextContent();
        }
        this.mDescribeContentView.setTextSize(0, getResources().getDimensionPixelSize(this.mIsOnFingprint ? R.dimen.kgd_pictorial_glance_content_size : R.dimen.kgd_pictorial_glance_content_small_size));
        this.mDescribeContentView.setVisibility(8);
        this.mDescribeTitleView.setVisibility(8);
        this.mClickMoreTextView.setVisibility(8);
        if (!TextUtils.isEmpty(this.mContentString)) {
            KgdLogUtil.i("PictorialVerticalMessageView", "mContentString exist");
            this.mDescribeContentView.setVisibility(0);
            this.mDescribeContentView.setText(this.mContentString);
        }
        if (TextUtils.isEmpty(this.mTitleString)) {
            return;
        }
        this.mDescribeTitleView.setVisibility(0);
        this.mDescribeTitleView.setText(this.mTitleString);
        int contentType = verticalPictorialWallpaperInfo.getContentType();
        KeyguardVFXController$$ExternalSyntheticOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(contentType, "mTitleString exist; content type = ", ",mTitleString = "), this.mTitleString, "PictorialVerticalMessageView");
        if (contentType == 0) {
            drawable = getResources().getDrawable(R.drawable.ic_article_icon, null);
        } else if (contentType == 1) {
            drawable = getResources().getDrawable(R.drawable.ic_video_icon, null);
        } else if (contentType == 2) {
            drawable = getResources().getDrawable(R.drawable.ic_featured_icon, null);
        } else if (contentType == 3) {
            drawable = getResources().getDrawable(R.drawable.ic_survey_icon, null);
        }
        if (drawable != null) {
            drawable.setAlpha(ThemeUtilsKt.OPACITY_55);
            TextView textView = this.mDescribeTitleView;
            int contentTypeColor = verticalPictorialWallpaperInfo.getContentTypeColor();
            int contentTypeMargin = verticalPictorialWallpaperInfo.getContentTypeMargin();
            if (textView != null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                drawable.setTint(contentTypeColor);
                drawable.setBounds(contentTypeMargin, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                textView.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
            }
        }
        if (verticalPictorialWallpaperInfo.getClickDetailIntent() == null || TextUtils.isEmpty(verticalPictorialWallpaperInfo.getClickText())) {
            StringBuilder sb = new StringBuilder("detail Intent is ");
            sb.append(verticalPictorialWallpaperInfo.getClickDetailIntent() == null ? "null" : "not null");
            sb.append(",Click Text ");
            sb.append(verticalPictorialWallpaperInfo.getClickText() == null ? " is null" : " not null");
            KgdLogUtil.w("PictorialVerticalMessageView", sb.toString());
            this.mClickMoreTextView.setVisibility(8);
            this.mClickMoreWidth = 0;
        } else {
            FocusModeSettingsObserver focusModeSettingsObserver = FocusModeSettingsObserver.getsInstance();
            getContext();
            if (focusModeSettingsObserver.mIsFocusMode) {
                KgdLogUtil.w("PictorialVerticalMessageView", "gone for other FocusMode");
                this.mClickMoreTextView.setVisibility(8);
                this.mClickMoreWidth = 0;
            } else {
                this.mClickMoreTextView.setVisibility(0);
                this.mClickMoreTextView.setText(verticalPictorialWallpaperInfo.getClickText());
                if (this.mBaseDisplayScreenWidth >= 1080.0d) {
                    this.mBaseDisplayScreenWidth = 1080.0d;
                }
                this.mClickMoreWidth = (int) (((this.mPhysicScreenWidth / this.mBaseDisplayScreenWidth) * this.mClickMoreTextView.getPaint().measureText(verticalPictorialWallpaperInfo.getClickText())) + (this.mPaddingLeftRight * 2));
            }
        }
        this.mFirstContentMaxWidth = getMeasuredWidth() != 0 ? getMeasuredWidth() : this.mDescribeMaxLength;
        if (this.mClickMoreTextView.getVisibility() == 0) {
            this.mFirstContentMaxWidth = (this.mFirstContentMaxWidth - this.mClickMoreWidth) - this.mClickMoreMargin;
        }
        ((LinearLayout.LayoutParams) this.mDescribeTitleView.getLayoutParams()).width = -2;
        this.mDescribeTitleView.setMaxWidth(this.mFirstContentMaxWidth);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) throws Resources.NotFoundException {
        if (keyguardWallpaperInfo == null) {
            KgdLogUtil.i("PictorialVerticalMessageView", "wallpaperInfo is null");
            setVisibility(8);
            this.mContentString = null;
            this.mTitleString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (!(keyguardWallpaperInfo instanceof VerticalPictorialWallpaperInfo)) {
            KgdLogUtil.i("PictorialVerticalMessageView", "wallpaperInfo is not VerticalPictorialWallpaperInfo");
            return;
        }
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = new VerticalPictorialWallpaperInfo((VerticalPictorialWallpaperInfo) keyguardWallpaperInfo);
        if (!verticalPictorialWallpaperInfo.isPictorialType()) {
            KgdLogUtil.i("PictorialVerticalMessageView", "setGoneAndClearState is not pictorialType!");
            setVisibility(8);
            this.mContentString = null;
            this.mTitleString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (PictorialUtils.isSameImage(verticalPictorialWallpaperInfo, this.mCurrentInfo)) {
            KgdLogUtil.i("PictorialVerticalMessageView", "applyWallpaperChange is same info, no need to update!");
            return;
        }
        this.mCurrentInfo = verticalPictorialWallpaperInfo;
        KgdLogUtil.i("PictorialVerticalMessageView", "show vertical messageview");
        setVisibility(0);
        applyContentView$2(verticalPictorialWallpaperInfo);
    }

    public final void clickDetail$2(int i) {
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo;
        if (getAlpha() != 1.0f) {
            KgdLogUtil.i("PictorialVerticalMessageView", "isForbidClick : alpha is not 1, return");
        } else {
            if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isKeyguardOccluded()) {
                if (TextUtils.isEmpty(this.mContentString) || TextUtils.isEmpty(this.mTitleString) || (verticalPictorialWallpaperInfo = this.mCurrentInfo) == null || i < 0 || verticalPictorialWallpaperInfo.getClickDetailIntent() == null) {
                    return;
                }
                Intent clickDetailIntent = this.mCurrentInfo.getClickDetailIntent();
                this.mPictorialMediator.notifyPictorialFinish();
                clickDetailIntent.putExtra("peekSource", "cta");
                OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(i, "Glance_Nudge", new StringBuilder("peek_source = "));
                clickDetailIntent.putExtra("peek_source", i);
                clickDetailIntent.addFlags(32768);
                PictorialUtils.seePictorialDetails(getContext(), clickDetailIntent, this.mActivityStarter);
                this.mPictorialMediator.clickDetail(this.mCurrentInfo, this.mCurrentInfo.getClickDetailIntent().getIntExtra("type", -1));
                return;
            }
            KgdLogUtil.i("PictorialVerticalMessageView", "isForbidClick : isOccluded state, return");
        }
        KgdLogUtil.i("PictorialVerticalMessageView", "clickDetail : isForbidClick, return");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == null) {
            return;
        }
        if (view == this.mDescribeTitleView) {
            clickDetail$2(3);
        } else if (view == this.mDescribeContentView) {
            clickDetail$2(4);
        } else {
            clickDetail$2(5);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (fontVariationSettings == null) {
            this.mDescribeContentView.setFontVariationSettings(null);
            this.mDescribeTitleView.setFontVariationSettings(null);
            this.mClickMoreTextView.setFontVariationSettings(null);
        } else {
            if (fontVariationSettings.equals(this.mLastFontVariation)) {
                return;
            }
            this.mLastFontVariation = fontVariationSettings;
            this.mDescribeContentView.setFontVariationSettings(fontVariationSettings);
            this.mDescribeTitleView.setFontVariationSettings(fontVariationSettings);
            this.mClickMoreTextView.setFontVariationSettings(fontVariationSettings);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mDescribeContentView = (TextView) findViewById(R.id.tv_describe_content);
        this.mDescribeTitleView = (TextView) findViewById(R.id.tv_describe_title);
        this.mClickMoreTextView = (TextView) findViewById(R.id.click_more_text);
        this.mClickMoreTextView.setOnClickListener(this);
        this.mDescribeTitleView.setOnClickListener(this);
        this.mDescribeContentView.setOnClickListener(this);
        Resources resources = getContext().getResources();
        this.mClickMoreMargin = (int) resources.getDimension(R.dimen.kgd_pictorial_click_more_view_margin_start);
        this.mPaddingLeftRight = (int) resources.getDimension(R.dimen.kgd_pictorial_click_more_padding_left_right);
        this.mBaseDisplayScreenWidth = ScreenSizeHelper.getInstance(getContext()).getBaseDisplayWidthSize();
        this.mPhysicScreenWidth = ScreenSizeHelper.getInstance(getContext()).getStableDisplayWidthSize(((LinearLayout) this).mContext);
        this.mDescribeMaxLength = (int) this.mBaseDisplayScreenWidth;
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = this.mCurrentInfo;
        if (verticalPictorialWallpaperInfo != null) {
            applyContentView$2(verticalPictorialWallpaperInfo);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void setOnFingprint(boolean z) {
        this.mIsOnFingprint = z;
        this.mDescribeContentView.setTextSize(0, getResources().getDimensionPixelSize(this.mIsOnFingprint ? R.dimen.kgd_pictorial_glance_content_size : R.dimen.kgd_pictorial_glance_content_small_size));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (PictorialUtils.hasWorkProfile()) {
            super.setVisibility(8);
            return;
        }
        if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isSupportPictorialTips()) {
            super.setVisibility(8);
            KgdLogUtil.i("PictorialVerticalMessageView", "do not show pictorial message, not support");
            return;
        }
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = this.mCurrentInfo;
        if (verticalPictorialWallpaperInfo == null) {
            super.setVisibility(8);
            KgdLogUtil.i("PictorialVerticalMessageView", "do not show pictorial message, mCurrentInfo == null");
        } else if (verticalPictorialWallpaperInfo.isPictorialType()) {
            super.setVisibility(i);
        } else {
            super.setVisibility(8);
            KgdLogUtil.i("PictorialVerticalMessageView", "do not show pictorial message, pictorialType fail");
        }
    }

    public PictorialVerticalMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public PictorialVerticalMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
