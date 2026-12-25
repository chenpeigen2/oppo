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
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialTbMessageView extends PictorialMessageView implements View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public double mBaseDisplayScreenWidth;
    public int mClickMoreMargin;
    public TextView mClickMoreTextView;
    public int mClickMoreWidth;
    public String mContentString;
    public PictorialWallpaperInfo mCurrentInfo;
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

    public PictorialTbMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mIsOnFingprint = false;
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    public final void applyContentView$2(PictorialWallpaperInfo pictorialWallpaperInfo) throws Resources.NotFoundException {
        Drawable drawable = null;
        this.mTitleString = null;
        this.mContentString = null;
        if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextTitle())) {
            this.mTitleString = pictorialWallpaperInfo.getTextTitle();
        }
        if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
            this.mContentString = pictorialWallpaperInfo.getTextContent();
        }
        this.mDescribeContentView.setTextSize(0, getResources().getDimensionPixelSize(this.mIsOnFingprint ? R.dimen.kgd_pictorial_glance_content_size : R.dimen.kgd_pictorial_glance_content_small_size));
        this.mDescribeContentView.setVisibility(8);
        this.mDescribeTitleView.setVisibility(8);
        this.mClickMoreTextView.setVisibility(8);
        if (pictorialWallpaperInfo instanceof TbPictorialWallpaperInfo) {
            if (!TextUtils.isEmpty(this.mContentString)) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("PictorialTbMessageView", "mContentString exist");
                }
                this.mDescribeContentView.setVisibility(0);
                this.mDescribeContentView.setText(this.mContentString);
            }
            if (TextUtils.isEmpty(this.mTitleString)) {
                return;
            }
            this.mDescribeTitleView.setVisibility(0);
            this.mDescribeTitleView.setText(this.mTitleString);
            int contentType = ((TbPictorialWallpaperInfo) pictorialWallpaperInfo).getContentType();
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
                if (textView != null) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    drawable.setTint(-1);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    textView.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
                }
            }
            if (TextUtils.isEmpty(pictorialWallpaperInfo.getClickText())) {
                this.mClickMoreTextView.setVisibility(8);
                this.mClickMoreWidth = 0;
            } else {
                FocusModeSettingsObserver focusModeSettingsObserver = FocusModeSettingsObserver.getsInstance();
                getContext();
                if (focusModeSettingsObserver.mIsFocusMode) {
                    KgdLogUtil.w("PictorialTbMessageView", "gone for other FocusMode");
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
            if (this.mClickMoreTextView.getVisibility() == 0) {
                this.mFirstContentMaxWidth = (this.mFirstContentMaxWidth - this.mClickMoreWidth) - this.mClickMoreMargin;
            }
            ((LinearLayout.LayoutParams) this.mDescribeTitleView.getLayoutParams()).width = -2;
            this.mDescribeTitleView.setMaxWidth(this.mFirstContentMaxWidth);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) throws Resources.NotFoundException {
        if (keyguardWallpaperInfo == null) {
            setVisibility(8);
            this.mContentString = null;
            this.mCurrentInfo = null;
            return;
        }
        if (keyguardWallpaperInfo instanceof PictorialWallpaperInfo) {
            PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) keyguardWallpaperInfo;
            if (!pictorialWallpaperInfo.isPictorialType()) {
                setVisibility(8);
                this.mContentString = null;
                this.mCurrentInfo = null;
            } else if (PictorialUtils.isSameImage(pictorialWallpaperInfo, this.mCurrentInfo)) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("PictorialTbMessageView", "applyWallpaperChange is same info, no need to update!");
                }
            } else {
                this.mCurrentInfo = pictorialWallpaperInfo;
                setVisibility(0);
                applyContentView$2(pictorialWallpaperInfo);
            }
        }
    }

    public final void clickDetail$2(String str) {
        if (getAlpha() != 1.0f) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialTbMessageView", "isForbidClick : alpha is not 1, return");
            }
        } else {
            if (!this.mPictorialMediator.isKeyguardOccluded()) {
                PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
                if (pictorialWallpaperInfo == null || pictorialWallpaperInfo.getImageId() == null || TextUtils.isEmpty(this.mContentString) || TextUtils.isEmpty(this.mTitleString)) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("imageId", this.mCurrentInfo.getImageId());
                intent.putExtra("peek_source", str);
                intent.setAction(((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getActionSeePictorialDetails());
                PictorialUtils.seePictorialDetails(getContext(), intent, this.mActivityStarter);
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialTbMessageView", "isForbidClick : isOccluded state, return");
            }
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialTbMessageView", "clickDetail : isForbidClick, return");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == null) {
            return;
        }
        if (view == this.mDescribeTitleView) {
            clickDetail$2("3");
        } else if (view == this.mDescribeContentView) {
            clickDetail$2("4");
        } else {
            clickDetail$2("5");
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
        setOnClickListener(this);
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
        if (pictorialWallpaperInfo != null) {
            applyContentView$2(pictorialWallpaperInfo);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void setOnFingprint(boolean z) {
        this.mIsOnFingprint = z;
        this.mDescribeContentView.setTextSize(0, getResources().getDimensionPixelSize(this.mIsOnFingprint ? R.dimen.kgd_pictorial_glance_content_size : R.dimen.kgd_pictorial_glance_content_small_size));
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
        if (!((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isPictorialTipsFeatherSupport()) {
            super.setVisibility(8);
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

    public PictorialTbMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public PictorialTbMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
