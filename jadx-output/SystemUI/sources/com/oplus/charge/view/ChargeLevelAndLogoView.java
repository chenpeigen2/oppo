package com.oplus.charge.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.charge.BatteryLevelToDecimalHelper;
import com.oplus.charge.model.OplusChargeInfo;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChargeLevelAndLogoView extends RelativeLayout implements BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback {
    public static final Companion Companion = new Companion();
    private static final String DOT = ".";
    private static final String TAG = "ChargingLevelAndLogoView";
    private TextView batteryLevelPercent;
    public boolean canAcceptLongClick;
    private final Runnable changeToSpeedChargeText;
    private ImageView chargeIcon;
    private GradientColorTextView chargeLevelView;
    private ImageView chargeTechLogo;
    private TextView chargeWattage;
    public int chargerTechnology;
    private String currentLocale;
    private StringBuilder dualDecimalLevel;
    public boolean fadeinAnimating;
    public boolean fadeoutAnimating;
    private final Handler handler;
    private LinearLayout iconTechWattageLayout;
    private LinearLayout iconTechWattageSubLayout;
    public boolean isShowWattage;
    public boolean isSuperVooc;
    public boolean isSupportSingleSmartCharge;
    public boolean isVooc;
    public boolean isWirelessCharge;
    private String lastFontVariation;
    public int level;
    private ValueAnimator levelAndLogoAlphaFadeAnimation;
    private BatteryLevelToDecimalHelper levelToDecimalHelper;
    private ObjectAnimator logoAlphaFadeinAnimation;
    public boolean singleSpeedChargeTriggered;
    private LinearLayout techWattageLayout;
    private LinearLayout tipsLayout;
    private TextView tipsTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.ChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ChargeLevelAndLogoView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.ChargeLevelAndLogoView$onFinishInflate$1, reason: invalid class name and case insensitive filesystem */
    public final class C19431 implements TextWatcher {
        public /* synthetic */ ChargeLevelAndLogoView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextView textView = this.this$0.tipsTextView;
            if (textView != null) {
                ChargeLevelAndLogoView chargeLevelAndLogoView = this.this$0;
                ChargeLevelAndLogoView$changeToSpeedChargeText$1 chargeLevelAndLogoView$changeToSpeedChargeText$1 = new ChargeLevelAndLogoView$changeToSpeedChargeText$1(1);
                chargeLevelAndLogoView$changeToSpeedChargeText$1.this$0 = chargeLevelAndLogoView;
                VarHandle.storeStoreFence();
                textView.post(chargeLevelAndLogoView$changeToSpeedChargeText$1);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeLevelAndLogoView(Context context, AttributeSet attributeSet) {
        super(context.getResources().getConfiguration().densityDpi != 296 ? ChargeUtil.updateDisplayConfiguration(context) : context, attributeSet);
        Companion.getClass();
        this.currentLocale = "zh-CN";
        this.handler = new Handler();
        ChargeLevelAndLogoView$changeToSpeedChargeText$1 chargeLevelAndLogoView$changeToSpeedChargeText$1 = new ChargeLevelAndLogoView$changeToSpeedChargeText$1(0);
        chargeLevelAndLogoView$changeToSpeedChargeText$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.changeToSpeedChargeText = chargeLevelAndLogoView$changeToSpeedChargeText$1;
    }

    public static final void access$relinesTipsTextView(ChargeLevelAndLogoView chargeLevelAndLogoView) {
        TextView textView = chargeLevelAndLogoView.tipsTextView;
        Integer numValueOf = textView != null ? Integer.valueOf(textView.getLineCount()) : null;
        TextView textView2 = chargeLevelAndLogoView.tipsTextView;
        ChargeLogUtil.d(TAG, "relinesTipsTextView " + numValueOf + " " + ((Object) (textView2 != null ? textView2.getText() : null)));
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            TextView textView3 = chargeLevelAndLogoView.tipsTextView;
            if (iIntValue >= 3) {
                if (textView3 != null) {
                    textView3.setSingleLine(true);
                }
                TextView textView4 = chargeLevelAndLogoView.tipsTextView;
                if (textView4 != null) {
                    textView4.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
                TextView textView5 = chargeLevelAndLogoView.tipsTextView;
                if (textView5 != null) {
                    textView5.setSelected(true);
                }
            } else {
                if (textView3 != null) {
                    textView3.setGravity(17);
                }
                TextView textView6 = chargeLevelAndLogoView.tipsTextView;
                if (textView6 != null) {
                    textView6.setLineSpacing(0.0f, 1.1f);
                }
            }
        }
        TextView textView7 = chargeLevelAndLogoView.tipsTextView;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
    }

    private final void setCurrentLocale(String str) {
        this.currentLocale = str;
    }

    private final void setLevelVariationSettings(boolean z) {
        GradientColorTextView gradientColorTextView = this.chargeLevelView;
        if (gradientColorTextView != null) {
            gradientColorTextView.setGradientColor(z);
        }
        GradientColorTextView gradientColorTextView2 = this.chargeLevelView;
        if (gradientColorTextView2 != null) {
            gradientColorTextView2.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTipsText(String str) {
        TextView textView = this.tipsTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        TextView textView2 = this.tipsTextView;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    public final void changeToSpeedUpCharge() throws Resources.NotFoundException {
        if (this.handler.hasCallbacks(this.changeToSpeedChargeText)) {
            this.handler.removeCallbacks(this.changeToSpeedChargeText);
        }
        setTipsText("");
        this.canAcceptLongClick = false;
        this.singleSpeedChargeTriggered = true;
        setLevelVariationSettings(true);
        updateAllIconAndBg();
    }

    public final void createLevelAndLogoFadeAnimation(boolean z) {
        ChargeLogUtil.d(TAG, "createLevelAndLogoFadeAnimation fadein: " + z);
        final int i = 0;
        float alpha = 1.0f;
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.levelAndLogoAlphaFadeAnimation = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(500L);
            }
            PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
            ValueAnimator valueAnimator = this.levelAndLogoAlphaFadeAnimation;
            if (valueAnimator != null) {
                valueAnimator.setInterpolator(pathInterpolator);
            }
            ValueAnimator valueAnimator2 = this.levelAndLogoAlphaFadeAnimation;
            if (valueAnimator2 != null) {
                valueAnimator2.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.charge.view.ChargeLevelAndLogoView.createLevelAndLogoFadeAnimation.1
                    public final /* synthetic */ ChargeLevelAndLogoView this$0;

                    {
                        this.this$0 = this;
                    }

                    private final void onAnimationStart$com$oplus$charge$view$ChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$2(Animator animator) {
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Float fValueOf;
                        switch (i) {
                            case 0:
                                this.this$0.setFadeinAnimating(false);
                                this.this$0.levelAndLogoAlphaFadeAnimation = null;
                                if (LogUtil.panicEnabled) {
                                    int visibility = this.this$0.getVisibility();
                                    boolean zIsShown = this.this$0.isShown();
                                    Object parent = this.this$0.getParent();
                                    View view = parent instanceof View ? (View) parent : null;
                                    Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
                                    Object parent2 = this.this$0.getParent();
                                    View view2 = parent2 instanceof View ? (View) parent2 : null;
                                    fValueOf = view2 != null ? Float.valueOf(view2.getAlpha()) : null;
                                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeIn onAnimationEnd: visibility=", visibility, ", isShown=", ", parentVisibility=", zIsShown);
                                    sbM.append(numValueOf);
                                    sbM.append(", parentAlpha=");
                                    sbM.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM.toString());
                                    break;
                                }
                                break;
                            default:
                                this.this$0.setVisibility(8);
                                this.this$0.setFadeoutAnimating(false);
                                this.this$0.levelAndLogoAlphaFadeAnimation = null;
                                if (LogUtil.panicEnabled) {
                                    int visibility2 = this.this$0.getVisibility();
                                    boolean zIsShown2 = this.this$0.isShown();
                                    Object parent3 = this.this$0.getParent();
                                    View view3 = parent3 instanceof View ? (View) parent3 : null;
                                    Integer numValueOf2 = view3 != null ? Integer.valueOf(view3.getVisibility()) : null;
                                    Object parent4 = this.this$0.getParent();
                                    View view4 = parent4 instanceof View ? (View) parent4 : null;
                                    fValueOf = view4 != null ? Float.valueOf(view4.getAlpha()) : null;
                                    StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeoutAlpha onAnimationEnd: visibility=", visibility2, ", isShown=", ", parentVisibility=", zIsShown2);
                                    sbM2.append(numValueOf2);
                                    sbM2.append(", parentAlpha=");
                                    sbM2.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM2.toString());
                                    break;
                                }
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        switch (i) {
                            case 0:
                                this.this$0.setVisibility(0);
                                if (LogUtil.panicEnabled) {
                                    int visibility = this.this$0.getVisibility();
                                    boolean zIsShown = this.this$0.isShown();
                                    Object parent = this.this$0.getParent();
                                    View view = parent instanceof View ? (View) parent : null;
                                    Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
                                    Object parent2 = this.this$0.getParent();
                                    View view2 = parent2 instanceof View ? (View) parent2 : null;
                                    Float fValueOf = view2 != null ? Float.valueOf(view2.getAlpha()) : null;
                                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeIn onAnimationStart: visibility=", visibility, ", isShown=", ", parentVisibility=", zIsShown);
                                    sbM.append(numValueOf);
                                    sbM.append(", parentAlpha=");
                                    sbM.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM.toString());
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        } else {
            if (this.fadeinAnimating && this.levelAndLogoAlphaFadeAnimation != null) {
                alpha = getAlpha();
                ChargeLogUtil.d(TAG, "createLevelAndLogoFadeAnimation fadeout alpha: " + alpha);
                ValueAnimator valueAnimator3 = this.levelAndLogoAlphaFadeAnimation;
                if (valueAnimator3 != null) {
                    valueAnimator3.end();
                }
            }
            final int i2 = 1;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(alpha, 0.0f);
            this.levelAndLogoAlphaFadeAnimation = valueAnimatorOfFloat2;
            if (valueAnimatorOfFloat2 != null) {
                valueAnimatorOfFloat2.setDuration(500L);
            }
            ValueAnimator valueAnimator4 = this.levelAndLogoAlphaFadeAnimation;
            if (valueAnimator4 != null) {
                valueAnimator4.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.charge.view.ChargeLevelAndLogoView.createLevelAndLogoFadeAnimation.1
                    public final /* synthetic */ ChargeLevelAndLogoView this$0;

                    {
                        this.this$0 = this;
                    }

                    private final void onAnimationStart$com$oplus$charge$view$ChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$2(Animator animator) {
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Float fValueOf;
                        switch (i2) {
                            case 0:
                                this.this$0.setFadeinAnimating(false);
                                this.this$0.levelAndLogoAlphaFadeAnimation = null;
                                if (LogUtil.panicEnabled) {
                                    int visibility = this.this$0.getVisibility();
                                    boolean zIsShown = this.this$0.isShown();
                                    Object parent = this.this$0.getParent();
                                    View view = parent instanceof View ? (View) parent : null;
                                    Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
                                    Object parent2 = this.this$0.getParent();
                                    View view2 = parent2 instanceof View ? (View) parent2 : null;
                                    fValueOf = view2 != null ? Float.valueOf(view2.getAlpha()) : null;
                                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeIn onAnimationEnd: visibility=", visibility, ", isShown=", ", parentVisibility=", zIsShown);
                                    sbM.append(numValueOf);
                                    sbM.append(", parentAlpha=");
                                    sbM.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM.toString());
                                    break;
                                }
                                break;
                            default:
                                this.this$0.setVisibility(8);
                                this.this$0.setFadeoutAnimating(false);
                                this.this$0.levelAndLogoAlphaFadeAnimation = null;
                                if (LogUtil.panicEnabled) {
                                    int visibility2 = this.this$0.getVisibility();
                                    boolean zIsShown2 = this.this$0.isShown();
                                    Object parent3 = this.this$0.getParent();
                                    View view3 = parent3 instanceof View ? (View) parent3 : null;
                                    Integer numValueOf2 = view3 != null ? Integer.valueOf(view3.getVisibility()) : null;
                                    Object parent4 = this.this$0.getParent();
                                    View view4 = parent4 instanceof View ? (View) parent4 : null;
                                    fValueOf = view4 != null ? Float.valueOf(view4.getAlpha()) : null;
                                    StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeoutAlpha onAnimationEnd: visibility=", visibility2, ", isShown=", ", parentVisibility=", zIsShown2);
                                    sbM2.append(numValueOf2);
                                    sbM2.append(", parentAlpha=");
                                    sbM2.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM2.toString());
                                    break;
                                }
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        switch (i2) {
                            case 0:
                                this.this$0.setVisibility(0);
                                if (LogUtil.panicEnabled) {
                                    int visibility = this.this$0.getVisibility();
                                    boolean zIsShown = this.this$0.isShown();
                                    Object parent = this.this$0.getParent();
                                    View view = parent instanceof View ? (View) parent : null;
                                    Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
                                    Object parent2 = this.this$0.getParent();
                                    View view2 = parent2 instanceof View ? (View) parent2 : null;
                                    Float fValueOf = view2 != null ? Float.valueOf(view2.getAlpha()) : null;
                                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("fadeIn onAnimationStart: visibility=", visibility, ", isShown=", ", parentVisibility=", zIsShown);
                                    sbM.append(numValueOf);
                                    sbM.append(", parentAlpha=");
                                    sbM.append(fValueOf);
                                    ChargeLogUtil.i(ChargeLevelAndLogoView.TAG, sbM.toString());
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        ValueAnimator valueAnimator5 = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator5 != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator5.addUpdateListener(anonymousClass3);
        }
    }

    public final boolean getFadeinAnimating() {
        return this.fadeinAnimating;
    }

    public final boolean getFadeoutAnimating() {
        return this.fadeoutAnimating;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ChargeLogUtil.d(TAG, "onConfigurationChanged");
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        TextView textView;
        GradientColorTextView gradientColorTextView;
        super.onFinishInflate();
        this.chargeLevelView = (GradientColorTextView) findViewById(R.id.oplus_charge_level);
        this.batteryLevelPercent = (TextView) findViewById(R.id.oplus_charge_percent);
        this.chargeTechLogo = (ImageView) findViewById(R.id.oplus_charge_tech_logo);
        this.chargeIcon = (ImageView) findViewById(R.id.oplus_charge_icon);
        this.chargeWattage = (TextView) findViewById(R.id.oplus_charge_wattage);
        TextView textView2 = (TextView) findViewById(R.id.tips_text);
        this.tipsTextView = textView2;
        if (textView2 != null) {
            C19431 c19431 = new C19431();
            c19431.this$0 = this;
            VarHandle.storeStoreFence();
            textView2.addTextChangedListener(c19431);
        }
        this.iconTechWattageLayout = (LinearLayout) findViewById(R.id.icon_tech_wattage_layout);
        this.iconTechWattageSubLayout = (LinearLayout) findViewById(R.id.icon_tech_wattage_sub_layout);
        this.techWattageLayout = (LinearLayout) findViewById(R.id.tech_wattage_layout);
        this.tipsLayout = (LinearLayout) findViewById(R.id.tips_layout);
        this.levelToDecimalHelper = BatteryLevelToDecimalHelper.getInstance();
        GradientColorTextView gradientColorTextView2 = this.chargeLevelView;
        if (gradientColorTextView2 != null) {
            gradientColorTextView2.setGradientColor(false);
        }
        Typeface sansTypefaceWithWeight = ChargeUtil.getSansTypefaceWithWeight(getContext(), KeyguardUtils.FONT_VARIATION_CLOCK_HOUR_WGHT_VALUE);
        if (sansTypefaceWithWeight != null && (gradientColorTextView = this.chargeLevelView) != null) {
            gradientColorTextView.setTypeface(sansTypefaceWithWeight);
        }
        Typeface sansTypeFace = ChargeUtil.getSansTypeFace(getContext());
        if (sansTypeFace != null && (textView = this.batteryLevelPercent) != null) {
            textView.setTypeface(sansTypeFace);
        }
        if (ChargeUtil.sIsSubDisplayShow) {
            ChargeLogUtil.d(TAG, "switch to sub display layout params");
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = (int) (layoutParams2.bottomMargin * 0.63559324f);
                setLayoutParams(layoutParams2);
            }
            TextView textView3 = this.batteryLevelPercent;
            ViewGroup.LayoutParams layoutParams3 = textView3 != null ? textView3.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.bottomMargin = (int) (layoutParams4.bottomMargin * 0.63559324f);
                layoutParams4.setMarginStart((int) (layoutParams4.getMarginStart() * 0.63559324f));
                TextView textView4 = this.batteryLevelPercent;
                if (textView4 != null) {
                    textView4.setLayoutParams(layoutParams4);
                }
            }
            LinearLayout linearLayout = this.tipsLayout;
            ViewGroup.LayoutParams layoutParams5 = linearLayout != null ? linearLayout.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.bottomMargin = (int) (layoutParams6.bottomMargin * 0.63559324f);
                LinearLayout linearLayout2 = this.tipsLayout;
                if (linearLayout2 != null) {
                    linearLayout2.setLayoutParams(layoutParams6);
                }
            }
            TextView textView5 = this.chargeWattage;
            ViewGroup.LayoutParams layoutParams7 = textView5 != null ? textView5.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.topMargin = (int) (layoutParams8.topMargin * 0.63559324f);
                TextView textView6 = this.chargeWattage;
                if (textView6 != null) {
                    textView6.setLayoutParams(layoutParams8);
                }
            }
            TextView textView7 = this.tipsTextView;
            ViewGroup.LayoutParams layoutParams9 = textView7 != null ? textView7.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.width = (int) (layoutParams10.width * 0.63559324f);
                TextView textView8 = this.tipsTextView;
                if (textView8 != null) {
                    textView8.setLayoutParams(layoutParams10);
                }
            }
            LinearLayout linearLayout3 = this.iconTechWattageLayout;
            ViewGroup.LayoutParams layoutParams11 = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams12 = layoutParams11 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams11 : null;
            if (layoutParams12 != null) {
                layoutParams12.topMargin = (int) (layoutParams12.topMargin * 0.63559324f);
                layoutParams12.height = (int) (layoutParams12.height * 0.63559324f);
                LinearLayout linearLayout4 = this.iconTechWattageLayout;
                if (linearLayout4 != null) {
                    linearLayout4.setLayoutParams(layoutParams12);
                }
            }
            LinearLayout linearLayout5 = this.iconTechWattageSubLayout;
            ViewGroup.LayoutParams layoutParams13 = linearLayout5 != null ? linearLayout5.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams14 = layoutParams13 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams13 : null;
            if (layoutParams14 != null) {
                layoutParams14.height = (int) (layoutParams14.height * 0.63559324f);
                LinearLayout linearLayout6 = this.iconTechWattageSubLayout;
                if (linearLayout6 != null) {
                    linearLayout6.setLayoutParams(layoutParams14);
                }
            }
            LinearLayout linearLayout7 = this.techWattageLayout;
            Object layoutParams15 = linearLayout7 != null ? linearLayout7.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams16 = layoutParams15 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams15 : null;
            if (layoutParams16 != null) {
                layoutParams16.setMarginStart((int) (layoutParams16.getMarginStart() * 0.63559324f));
                LinearLayout linearLayout8 = this.techWattageLayout;
                if (linearLayout8 != null) {
                    linearLayout8.setLayoutParams(layoutParams16);
                }
            }
            TextView textView9 = this.tipsTextView;
            if (textView9 != null) {
                updateTextSize(textView9, R.dimen.oplus_charge_tips_text_size);
            }
            TextView textView10 = this.chargeLevelView;
            if (textView10 != null) {
                updateTextSize(textView10, R.dimen.oplus_charge_anim_level_font_size);
            }
            TextView textView11 = this.batteryLevelPercent;
            if (textView11 != null) {
                updateTextSize(textView11, R.dimen.oplus_charge_anim_percent_size);
            }
            TextView textView12 = this.chargeWattage;
            if (textView12 != null) {
                updateTextSize(textView12, R.dimen.oplus_charge_wattage_textSize);
            }
        }
        requestLayout();
    }

    public final void onLocaleChanged(String str, String str2, int i) throws Resources.NotFoundException {
        List listEmptyList;
        List<String> listSplit = new Regex(",").split(str2, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        setCurrentLocale(((String[]) listEmptyList.toArray(new String[0]))[0]);
        int i2 = this.level;
        if (i2 >= 0) {
            updateBatteryLevelView(i2);
        }
        updateAllIconAndBg();
    }

    public final void setFadeinAnimating(boolean z) {
        this.fadeinAnimating = z;
    }

    public final void setFadeoutAnimating(boolean z) {
        this.fadeoutAnimating = z;
    }

    public final void setScaleBackground(TextView textView, int i) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i);
        textView.setBackground(drawable);
        if (ChargeUtil.sIsSubDisplayShow) {
            if (drawable != null) {
                textView.getLayoutParams().width = (int) (drawable.getIntrinsicWidth() * 0.63559324f);
            }
            if (drawable != null) {
                textView.getLayoutParams().height = (int) (drawable.getIntrinsicHeight() * 0.63559324f);
            }
        }
    }

    public final void setScaleDrawable(ImageView imageView, int i) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i);
        imageView.setImageDrawable(drawable);
        if (ChargeUtil.sIsSubDisplayShow) {
            if (drawable != null) {
                imageView.getLayoutParams().width = (int) (drawable.getIntrinsicWidth() * 0.63559324f);
            }
            if (drawable != null) {
                imageView.getLayoutParams().height = (int) (drawable.getIntrinsicHeight() * 0.63559324f);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
            if (LogUtil.panicEnabled) {
                ChargeLogUtil.d(TAG, "setVisibility=" + i);
            }
        }
    }

    public final boolean showCNChargeTechLogo() {
        return "zh-CN".equals(this.currentLocale) || StringsKt__StringsJVMKt.startsWith(this.currentLocale, "zh-Hans", false);
    }

    public final void showSmartOrArcticChargeAnim(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        ChargeLogUtil.i(TAG, "showSmartOrArcticChargeAnim");
        if (this.handler.hasCallbacks(this.changeToSpeedChargeText)) {
            this.handler.removeCallbacks(this.changeToSpeedChargeText);
        }
        TextView textView = this.tipsTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        if (z) {
            setTipsText(getResources().getString(R.string.arctic_mode_started));
            if (this.singleSpeedChargeTriggered) {
                this.singleSpeedChargeTriggered = false;
                setLevelVariationSettings(false);
                updateAllIconAndBg();
                return;
            }
            return;
        }
        if (!this.isSupportSingleSmartCharge) {
            Typeface typeface = ChargeUtil.mTypeface;
            if (i < 65 || !z2) {
                setTipsText("");
                return;
            }
            setTipsText(getResources().getString(R.string.smart_charging));
            if (this.singleSpeedChargeTriggered) {
                this.singleSpeedChargeTriggered = false;
                setLevelVariationSettings(false);
                updateAllIconAndBg();
                return;
            }
            return;
        }
        this.canAcceptLongClick = true;
        if (this.singleSpeedChargeTriggered) {
            return;
        }
        if (!z2) {
            if (ChargeUtil.getCurrentUser() == 0) {
                setTipsText(getResources().getString(R.string.long_press_to_speed));
            }
        } else {
            setTipsText(getResources().getString(R.string.smart_charging));
            if (ChargeUtil.getCurrentUser() == 0) {
                this.handler.postDelayed(this.changeToSpeedChargeText, 2000L);
            }
        }
    }

    public final void startLevelAndLogoFadeinAnimation() {
        if (this.fadeinAnimating) {
            return;
        }
        createLevelAndLogoFadeAnimation(true);
        ValueAnimator valueAnimator = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        this.fadeinAnimating = true;
    }

    public final void startLevelAndLogoFadeoutAnimation() {
        if (this.fadeoutAnimating) {
            ChargeLogUtil.d(TAG, "startLevelAndLogoFadeoutAnimation already, return");
            return;
        }
        this.fadeoutAnimating = true;
        createLevelAndLogoFadeAnimation(false);
        ValueAnimator valueAnimator = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper = this.levelToDecimalHelper;
        if (batteryLevelToDecimalHelper != null) {
            batteryLevelToDecimalHelper.stopCalculateBatteryRate();
        }
        ObjectAnimator objectAnimator = this.logoAlphaFadeinAnimation;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.logoAlphaFadeinAnimation = null;
        }
    }

    public final void updateAllIconAndBg() throws Resources.NotFoundException {
        ChargeLogUtil.d(TAG, "updateAllIconAndBg");
        ImageView imageView = this.chargeIcon;
        boolean z = false;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        boolean zIsWirelessVoocCharge = ChargeUtil.isWirelessVoocCharge(this.chargerTechnology, this.isWirelessCharge);
        boolean z2 = this.isWirelessCharge && !ChargeUtil.isSuperVoocCharge(this.chargerTechnology);
        if (zIsWirelessVoocCharge) {
            boolean z3 = this.isShowWattage;
            ImageView imageView2 = this.chargeIcon;
            if (z3) {
                if (imageView2 != null) {
                    setScaleDrawable(imageView2, R.drawable.os15_charge_icon_air_vooc);
                }
            } else if (imageView2 != null) {
                setScaleDrawable(imageView2, R.drawable.os15_charge_icon_air_vooc_no_wattage);
            }
        } else if (z2) {
            ImageView imageView3 = this.chargeIcon;
            if (imageView3 != null) {
                setScaleDrawable(imageView3, R.drawable.os15_charge_icon_air_nomal);
            }
        } else if (this.isSuperVooc) {
            boolean z4 = this.isShowWattage;
            boolean z5 = this.singleSpeedChargeTriggered;
            ImageView imageView4 = this.chargeIcon;
            if (z4) {
                if (z5) {
                    if (imageView4 != null) {
                        setScaleDrawable(imageView4, R.drawable.os15_charge_icon_super_vooc_smart);
                    }
                } else if (imageView4 != null) {
                    setScaleDrawable(imageView4, R.drawable.os15_charge_icon_super_vooc);
                }
            } else if (z5) {
                if (imageView4 != null) {
                    setScaleDrawable(imageView4, R.drawable.os15_charge_icon_super_vooc_no_wattage_smart);
                }
            } else if (imageView4 != null) {
                setScaleDrawable(imageView4, R.drawable.os15_charge_icon_super_vooc_no_wattage);
            }
        } else {
            boolean z6 = this.isVooc;
            ImageView imageView5 = this.chargeIcon;
            if (z6) {
                if (imageView5 != null) {
                    setScaleDrawable(imageView5, R.drawable.os15_charge_icon_vooc);
                }
            } else if (imageView5 != null) {
                setScaleDrawable(imageView5, R.drawable.os15_charge_icon_nomal);
            }
        }
        ImageView imageView6 = this.chargeTechLogo;
        if (imageView6 != null) {
            imageView6.setVisibility(0);
        }
        boolean zIsWirelessVoocCharge2 = ChargeUtil.isWirelessVoocCharge(this.chargerTechnology, this.isWirelessCharge);
        boolean z7 = this.isWirelessCharge;
        int i = this.chargerTechnology;
        if (z7 && !ChargeUtil.isSuperVoocCharge(i)) {
            z = true;
        }
        if (zIsWirelessVoocCharge2) {
            if (this.isShowWattage) {
                boolean zShowCNChargeTechLogo = showCNChargeTechLogo();
                ImageView imageView7 = this.chargeTechLogo;
                if (zShowCNChargeTechLogo) {
                    if (imageView7 != null) {
                        setScaleDrawable(imageView7, R.drawable.os15_charge_tech_air_vooc_cn);
                    }
                } else if (imageView7 != null) {
                    setScaleDrawable(imageView7, R.drawable.os15_charge_tech_air_vooc_en);
                }
            } else {
                boolean zShowCNChargeTechLogo2 = showCNChargeTechLogo();
                ImageView imageView8 = this.chargeTechLogo;
                if (zShowCNChargeTechLogo2) {
                    if (imageView8 != null) {
                        setScaleDrawable(imageView8, R.drawable.os15_charge_tech_air_vooc_cn_no_wattage);
                    }
                } else if (imageView8 != null) {
                    setScaleDrawable(imageView8, R.drawable.os15_charge_tech_air_vooc_en_no_wattage);
                }
            }
        } else if (z) {
            ImageView imageView9 = this.chargeTechLogo;
            if (imageView9 != null) {
                imageView9.setVisibility(8);
            }
        } else if (this.isSuperVooc) {
            if (this.isShowWattage) {
                boolean zShowCNChargeTechLogo3 = showCNChargeTechLogo();
                boolean z8 = this.singleSpeedChargeTriggered;
                ImageView imageView10 = this.chargeTechLogo;
                if (zShowCNChargeTechLogo3) {
                    if (z8) {
                        if (imageView10 != null) {
                            setScaleDrawable(imageView10, R.drawable.os15_charge_tech_super_vooc_cn_smart);
                        }
                    } else if (imageView10 != null) {
                        setScaleDrawable(imageView10, R.drawable.os15_charge_tech_super_vooc_cn);
                    }
                } else if (z8) {
                    if (imageView10 != null) {
                        setScaleDrawable(imageView10, R.drawable.os15_charge_tech_super_vooc_en_smart);
                    }
                } else if (imageView10 != null) {
                    setScaleDrawable(imageView10, R.drawable.os15_charge_tech_super_vooc_en);
                }
            } else {
                boolean zShowCNChargeTechLogo4 = showCNChargeTechLogo();
                boolean z9 = this.singleSpeedChargeTriggered;
                ImageView imageView11 = this.chargeTechLogo;
                if (zShowCNChargeTechLogo4) {
                    if (z9) {
                        if (imageView11 != null) {
                            setScaleDrawable(imageView11, R.drawable.os15_charge_tech_super_vooc_cn_smart_no_wattage);
                        }
                    } else if (imageView11 != null) {
                        setScaleDrawable(imageView11, R.drawable.os15_charge_tech_super_vooc_cn_no_wattage);
                    }
                } else if (z9) {
                    if (imageView11 != null) {
                        setScaleDrawable(imageView11, R.drawable.os15_charge_tech_super_vooc_en_smart_no_wattage);
                    }
                } else if (imageView11 != null) {
                    setScaleDrawable(imageView11, R.drawable.os15_charge_tech_super_vooc_en_no_wattage);
                }
            }
        } else if (this.isVooc) {
            boolean zShowCNChargeTechLogo5 = showCNChargeTechLogo();
            ImageView imageView12 = this.chargeTechLogo;
            if (zShowCNChargeTechLogo5) {
                if (imageView12 != null) {
                    setScaleDrawable(imageView12, R.drawable.os15_charge_tech_vooc_cn);
                }
            } else if (imageView12 != null) {
                setScaleDrawable(imageView12, R.drawable.os15_charge_tech_vooc_en);
            }
        } else {
            ImageView imageView13 = this.chargeTechLogo;
            if (imageView13 != null) {
                imageView13.setVisibility(8);
            }
        }
        if (this.isShowWattage) {
            boolean zShowCNChargeTechLogo6 = showCNChargeTechLogo();
            boolean z10 = this.singleSpeedChargeTriggered;
            TextView textView = this.chargeWattage;
            if (zShowCNChargeTechLogo6) {
                if (z10) {
                    if (textView != null) {
                        setScaleBackground(textView, R.drawable.os15_wattage_bg_cn_smart);
                    }
                } else if (textView != null) {
                    setScaleBackground(textView, R.drawable.os15_wattage_bg_cn);
                }
            } else if (z10) {
                if (textView != null) {
                    setScaleBackground(textView, R.drawable.os15_wattage_bg_en_smart);
                }
            } else if (textView != null) {
                setScaleBackground(textView, R.drawable.os15_wattage_bg_en);
            }
        } else {
            TextView textView2 = this.chargeWattage;
            if (textView2 != null) {
                textView2.setBackground(null);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.oplus_charge_info_margin_top1);
        TextView textView3 = this.chargeWattage;
        if (textView3 == null || textView3.getVisibility() != 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.oplus_charge_info_margin_top2);
        }
        if (ChargeUtil.sIsSubDisplayShow) {
            dimensionPixelSize = (int) (dimensionPixelSize * 0.63559324f);
        }
        LinearLayout linearLayout = this.iconTechWattageLayout;
        Object layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = dimensionPixelSize;
            LinearLayout linearLayout2 = this.iconTechWattageLayout;
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.oplus.charge.BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback
    public final void updateBatteryLevelView(int i, int i2, int i3) {
        if (this.dualDecimalLevel == null) {
            this.dualDecimalLevel = new StringBuilder();
        }
        if (i == 100) {
            updateBatteryLevelView(100);
            return;
        }
        if (this.level != i && i > 0) {
            this.level = i;
        }
        Locale locale = Locale.US;
        String str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        String str2 = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        String str3 = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
        StringBuilder sb = this.dualDecimalLevel;
        if (sb != null) {
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, DOT, str2, str3);
        }
        GradientColorTextView gradientColorTextView = this.chargeLevelView;
        if (gradientColorTextView != null) {
            gradientColorTextView.setText(this.dualDecimalLevel);
        }
        StringBuilder sb2 = this.dualDecimalLevel;
        if (sb2 != null) {
            sb2.setLength(0);
        }
    }

    public final void updateChargeAnim(OplusChargeInfo oplusChargeInfo) throws Resources.NotFoundException {
        String str;
        LinearLayout linearLayout;
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper;
        ChargeLogUtil.d(TAG, "updateChargeAnim --> " + oplusChargeInfo);
        int chargerTechnology = oplusChargeInfo.getChargerTechnology();
        this.chargerTechnology = chargerTechnology;
        this.isWirelessCharge = oplusChargeInfo.isWirelessCharge;
        int i = 0;
        this.isSupportSingleSmartCharge = oplusChargeInfo.isSupportSingleSmartCharge && !ChargeUtil.mIsChargeProtectionStatus;
        boolean zIsSuperVoocCharge = ChargeUtil.isSuperVoocCharge(chargerTechnology);
        this.isSuperVooc = zIsSuperVoocCharge;
        this.isVooc = this.chargerTechnology == 2;
        if (zIsSuperVoocCharge && ((batteryLevelToDecimalHelper = this.levelToDecimalHelper) == null || batteryLevelToDecimalHelper.mEstimatedBatteryRate <= 0.0f)) {
            if (batteryLevelToDecimalHelper != null) {
                batteryLevelToDecimalHelper.setCallback(this);
            }
            BatteryLevelToDecimalHelper batteryLevelToDecimalHelper2 = this.levelToDecimalHelper;
            if (batteryLevelToDecimalHelper2 != null) {
                batteryLevelToDecimalHelper2.mStopCalculate = false;
                batteryLevelToDecimalHelper2.mLastIntegerPart = -1;
                batteryLevelToDecimalHelper2.mLastDecimalPart = -1;
                batteryLevelToDecimalHelper2.mEstimateDuration = 1000;
                BatteryLevelToDecimalHelper.AnonymousClass1 anonymousClass1 = batteryLevelToDecimalHelper2.mHandler;
                BatteryLevelToDecimalHelper.AnonymousClass2 anonymousClass2 = batteryLevelToDecimalHelper2.mCalculateBatteryRateRunnable;
                if (!anonymousClass1.hasCallbacks(anonymousClass2)) {
                    anonymousClass1.post(anonymousClass2);
                }
            }
        }
        oplusChargeInfo.getChargeWattageOrigin();
        String chargeWattage = oplusChargeInfo.getChargeWattage();
        try {
        } catch (Exception e) {
            ChargeLogUtil.warning("ChargeUtil", "showWattage e:" + e.getMessage());
        }
        if (Integer.parseInt(chargeWattage) > 0) {
            str = chargeWattage + "W";
        } else {
            str = "";
        }
        boolean z = !TextUtils.isEmpty(str);
        this.isShowWattage = z;
        ChargeLogUtil.d(TAG, "isShowWattage = " + z + " ,uiWattage = " + str);
        LinearLayout linearLayout2 = this.techWattageLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = this.chargeWattage;
        if (textView != null) {
            if (this.isShowWattage) {
                textView.setText(str);
                TextView textView2 = this.chargeWattage;
                if (textView2 != null) {
                    textView2.setGravity(17);
                }
                TextView textView3 = this.chargeWattage;
                if (textView3 != null) {
                    textView3.setPadding(textView3.getPaddingLeft(), textView3.getPaddingTop(), textView3.getPaddingRight(), 3);
                }
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        updateAllIconAndBg();
        TextView textView4 = this.chargeWattage;
        if (textView4 == null || textView4.getVisibility() != 0) {
            ImageView imageView = this.chargeTechLogo;
            if ((imageView == null || imageView.getVisibility() != 0) && (linearLayout = this.techWattageLayout) != null) {
                linearLayout.setVisibility(8);
            }
        }
    }

    @Override // com.oplus.charge.BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback
    public final void updatePowerFormat(int i) {
        ChargeLogUtil.d(TAG, "updatePowerFormat() --> dataFormat = " + i);
        if (LogUtil.panicEnabled) {
            ChargeLogUtil.d(TAG, "updatePowerFormat,vis=" + getVisibility() + ", alpha=" + getAlpha());
        }
    }

    public final void updateTextSize(TextView textView, int i) {
        textView.setTextSize(0, (int) (getResources().getDimensionPixelSize(i) * 0.63559324f));
    }

    public final void updateBatteryLevelView(int i) {
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper;
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper2;
        this.level = i;
        if (i >= 100 && (batteryLevelToDecimalHelper = this.levelToDecimalHelper) != null && batteryLevelToDecimalHelper.getCurrentShowPowerStatus() == 1 && (batteryLevelToDecimalHelper2 = this.levelToDecimalHelper) != null) {
            batteryLevelToDecimalHelper2.stopCalculateBatteryRate();
        }
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper3 = this.levelToDecimalHelper;
        if (batteryLevelToDecimalHelper3 == null || batteryLevelToDecimalHelper3.getCurrentShowPowerStatus() != 1) {
            String str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            GradientColorTextView gradientColorTextView = this.chargeLevelView;
            if (gradientColorTextView != null) {
                gradientColorTextView.setText(str);
            }
        }
    }
}
