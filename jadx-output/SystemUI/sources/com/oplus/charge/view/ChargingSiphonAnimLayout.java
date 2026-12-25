package com.oplus.charge.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.LocaleList;
import android.os.SystemProperties;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.oplus.charge.model.OplusChargeInfo;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.viewmodel.IChargeAnimFadeOut;
import com.oplus.charge.viewmodel.IUpdateChargingAnimCallback;
import com.oplus.charge.viewmodel.OplusChargeAnimImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimImpl$fadeOutListener$1;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ChargingSiphonAnimLayout extends FrameLayout implements IUpdateChargingAnimCallback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public WiredChargingNormalAnimationView mAnimationView;
    public IChargeAnimFadeOut mCallback;
    public final AnonymousClass1 mCancelAnimationRunnable;
    public int mChargerTechnology;
    public boolean mChargingAnimRunning;
    public String mCurrentLanguage;
    public final Handler mHandler;
    public String mLanguageTag;
    public FrameChargeLevelAndLogoView mLevelAndLogoView;
    public ValueAnimator mNormalAlphaFadeoutAnim;
    public boolean mSingleSmartCharge;
    public final ChargingSiphonAnimLayout$$ExternalSyntheticLambda0 mStopAnimationRunnable;
    public AnimatorSet mTransitionAnimSet;
    public ValueAnimator mVoocAlphaFadeinAnim;
    public WiredChargingVoocAnimationView mVoocAnimationView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.ChargingSiphonAnimLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ChargingSiphonAnimLayout this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ChargeLogUtil.i("ChargingSiphonAnimLayout", "mCancelAnimationRunnable, run : " + this.this$0.mCallback);
            IChargeAnimFadeOut iChargeAnimFadeOut = this.this$0.mCallback;
            if (iChargeAnimFadeOut == null) {
                ChargeLogUtil.warning("ChargingSiphonAnimLayout", "callback is null");
            } else {
                ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "onAnimFadeOut");
                ((OplusChargeAnimImpl$fadeOutListener$1) iChargeAnimFadeOut).this$0.removeView();
            }
        }
    }

    public ChargingSiphonAnimLayout(Context context, AttributeSet attributeSet) throws NumberFormatException {
        int initialDisplayDensity = ChargeUtil.getInitialDisplayDensity();
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.densityDpi = initialDisplayDensity;
        super(context.createConfigurationContext(configuration), attributeSet);
        ChargingSiphonAnimLayout$$ExternalSyntheticLambda0 chargingSiphonAnimLayout$$ExternalSyntheticLambda0 = new ChargingSiphonAnimLayout$$ExternalSyntheticLambda0();
        chargingSiphonAnimLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStopAnimationRunnable = chargingSiphonAnimLayout$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelAnimationRunnable = anonymousClass1;
        this.mHandler = new Handler();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Configuration configuration = getResources().getConfiguration();
        LocaleList locales = configuration.getLocales();
        Locale locale = locales.get(0);
        this.mLanguageTag = locales.toLanguageTags();
        String language = locale != null ? locale.getLanguage() : null;
        this.mCurrentLanguage = language;
        this.mLevelAndLogoView.onLocaleChanged(language, this.mLanguageTag, configuration.getLayoutDirection());
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onCancel() {
        this.mChargingAnimRunning = false;
        this.mLevelAndLogoView.startLevelAndLogoFadeoutAnimation();
        ChargeLogUtil.i("ChargingSiphonAnimLayout", "cancelChargingAnimation, mAnimationView: " + this.mAnimationView + ", mNormalAlphaFadeoutAnim: " + this.mNormalAlphaFadeoutAnim);
        if (ChargeUtil.isSuperVoocCharge(this.mChargerTechnology) && ChargeUtil.mHasVoocFrame) {
            this.mVoocAnimationView.cancelAnimation();
        } else {
            this.mAnimationView.cancelAnimation();
        }
        ValueAnimator valueAnimator = this.mNormalAlphaFadeoutAnim;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mNormalAlphaFadeoutAnim = null;
        }
        ValueAnimator valueAnimator2 = this.mVoocAlphaFadeinAnim;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
            this.mVoocAlphaFadeinAnim = null;
        }
        AnimatorSet animatorSet = this.mTransitionAnimSet;
        if (animatorSet != null) {
            animatorSet.end();
            this.mTransitionAnimSet = null;
        }
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onChargingAnimChanged(OplusChargeInfo oplusChargeInfo, boolean z) {
        this.mChargerTechnology = oplusChargeInfo.getChargerTechnology();
        this.mSingleSmartCharge = oplusChargeInfo.isSupportSingleSmartCharge;
        FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.mLevelAndLogoView;
        if (frameChargeLevelAndLogoView != null) {
            frameChargeLevelAndLogoView.updateChargeAnim(oplusChargeInfo);
        }
        this.mChargingAnimRunning = false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LocaleList locales = configuration.getLocales();
        Locale locale = locales.get(0);
        String languageTags = locales.toLanguageTags();
        String language = locale != null ? locale.getLanguage() : null;
        if (this.mLanguageTag == languageTags && this.mCurrentLanguage == language) {
            return;
        }
        this.mLanguageTag = languageTags;
        this.mCurrentLanguage = language;
        this.mLevelAndLogoView.onLocaleChanged(language, languageTags, configuration.getLayoutDirection());
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ChargeLogUtil.i("ChargingSiphonAnimLayout", "onFinishInflate()");
        this.mAnimationView = (WiredChargingNormalAnimationView) findViewById(R.id.wired_charging_normal_animation_view);
        this.mVoocAnimationView = (WiredChargingVoocAnimationView) findViewById(R.id.wired_charging_vooc_animation_view);
        this.mLevelAndLogoView = (FrameChargeLevelAndLogoView) findViewById(R.id.oplus_charge_level_and_logo);
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onPause() {
        this.mChargingAnimRunning = false;
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onResume() {
        ValueAnimator valueAnimatorOfFloat;
        ChargeLogUtil.i("ChargingSiphonAnimLayout", "startChargingAnimation, mChargingAnimRunning=" + this.mChargingAnimRunning);
        if (this.mChargingAnimRunning) {
            return;
        }
        final int i = 1;
        if (ChargeUtil.isSuperVoocCharge(this.mChargerTechnology) && ChargeUtil.mHasVoocFrame) {
            ChargeLogUtil.i("ChargingSiphonAnimLayout", "vooc charge");
            this.mVoocAnimationView.startAnimation();
            if (this.mTransitionAnimSet == null && (valueAnimatorOfFloat = this.mNormalAlphaFadeoutAnim) == null && this.mVoocAlphaFadeinAnim == null) {
                final int i2 = 0;
                if (valueAnimatorOfFloat == null) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setStartDelay(500L);
                    valueAnimatorOfFloat.setDuration(1000L);
                    ChargingSiphonAnimLayout$$ExternalSyntheticLambda1 chargingSiphonAnimLayout$$ExternalSyntheticLambda1 = new ChargingSiphonAnimLayout$$ExternalSyntheticLambda1(1);
                    chargingSiphonAnimLayout$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(chargingSiphonAnimLayout$$ExternalSyntheticLambda1);
                    valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.charge.view.ChargingSiphonAnimLayout.2
                        public final /* synthetic */ ChargingSiphonAnimLayout this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            switch (i2) {
                                case 0:
                                    this.this$0.mAnimationView.stopAllAnimation();
                                    this.this$0.mAnimationView.setVisibility(8);
                                    break;
                                default:
                                    super.onAnimationEnd(animator);
                                    break;
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            switch (i2) {
                                case 1:
                                    this.this$0.mVoocAnimationView.setVisibility(0);
                                    break;
                                default:
                                    super.onAnimationStart(animator);
                                    break;
                            }
                        }
                    });
                }
                this.mNormalAlphaFadeoutAnim = valueAnimatorOfFloat;
                ValueAnimator valueAnimatorOfFloat2 = this.mVoocAlphaFadeinAnim;
                if (valueAnimatorOfFloat2 == null) {
                    valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.setDuration(1000L);
                    ChargingSiphonAnimLayout$$ExternalSyntheticLambda1 chargingSiphonAnimLayout$$ExternalSyntheticLambda12 = new ChargingSiphonAnimLayout$$ExternalSyntheticLambda1(0);
                    chargingSiphonAnimLayout$$ExternalSyntheticLambda12.f$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat2.addUpdateListener(chargingSiphonAnimLayout$$ExternalSyntheticLambda12);
                    valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.charge.view.ChargingSiphonAnimLayout.2
                        public final /* synthetic */ ChargingSiphonAnimLayout this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            switch (i) {
                                case 0:
                                    this.this$0.mAnimationView.stopAllAnimation();
                                    this.this$0.mAnimationView.setVisibility(8);
                                    break;
                                default:
                                    super.onAnimationEnd(animator);
                                    break;
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            switch (i) {
                                case 1:
                                    this.this$0.mVoocAnimationView.setVisibility(0);
                                    break;
                                default:
                                    super.onAnimationStart(animator);
                                    break;
                            }
                        }
                    });
                }
                this.mVoocAlphaFadeinAnim = valueAnimatorOfFloat2;
                AnimatorSet animatorSet = new AnimatorSet();
                this.mTransitionAnimSet = animatorSet;
                animatorSet.playTogether(this.mNormalAlphaFadeoutAnim, this.mVoocAlphaFadeinAnim);
                this.mTransitionAnimSet.start();
            }
        } else {
            ChargeLogUtil.i("ChargingSiphonAnimLayout", "normal charge");
            this.mAnimationView.startAnimation();
        }
        this.mChargingAnimRunning = true;
        FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.mLevelAndLogoView;
        if (frameChargeLevelAndLogoView != null) {
            frameChargeLevelAndLogoView.showSmartOrArcticChargeAnim(this.mSingleSmartCharge);
        }
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onSingleSpeedUpCharge() {
        FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.mLevelAndLogoView;
        if (frameChargeLevelAndLogoView != null) {
            frameChargeLevelAndLogoView.changeToSpeedUpCharge();
        }
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onUpdateLevel(int i) {
        FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.mLevelAndLogoView;
        if (frameChargeLevelAndLogoView != null) {
            frameChargeLevelAndLogoView.updateBatteryLevelView(i);
        }
    }

    public void setFadeOutCallback(IChargeAnimFadeOut iChargeAnimFadeOut) {
        this.mCallback = iChargeAnimFadeOut;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
        }
    }

    public final void showChargingAnimLayout() {
        if (getVisibility() == 0) {
            FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.mLevelAndLogoView;
            if (frameChargeLevelAndLogoView == null || frameChargeLevelAndLogoView.getVisibility() == 0) {
                return;
            }
            this.mLevelAndLogoView.startLevelAndLogoFadeinAnimation();
            return;
        }
        setVisibility(0);
        Typeface typeface = ChargeUtil.mTypeface;
        try {
            if (Integer.parseInt(SystemProperties.get("ro.sys.charge.anim.dontshowlevel", "0")) != 0) {
                ChargeLogUtil.i("ChargingSiphonAnimLayout", "showChargingAnimLayout, ChargeFadeInAnimDontShowLevel");
                return;
            }
        } catch (Throwable th) {
            ChargeLogUtil.warning("ChargeUtil", "isChargeFadeInAnimDontShowLevel e:" + th.getMessage());
        }
        FrameChargeLevelAndLogoView frameChargeLevelAndLogoView2 = this.mLevelAndLogoView;
        if (frameChargeLevelAndLogoView2 != null) {
            frameChargeLevelAndLogoView2.startLevelAndLogoFadeinAnimation();
        }
    }

    public ChargingSiphonAnimLayout(Context context) {
        this(context, null);
    }
}
