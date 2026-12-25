package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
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
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.VerticalPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialLHVerticalMessageView extends PictorialMessageView implements View.OnClickListener {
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

    public PictorialLHVerticalMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mIsOnFingprint = false;
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    public final void applyContentView$1(VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo) {
        this.mTitleString = null;
        this.mContentString = null;
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getSourceName())) {
            this.mTitleString = verticalPictorialWallpaperInfo.getSourceName();
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTextContent())) {
            this.mContentString = verticalPictorialWallpaperInfo.getTextContent();
        }
        this.mDescribeContentView.setTextSize(0, getResources().getDimensionPixelSize(this.mIsOnFingprint ? R.dimen.kgd_pictorial_glance_content_size : R.dimen.kgd_pictorial_glance_content_small_size));
        this.mDescribeContentView.setVisibility(8);
        this.mDescribeTitleView.setVisibility(8);
        this.mClickMoreTextView.setVisibility(8);
        if (!TextUtils.isEmpty(this.mContentString)) {
            this.mDescribeContentView.setVisibility(0);
            this.mDescribeContentView.setText(this.mContentString);
        }
        if (TextUtils.isEmpty(this.mTitleString)) {
            return;
        }
        this.mDescribeTitleView.setVisibility(0);
        this.mDescribeTitleView.setText(this.mTitleString);
        if (verticalPictorialWallpaperInfo.getClickDetailIntent() == null || TextUtils.isEmpty(verticalPictorialWallpaperInfo.getClickText())) {
            if (LogUtil.getNormalDebug()) {
                StringBuilder sb = new StringBuilder("detail Intent is ");
                sb.append(verticalPictorialWallpaperInfo.getClickDetailIntent() == null ? "null" : "not null");
                sb.append(",Click Text ");
                sb.append(verticalPictorialWallpaperInfo.getClickText() == null ? " is null" : " not null");
                KgdLogUtil.d("OplusPictorialVerticalMessageView", sb.toString());
            }
            this.mClickMoreTextView.setVisibility(8);
            this.mClickMoreWidth = 0;
        } else {
            FocusModeSettingsObserver focusModeSettingsObserver = FocusModeSettingsObserver.getsInstance();
            getContext();
            if (focusModeSettingsObserver.mIsFocusMode) {
                KgdLogUtil.w("OplusPictorialVerticalMessageView", "gone for other FocusMode");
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
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            KgdLogUtil.w("OplusPictorialVerticalMessageView", "wallpaperInfo is null");
            setVisibility(8);
            this.mContentString = null;
            this.mTitleString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (!(keyguardWallpaperInfo instanceof PictorialWallpaperInfo)) {
            KgdLogUtil.w("OplusPictorialVerticalMessageView", "wallpaperInfo is not VerticalPictorialWallpaperInfo");
            return;
        }
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = new VerticalPictorialWallpaperInfo((PictorialWallpaperInfo) keyguardWallpaperInfo);
        if (!verticalPictorialWallpaperInfo.isPictorialType()) {
            KgdLogUtil.w("OplusPictorialVerticalMessageView", "setGoneAndClearState is not pictorialType!");
            setVisibility(8);
            this.mContentString = null;
            this.mTitleString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (PictorialUtils.isSameImage(verticalPictorialWallpaperInfo, this.mCurrentInfo)) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("OplusPictorialVerticalMessageView", "applyWallpaperChange is same info, no need to update!");
            }
        } else {
            this.mCurrentInfo = verticalPictorialWallpaperInfo;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("OplusPictorialVerticalMessageView", "show vertical messageview");
            }
            setVisibility(0);
            applyContentView$1(verticalPictorialWallpaperInfo);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo;
        if (view != null && view == this.mClickMoreTextView) {
            if (getAlpha() != 1.0f) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("OplusPictorialVerticalMessageView", "isForbidClick : alpha is not 1, return");
                }
            } else {
                if (!this.mPictorialMediator.isKeyguardOccluded()) {
                    if (TextUtils.isEmpty(this.mContentString) || TextUtils.isEmpty(this.mTitleString) || (verticalPictorialWallpaperInfo = this.mCurrentInfo) == null || verticalPictorialWallpaperInfo.getClickDetailIntent() == null) {
                        return;
                    }
                    Intent clickDetailIntent = this.mCurrentInfo.getClickDetailIntent();
                    this.mPictorialMediator.notifyPictorialFinish();
                    clickDetailIntent.putExtra("peekSource", "cta");
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("Glance_Nudge", "peek_source = 5");
                    }
                    clickDetailIntent.putExtra("peek_source", 5);
                    clickDetailIntent.addFlags(32768);
                    PictorialUtils.seePictorialDetails(getContext(), clickDetailIntent, this.mActivityStarter);
                    this.mPictorialMediator.clickDetail(this.mCurrentInfo, this.mCurrentInfo.getClickDetailIntent().getIntExtra("type", -1));
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("OplusPictorialVerticalMessageView", "isForbidClick : isOccluded state, return");
                }
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("OplusPictorialVerticalMessageView", "clickDetail : isForbidClick, return");
            }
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
    public final void onFinishInflate() {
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
            applyContentView$1(verticalPictorialWallpaperInfo);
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
        if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isPictorialTipsFeatherSupport()) {
            super.setVisibility(8);
            return;
        }
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = this.mCurrentInfo;
        if (verticalPictorialWallpaperInfo == null) {
            super.setVisibility(8);
        } else if (verticalPictorialWallpaperInfo.isPictorialType()) {
            super.setVisibility(i);
        } else {
            super.setVisibility(8);
        }
    }

    public PictorialLHVerticalMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public PictorialLHVerticalMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
