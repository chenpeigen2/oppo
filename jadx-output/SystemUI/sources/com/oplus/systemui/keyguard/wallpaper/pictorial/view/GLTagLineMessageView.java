package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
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
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.VerticalPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class GLTagLineMessageView extends PictorialMessageView implements View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public TextView mClickCtaTextView;
    public ImageView mContentIconImageView;
    public LinearLayout mContentLl;
    public String mContextBackgroundColor;
    public String mContextIconString;
    public String mCtaBackgroundColor;
    public String mCtaString;
    public VerticalPictorialWallpaperInfo mCurrentInfo;
    public ImageView mLiveIconImageView;
    public final PictorialMediator mPictorialMediator;
    public String mRibbonBackgroundColor;
    public TextView mSubTitleTextView;
    public LinearLayout mTaglineMessageRv;
    public TextView mTitleContentView;
    public String mTitleString;
    public TextView mTvContentTextView;

    public GLTagLineMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    public final void applyContentView(VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo) {
        this.mTitleString = null;
        this.mContextIconString = null;
        this.mCtaString = null;
        this.mRibbonBackgroundColor = null;
        this.mCtaBackgroundColor = null;
        this.mContextBackgroundColor = null;
        this.mTitleContentView.setVisibility(8);
        this.mSubTitleTextView.setVisibility(8);
        this.mClickCtaTextView.setVisibility(8);
        this.mTvContentTextView.setVisibility(8);
        this.mLiveIconImageView.setVisibility(8);
        this.mContentIconImageView.setVisibility(8);
        if (verticalPictorialWallpaperInfo == null) {
            KgdLogUtil.i("GLTagLineMessageView", "wallpaperInfo is null");
            setGoneAndClearState$1();
            return;
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTRibbonBackgroundColor()) && this.mTaglineMessageRv != null) {
            this.mRibbonBackgroundColor = verticalPictorialWallpaperInfo.getTTRibbonBackgroundColor();
            GradientDrawable gradientDrawable = (GradientDrawable) this.mTaglineMessageRv.getBackground();
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(this.mRibbonBackgroundColor));
            }
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTTitle())) {
            this.mTitleString = verticalPictorialWallpaperInfo.getTTTitle();
            this.mTitleContentView.setVisibility(0);
            this.mTitleContentView.setText(this.mTitleString);
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTGlanceContextIcon())) {
            this.mContextIconString = verticalPictorialWallpaperInfo.getTTGlanceContextIcon();
            this.mContentIconImageView.setVisibility(0);
            try {
                byte[] bArrDecode = Base64.decode(this.mContextIconString.split(",")[1], 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                if (bitmapDecodeByteArray != null) {
                    this.mContentIconImageView.setImageBitmap(bitmapDecodeByteArray);
                }
            } catch (Exception e) {
                KgdLogUtil.w("GLTagLineMessageView", "getTTGlanceContextIcon error:" + e.getMessage());
                this.mContentIconImageView.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTCtaText())) {
            this.mCtaString = verticalPictorialWallpaperInfo.getTTCtaText();
            this.mClickCtaTextView.setVisibility(0);
            this.mClickCtaTextView.setText(this.mCtaString);
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTCtaBackgroundColor())) {
                this.mCtaBackgroundColor = verticalPictorialWallpaperInfo.getTTCtaBackgroundColor();
                GradientDrawable gradientDrawable2 = (GradientDrawable) this.mClickCtaTextView.getBackground();
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColor(Color.parseColor(this.mCtaBackgroundColor));
                }
            }
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTGlanceContextText())) {
            this.mTvContentTextView.setVisibility(0);
            this.mTvContentTextView.setText(verticalPictorialWallpaperInfo.getTTGlanceContextText());
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTContextBackgroundColor()) && this.mContentLl != null) {
                this.mContextBackgroundColor = verticalPictorialWallpaperInfo.getTTContextBackgroundColor();
                GradientDrawable gradientDrawable3 = (GradientDrawable) this.mContentLl.getBackground();
                if (gradientDrawable3 != null) {
                    gradientDrawable3.setColor(Color.parseColor(this.mContextBackgroundColor));
                }
            }
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTSubText())) {
            this.mSubTitleTextView.setVisibility(0);
            this.mSubTitleTextView.setText(verticalPictorialWallpaperInfo.getTTSubText());
        }
        if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTIconUrl())) {
            this.mLiveIconImageView.setVisibility(0);
            this.mLiveIconImageView.setImageURI(Uri.parse(verticalPictorialWallpaperInfo.getTTIconUrl()));
        }
        if (this.mTitleContentView.getVisibility() == 8 && this.mSubTitleTextView.getVisibility() == 8 && this.mTvContentTextView.getVisibility() == 8) {
            LinearLayout linearLayout = this.mTaglineMessageRv;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.mTaglineMessageRv;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            KgdLogUtil.i("GLTagLineMessageView", "wallpaperInfo is null");
            setGoneAndClearState$1();
            return;
        }
        if (!(keyguardWallpaperInfo instanceof VerticalPictorialWallpaperInfo)) {
            KgdLogUtil.i("GLTagLineMessageView", "wallpaperInfo is not VerticalPictorialWallpaperInfo");
            setGoneAndClearState$1();
            return;
        }
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = new VerticalPictorialWallpaperInfo((VerticalPictorialWallpaperInfo) keyguardWallpaperInfo);
        if (!verticalPictorialWallpaperInfo.isPictorialType()) {
            KgdLogUtil.i("GLTagLineMessageView", "setGoneAndClearState is not pictorialType!");
            setGoneAndClearState$1();
        } else {
            if (PictorialUtils.isSameImage(verticalPictorialWallpaperInfo, this.mCurrentInfo)) {
                KgdLogUtil.i("GLTagLineMessageView", "applyWallpaperChange is same info, no need to update!");
                return;
            }
            this.mCurrentInfo = verticalPictorialWallpaperInfo;
            setVisibility(0);
            applyContentView(verticalPictorialWallpaperInfo);
        }
    }

    public final void clickDetail(int i) {
        if (getAlpha() != 1.0f) {
            KgdLogUtil.i("GLTagLineMessageView", "isForbidClick : alpha is not 1, return");
        } else {
            if (!this.mPictorialMediator.isKeyguardOccluded()) {
                VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = this.mCurrentInfo;
                if (verticalPictorialWallpaperInfo == null || i < 0 || verticalPictorialWallpaperInfo.getClickDetailIntent() == null) {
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
            KgdLogUtil.i("GLTagLineMessageView", "isForbidClick : isOccluded state, return");
        }
        KgdLogUtil.i("GLTagLineMessageView", "clickDetail : isForbidClick, return");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == null) {
            return;
        }
        if (view == this.mClickCtaTextView) {
            clickDetail(5);
        } else {
            clickDetail(4);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mContentLl = (LinearLayout) findViewById(R.id.ll_content);
        this.mContentIconImageView = (ImageView) findViewById(R.id.icon_content);
        this.mTaglineMessageRv = (LinearLayout) findViewById(R.id.tagline_message_rv);
        this.mTitleContentView = (TextView) findViewById(R.id.tv_title_content);
        this.mClickCtaTextView = (TextView) findViewById(R.id.click_cta_btn_text);
        this.mSubTitleTextView = (TextView) findViewById(R.id.tv_subtitle);
        this.mTvContentTextView = (TextView) findViewById(R.id.tv_content);
        this.mLiveIconImageView = (ImageView) findViewById(R.id.live_icon_img);
        this.mClickCtaTextView.setOnClickListener(this);
        this.mTitleContentView.setOnClickListener(this);
        this.mTaglineMessageRv.setOnClickListener(this);
        Resources resources = getContext().getResources();
        resources.getDimension(R.dimen.kgd_pictorial_click_more_view_margin_start);
        resources.getDimension(R.dimen.kgd_pictorial_click_more_padding_left_right);
        ScreenSizeHelper.getInstance(getContext()).getBaseDisplayWidthSize();
        ScreenSizeHelper.getInstance(getContext()).getStableDisplayWidthSize(((LinearLayout) this).mContext);
        VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = this.mCurrentInfo;
        if (verticalPictorialWallpaperInfo != null) {
            applyContentView(verticalPictorialWallpaperInfo);
        }
    }

    public final void setGoneAndClearState$1() {
        setVisibility(8);
        this.mTitleString = null;
        this.mCtaString = null;
        this.mContextIconString = null;
        this.mRibbonBackgroundColor = null;
        this.mCtaBackgroundColor = null;
        this.mContextBackgroundColor = null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public void setOnFingprint(boolean z) {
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

    public GLTagLineMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public GLTagLineMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
