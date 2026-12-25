package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.VerticalPictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.lehua.LHPictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class TagLineMessageView extends PictorialMessageView implements View.OnClickListener {
    public final ActivityStarter mActivityStarter;
    public TextView mClickCtaTextView;
    public ImageView mContentIconImageView;
    public LinearLayout mContentLl;
    public String mContentString;
    public String mContextBackgroundColor;
    public String mContextIconString;
    public String mCtaBackgroundColor;
    public String mCtaString;
    public PictorialWallpaperInfo mCurrentInfo;
    public ImageView mLiveIconImageView;
    public ImageView mLogoImageView;
    public String mLogoString;
    public TextView mLogoTextView;
    public final PictorialMediator mPictorialMediator;
    public String mRibbonBackgroundColor;
    public TextView mSubTitleTextView;
    public String mSubtextString;
    public LinearLayout mTaglineMessageRv;
    public TextView mTitleContentView;
    public String mTitleString;
    public TextView mTvContentTextView;

    public TagLineMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration(context), attributeSet, i, i2);
        this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mActivityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
    }

    private void setViewVisibility(int i) {
        if (this.mPictorialMediator.isSupportPictorialTips()) {
            setVisibility(8);
            return;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentInfo;
        if (pictorialWallpaperInfo == null) {
            setVisibility(8);
        } else if (pictorialWallpaperInfo.isPictorialType()) {
            setVisibility(i);
        } else {
            setVisibility(8);
        }
    }

    public final void applyContentView$3(PictorialWallpaperInfo pictorialWallpaperInfo) {
        try {
            this.mTitleString = null;
            this.mContextIconString = null;
            this.mContentString = null;
            this.mCtaString = null;
            this.mLogoString = null;
            this.mSubtextString = null;
            this.mRibbonBackgroundColor = null;
            this.mCtaBackgroundColor = null;
            this.mContextBackgroundColor = null;
            updateView(pictorialWallpaperInfo);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "applyContentView is error msg:" + e.getMessage());
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView
    public final void applyWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "wallpaperInfo is null");
            }
            setViewVisibility(8);
            this.mTitleString = null;
            this.mContextIconString = null;
            this.mContentString = null;
            this.mCtaString = null;
            this.mLogoString = null;
            this.mSubtextString = null;
            this.mRibbonBackgroundColor = null;
            this.mCtaBackgroundColor = null;
            this.mContextBackgroundColor = null;
            return;
        }
        if (!keyguardWallpaperInfo.isPictorialType()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "wallpaperInfo is not PictorialType");
            }
            setViewVisibility(8);
            this.mTitleString = null;
            this.mContextIconString = null;
            this.mContentString = null;
            this.mCtaString = null;
            this.mLogoString = null;
            this.mSubtextString = null;
            this.mRibbonBackgroundColor = null;
            this.mCtaBackgroundColor = null;
            this.mContextBackgroundColor = null;
            return;
        }
        if (keyguardWallpaperInfo instanceof HKPictorialWallpaperInfo) {
            HKPictorialWallpaperInfo hKPictorialWallpaperInfo = (HKPictorialWallpaperInfo) keyguardWallpaperInfo;
            if (PictorialUtils.isSameImage(hKPictorialWallpaperInfo, this.mCurrentInfo)) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("TTagLineMessageView", "applyWallpaperChange is same info, no need to update!");
                    return;
                }
                return;
            } else {
                this.mCurrentInfo = hKPictorialWallpaperInfo;
                setVisibility(0);
                applyContentView$3(hKPictorialWallpaperInfo);
                return;
            }
        }
        if (keyguardWallpaperInfo instanceof TbPictorialWallpaperInfo) {
            TbPictorialWallpaperInfo tbPictorialWallpaperInfo = (TbPictorialWallpaperInfo) keyguardWallpaperInfo;
            if (!PictorialUtils.isSameImage(tbPictorialWallpaperInfo, this.mCurrentInfo)) {
                this.mCurrentInfo = tbPictorialWallpaperInfo;
                setViewVisibility(0);
                applyContentView$3(tbPictorialWallpaperInfo);
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "applyWallpaperChange is same info, no need to update!");
            }
            setViewVisibility(8);
            this.mTitleString = null;
            this.mContextIconString = null;
            this.mContentString = null;
            this.mCtaString = null;
            this.mLogoString = null;
            this.mSubtextString = null;
            this.mRibbonBackgroundColor = null;
            this.mCtaBackgroundColor = null;
            this.mContextBackgroundColor = null;
            return;
        }
        if (!(keyguardWallpaperInfo instanceof LHPictorialWallpaperInfo)) {
            setViewVisibility(8);
            this.mTitleString = null;
            this.mContextIconString = null;
            this.mContentString = null;
            this.mCtaString = null;
            this.mLogoString = null;
            this.mSubtextString = null;
            this.mRibbonBackgroundColor = null;
            this.mCtaBackgroundColor = null;
            this.mContextBackgroundColor = null;
            return;
        }
        LHPictorialWallpaperInfo lHPictorialWallpaperInfo = (LHPictorialWallpaperInfo) keyguardWallpaperInfo;
        if (!PictorialUtils.isSameWallpaperInfo(lHPictorialWallpaperInfo, this.mCurrentInfo)) {
            this.mCurrentInfo = lHPictorialWallpaperInfo;
            setViewVisibility(0);
            applyContentView$3(lHPictorialWallpaperInfo);
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("TTagLineMessageView", "applyWallpaperChange is same info, no need to update!");
        }
        setViewVisibility(8);
        this.mTitleString = null;
        this.mContextIconString = null;
        this.mContentString = null;
        this.mCtaString = null;
        this.mLogoString = null;
        this.mSubtextString = null;
        this.mRibbonBackgroundColor = null;
        this.mCtaBackgroundColor = null;
        this.mContextBackgroundColor = null;
    }

    public final void clickDetail$3(String str) {
        PictorialWallpaperInfo pictorialWallpaperInfo;
        if (isForbidClick$6()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "clickDetail : isForbidClick, return");
                return;
            }
            return;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo2 = this.mCurrentInfo;
        if (pictorialWallpaperInfo2 != null) {
            if (pictorialWallpaperInfo2 instanceof TbPictorialWallpaperInfo) {
                if (pictorialWallpaperInfo2.getImageId() == null) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("imageId", this.mCurrentInfo.getImageId());
                intent.putExtra("peek_source", str);
                intent.setAction(((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getActionSeePictorialDetails());
                PictorialUtils.seePictorialDetails(getContext(), intent, this.mActivityStarter);
            }
            PictorialWallpaperInfo pictorialWallpaperInfo3 = this.mCurrentInfo;
            if (pictorialWallpaperInfo3 instanceof HKPictorialWallpaperInfo) {
                HKPictorialWallpaperInfo hKPictorialWallpaperInfo = (HKPictorialWallpaperInfo) pictorialWallpaperInfo3;
                if (hKPictorialWallpaperInfo.getClickDetailIntent() == null) {
                    return;
                }
                Intent clickDetailIntent = hKPictorialWallpaperInfo.getClickDetailIntent();
                clickDetailIntent.putExtra("click_action", str);
                this.mPictorialMediator.notifyPictorialFinish();
                clickDetailIntent.addFlags(268435456);
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("TTagLineMessageView", "mCurrentInfo needPullUpPwd = " + hKPictorialWallpaperInfo.getNeedPWD());
                }
                try {
                    if (hKPictorialWallpaperInfo.getNeedPWD()) {
                        this.mActivityStarter.startActivity(clickDetailIntent, true);
                    } else {
                        getContext().startActivityAsUser(clickDetailIntent, ActivityOptions.makeCustomAnimation(getContext(), 0, 0).toBundle(), new UserHandle(-2));
                    }
                } catch (Exception e) {
                    KgdLogUtil.e("TTagLineMessageView", "hk startActivity error :" + e.getMessage());
                }
                this.mPictorialMediator.clickDetail(hKPictorialWallpaperInfo, hKPictorialWallpaperInfo.getClickDetailIntent().getIntExtra("type", -1));
            }
            if (this.mCurrentInfo instanceof LHPictorialWallpaperInfo) {
                if (isForbidClick$6()) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("TTagLineMessageView", "clickDetail : isForbidClick, return");
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(this.mContentString) || TextUtils.isEmpty(this.mTitleString) || (pictorialWallpaperInfo = this.mCurrentInfo) == null || pictorialWallpaperInfo.getClickDetailIntent() == null) {
                    return;
                }
                Intent clickDetailIntent2 = this.mCurrentInfo.getClickDetailIntent();
                this.mPictorialMediator.notifyPictorialFinish();
                clickDetailIntent2.putExtra("peekSource", "cta");
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("Glance_Nudge", "peek_source = ".concat(str));
                }
                clickDetailIntent2.putExtra("peek_source", str);
                clickDetailIntent2.addFlags(32768);
                PictorialUtils.seePictorialDetails(getContext(), clickDetailIntent2, this.mActivityStarter);
                this.mPictorialMediator.clickDetail(this.mCurrentInfo, this.mCurrentInfo.getClickDetailIntent().getIntExtra("type", -1));
                this.mPictorialMediator.brightBottomTxtClick(this.mCurrentInfo);
            }
        }
    }

    public final boolean isForbidClick$6() {
        if (getAlpha() != 1.0f) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("TTagLineMessageView", "isForbidClick : alpha is not 1, return");
            }
            return true;
        }
        if (!this.mPictorialMediator.isKeyguardOccluded()) {
            return false;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("TTagLineMessageView", "isForbidClick : isOccluded state, return");
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == null) {
            return;
        }
        if (view == this.mClickCtaTextView) {
            clickDetail$3("5");
        } else if (view == this.mTitleContentView) {
            clickDetail$3("4");
        } else if (view == this.mTaglineMessageRv) {
            clickDetail$3("4");
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mContentLl = (LinearLayout) findViewById(R.id.ll_content);
        this.mContentIconImageView = (ImageView) findViewById(R.id.icon_content);
        this.mTaglineMessageRv = (LinearLayout) findViewById(R.id.tagline_message_rv);
        this.mTitleContentView = (TextView) findViewById(R.id.tv_title_content);
        this.mClickCtaTextView = (TextView) findViewById(R.id.click_cta_btn_text);
        this.mSubTitleTextView = (TextView) findViewById(R.id.tv_subtitle);
        this.mTvContentTextView = (TextView) findViewById(R.id.tv_content);
        this.mLiveIconImageView = (ImageView) findViewById(R.id.live_icon_img);
        this.mLogoImageView = (ImageView) findViewById(R.id.iv_logo);
        this.mLogoTextView = (TextView) findViewById(R.id.tv_logo);
        this.mClickCtaTextView.setOnClickListener(this);
        this.mTitleContentView.setOnClickListener(this);
        this.mTaglineMessageRv.setOnClickListener(this);
    }

    public final void updateView(PictorialWallpaperInfo pictorialWallpaperInfo) {
        this.mTitleContentView.setVisibility(8);
        this.mSubTitleTextView.setVisibility(8);
        this.mClickCtaTextView.setVisibility(8);
        this.mTvContentTextView.setVisibility(8);
        this.mLiveIconImageView.setVisibility(8);
        this.mContentIconImageView.setVisibility(8);
        this.mLogoImageView.setVisibility(8);
        this.mLogoTextView.setVisibility(8);
        if (pictorialWallpaperInfo == null) {
            return;
        }
        int layoutDirection = getContext().getResources().getConfiguration().getLayoutDirection();
        LinearLayout linearLayout = this.mTaglineMessageRv;
        if (layoutDirection == 1) {
            linearLayout.setBackground(getResources().getDrawable(R.drawable.rtl_tagline_shape));
        } else {
            linearLayout.setBackground(getResources().getDrawable(R.drawable.tagline_shape));
        }
        if (pictorialWallpaperInfo instanceof TbPictorialWallpaperInfo) {
            if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextContent())) {
                this.mContentString = pictorialWallpaperInfo.getTextContent();
                this.mTitleContentView.setVisibility(0);
                this.mTitleContentView.setText(this.mContentString);
            }
            TbPictorialWallpaperInfo tbPictorialWallpaperInfo = (TbPictorialWallpaperInfo) pictorialWallpaperInfo;
            if (!TextUtils.isEmpty(tbPictorialWallpaperInfo.getLiftImg())) {
                this.mLiveIconImageView.setVisibility(0);
                this.mLiveIconImageView.setImageURI(Uri.parse(tbPictorialWallpaperInfo.getLiftImg()));
            }
            if (!TextUtils.isEmpty(tbPictorialWallpaperInfo.getLogoImg())) {
                this.mLogoImageView.setVisibility(0);
                this.mLogoTextView.setVisibility(8);
                this.mLogoImageView.setImageURI(Uri.parse(tbPictorialWallpaperInfo.getLogoImg()));
            }
            if (this.mLogoImageView.getVisibility() == 8 && !TextUtils.isEmpty(tbPictorialWallpaperInfo.getLogoText())) {
                this.mLogoString = tbPictorialWallpaperInfo.getLogoText();
                this.mLogoTextView.setVisibility(0);
                this.mLogoTextView.setText(this.mLogoString);
            }
            if (!TextUtils.isEmpty(pictorialWallpaperInfo.getTextTitle())) {
                this.mTitleString = pictorialWallpaperInfo.getTextTitle();
                this.mTvContentTextView.setVisibility(0);
                this.mTvContentTextView.setText(this.mTitleString);
            }
            if (!TextUtils.isEmpty(tbPictorialWallpaperInfo.getSubtitle())) {
                this.mSubtextString = tbPictorialWallpaperInfo.getSubtitle();
                this.mSubTitleTextView.setVisibility(0);
                this.mSubTitleTextView.setText(this.mSubtextString);
            }
            if (!TextUtils.isEmpty(pictorialWallpaperInfo.getClickText())) {
                this.mCtaString = pictorialWallpaperInfo.getClickText();
                this.mClickCtaTextView.setVisibility(0);
                this.mClickCtaTextView.setText(this.mCtaString);
                if (!TextUtils.isEmpty(tbPictorialWallpaperInfo.getTaglineCtaBackgroundColor())) {
                    this.mCtaBackgroundColor = tbPictorialWallpaperInfo.getTaglineCtaBackgroundColor();
                    GradientDrawable gradientDrawable = (GradientDrawable) this.mClickCtaTextView.getBackground();
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(Color.parseColor(this.mCtaBackgroundColor));
                    }
                }
            }
            if (!TextUtils.isEmpty(tbPictorialWallpaperInfo.getTaglineBackgroundColor())) {
                this.mContextBackgroundColor = tbPictorialWallpaperInfo.getTaglineBackgroundColor();
                GradientDrawable gradientDrawable2 = (GradientDrawable) this.mTaglineMessageRv.getBackground();
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColor(Color.parseColor(this.mContextBackgroundColor));
                }
            }
            if (this.mTitleContentView.getVisibility() == 8 && this.mSubTitleTextView.getVisibility() == 8 && this.mTvContentTextView.getVisibility() == 8) {
                this.mTaglineMessageRv.setVisibility(8);
                return;
            } else {
                this.mTaglineMessageRv.setVisibility(0);
                return;
            }
        }
        if (pictorialWallpaperInfo instanceof HKPictorialWallpaperInfo) {
            HKPictorialWallpaperInfo hKPictorialWallpaperInfo = (HKPictorialWallpaperInfo) pictorialWallpaperInfo;
            int showTagline = hKPictorialWallpaperInfo.getShowTagline();
            LinearLayout linearLayout2 = this.mTaglineMessageRv;
            if (showTagline == 0) {
                linearLayout2.setVisibility(8);
                return;
            }
            linearLayout2.setVisibility(0);
            if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getTextContent())) {
                this.mContentString = hKPictorialWallpaperInfo.getTextContent();
                this.mTitleContentView.setVisibility(0);
                this.mTitleContentView.setText(this.mContentString);
            }
            if (TextUtils.isEmpty(hKPictorialWallpaperInfo.getTextTitle())) {
                this.mTvContentTextView.setVisibility(8);
            } else {
                this.mTitleString = hKPictorialWallpaperInfo.getTextTitle();
                this.mTvContentTextView.setVisibility(0);
                this.mTvContentTextView.setText(this.mTitleString);
            }
            if (TextUtils.isEmpty(hKPictorialWallpaperInfo.getSubTitle())) {
                this.mSubTitleTextView.setVisibility(8);
            } else {
                this.mSubtextString = hKPictorialWallpaperInfo.getSubTitle();
                this.mSubTitleTextView.setVisibility(0);
                this.mSubTitleTextView.setText(this.mSubtextString);
            }
            if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getClickText())) {
                this.mCtaString = hKPictorialWallpaperInfo.getClickText();
                this.mClickCtaTextView.setVisibility(0);
                this.mClickCtaTextView.setText(this.mCtaString);
                if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getTaglineCtaBackgroundColor())) {
                    this.mCtaBackgroundColor = hKPictorialWallpaperInfo.getTaglineCtaBackgroundColor();
                    GradientDrawable gradientDrawable3 = (GradientDrawable) this.mClickCtaTextView.getBackground();
                    if (gradientDrawable3 != null) {
                        gradientDrawable3.setColor(Color.parseColor(this.mCtaBackgroundColor));
                    }
                }
            }
            if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getTaglineBackgroundColor())) {
                this.mContextBackgroundColor = hKPictorialWallpaperInfo.getTaglineBackgroundColor();
                GradientDrawable gradientDrawable4 = (GradientDrawable) this.mTaglineMessageRv.getBackground();
                if (gradientDrawable4 != null) {
                    gradientDrawable4.setColor(Color.parseColor(this.mContextBackgroundColor));
                }
            }
            if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getLogoImg())) {
                this.mLogoImageView.setVisibility(0);
                this.mLogoTextView.setVisibility(8);
                this.mLogoImageView.setImageURI(Uri.parse(hKPictorialWallpaperInfo.getLogoImg()));
            }
            if (this.mLogoImageView.getVisibility() != 8 || TextUtils.isEmpty(hKPictorialWallpaperInfo.getLogoText())) {
                this.mLogoTextView.setVisibility(8);
            } else {
                this.mLogoString = hKPictorialWallpaperInfo.getLogoText();
                this.mLogoTextView.setVisibility(0);
                this.mLogoTextView.setText(this.mLogoString);
            }
            boolean zIsEmpty = TextUtils.isEmpty(hKPictorialWallpaperInfo.getLiftImg());
            ImageView imageView = this.mLiveIconImageView;
            if (zIsEmpty) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.mLiveIconImageView.setImageURI(Uri.parse(hKPictorialWallpaperInfo.getLiftImg()));
            }
            if (this.mTitleContentView.getVisibility() == 8 && this.mSubTitleTextView.getVisibility() == 8 && this.mTvContentTextView.getVisibility() == 8) {
                this.mTaglineMessageRv.setVisibility(8);
                return;
            } else {
                this.mTaglineMessageRv.setVisibility(0);
                return;
            }
        }
        if (pictorialWallpaperInfo instanceof VerticalPictorialWallpaperInfo) {
            VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo = new VerticalPictorialWallpaperInfo((VerticalPictorialWallpaperInfo) pictorialWallpaperInfo);
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTRibbonBackgroundColor()) && this.mTaglineMessageRv != null) {
                this.mRibbonBackgroundColor = verticalPictorialWallpaperInfo.getTTRibbonBackgroundColor();
                GradientDrawable gradientDrawable5 = (GradientDrawable) this.mTaglineMessageRv.getBackground();
                if (gradientDrawable5 != null) {
                    gradientDrawable5.setColor(Color.parseColor(this.mRibbonBackgroundColor));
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
                    this.mContentIconImageView.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                } catch (Exception e) {
                    KgdLogUtil.w("TTagLineMessageView", "getTTGlanceContextIcon error:" + e.getMessage());
                    this.mContentIconImageView.setVisibility(8);
                }
            }
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTCtaText())) {
                this.mCtaString = verticalPictorialWallpaperInfo.getTTCtaText();
                this.mClickCtaTextView.setVisibility(0);
                this.mClickCtaTextView.setText(this.mCtaString);
                if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTCtaBackgroundColor())) {
                    this.mCtaBackgroundColor = verticalPictorialWallpaperInfo.getTTCtaBackgroundColor();
                    GradientDrawable gradientDrawable6 = (GradientDrawable) this.mClickCtaTextView.getBackground();
                    if (gradientDrawable6 != null) {
                        gradientDrawable6.setColor(Color.parseColor(this.mCtaBackgroundColor));
                    }
                }
            }
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTGlanceContextText())) {
                this.mTvContentTextView.setVisibility(0);
                String tTGlanceContextText = verticalPictorialWallpaperInfo.getTTGlanceContextText();
                this.mContentString = tTGlanceContextText;
                this.mTvContentTextView.setText(tTGlanceContextText);
                if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTContextBackgroundColor())) {
                    this.mContextBackgroundColor = verticalPictorialWallpaperInfo.getTTContextBackgroundColor();
                    GradientDrawable gradientDrawable7 = (GradientDrawable) this.mContentLl.getBackground();
                    if (gradientDrawable7 != null) {
                        gradientDrawable7.setColor(Color.parseColor(this.mContextBackgroundColor));
                    }
                }
            }
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTSubText())) {
                this.mSubTitleTextView.setVisibility(0);
                String tTSubText = verticalPictorialWallpaperInfo.getTTSubText();
                this.mSubtextString = tTSubText;
                this.mSubTitleTextView.setText(tTSubText);
            }
            if (!TextUtils.isEmpty(verticalPictorialWallpaperInfo.getTTIconUrl())) {
                this.mLiveIconImageView.setVisibility(0);
                this.mLiveIconImageView.setImageURI(Uri.parse(verticalPictorialWallpaperInfo.getTTIconUrl()));
            }
            if (this.mTitleContentView.getVisibility() == 8 && this.mSubTitleTextView.getVisibility() == 8 && this.mTvContentTextView.getVisibility() == 8) {
                this.mTaglineMessageRv.setVisibility(8);
                return;
            } else {
                this.mTaglineMessageRv.setVisibility(0);
                return;
            }
        }
        if (pictorialWallpaperInfo instanceof LHPictorialWallpaperInfo) {
            LHPictorialWallpaperInfo lHPictorialWallpaperInfo = (LHPictorialWallpaperInfo) pictorialWallpaperInfo;
            int showTagline2 = lHPictorialWallpaperInfo.getShowTagline();
            LinearLayout linearLayout3 = this.mTaglineMessageRv;
            if (showTagline2 == 0) {
                linearLayout3.setVisibility(8);
                return;
            }
            linearLayout3.setVisibility(0);
            if (!TextUtils.isEmpty(lHPictorialWallpaperInfo.getTextContent())) {
                this.mContentString = lHPictorialWallpaperInfo.getTextContent();
                this.mTitleContentView.setVisibility(0);
                this.mTitleContentView.setText(this.mContentString);
            }
            if (TextUtils.isEmpty(lHPictorialWallpaperInfo.getTextTitle())) {
                this.mTvContentTextView.setVisibility(8);
            } else {
                this.mTitleString = lHPictorialWallpaperInfo.getTextTitle();
                this.mTvContentTextView.setVisibility(0);
                this.mTvContentTextView.setText(this.mTitleString);
            }
            if (TextUtils.isEmpty(lHPictorialWallpaperInfo.getSubTitle())) {
                this.mSubTitleTextView.setVisibility(8);
            } else {
                this.mSubtextString = lHPictorialWallpaperInfo.getSubTitle();
                this.mSubTitleTextView.setVisibility(0);
                this.mSubTitleTextView.setText(this.mSubtextString);
            }
            if (!TextUtils.isEmpty(lHPictorialWallpaperInfo.getClickText())) {
                this.mCtaString = lHPictorialWallpaperInfo.getClickText();
                this.mClickCtaTextView.setVisibility(0);
                this.mClickCtaTextView.setText(this.mCtaString);
                if (!TextUtils.isEmpty(lHPictorialWallpaperInfo.getTaglineCtaBackgroundColor())) {
                    this.mCtaBackgroundColor = lHPictorialWallpaperInfo.getTaglineCtaBackgroundColor();
                    GradientDrawable gradientDrawable8 = (GradientDrawable) this.mClickCtaTextView.getBackground();
                    if (gradientDrawable8 != null) {
                        gradientDrawable8.setColor(Color.parseColor(this.mCtaBackgroundColor));
                    }
                }
            }
            if (!TextUtils.isEmpty(lHPictorialWallpaperInfo.getTaglineBackgroundColor())) {
                this.mContextBackgroundColor = lHPictorialWallpaperInfo.getTaglineBackgroundColor();
                GradientDrawable gradientDrawable9 = (GradientDrawable) this.mTaglineMessageRv.getBackground();
                if (gradientDrawable9 != null) {
                    gradientDrawable9.setColor(Color.parseColor(this.mContextBackgroundColor));
                }
            }
            if (!TextUtils.isEmpty(lHPictorialWallpaperInfo.getLogoImg())) {
                this.mLogoImageView.setVisibility(0);
                this.mLogoTextView.setVisibility(8);
                this.mLogoImageView.setImageURI(Uri.parse(lHPictorialWallpaperInfo.getLogoImg()));
            }
            if (this.mLogoImageView.getVisibility() != 8 || TextUtils.isEmpty(lHPictorialWallpaperInfo.getLogoText())) {
                this.mLogoTextView.setVisibility(8);
            } else {
                this.mLogoString = lHPictorialWallpaperInfo.getLogoText();
                this.mLogoTextView.setVisibility(0);
                this.mLogoTextView.setText(this.mLogoString);
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(lHPictorialWallpaperInfo.getLiftImg());
            ImageView imageView2 = this.mLiveIconImageView;
            if (zIsEmpty2) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                this.mLiveIconImageView.setImageURI(Uri.parse(lHPictorialWallpaperInfo.getLiftImg()));
            }
            if (this.mTitleContentView.getVisibility() == 8 && this.mSubTitleTextView.getVisibility() == 8 && this.mTvContentTextView.getVisibility() == 8) {
                this.mTaglineMessageRv.setVisibility(8);
            } else {
                this.mTaglineMessageRv.setVisibility(0);
            }
        }
    }

    public TagLineMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, -1, -1);
    }

    public TagLineMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
