package com.oplus.charge.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.charge.BatteryLevelToDecimalHelper;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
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
/* loaded from: classes6.dex */
public final class FrameChargeLevelAndLogoView extends LinearLayout implements BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback {
    public static final Companion Companion = new Companion();
    private static final String DOT = ".";
    private static final String TAG = "FrameChargingLevelAndLogoView";
    private TextView batteryLevelPercent;
    public boolean canAcceptLongClick;
    private TextView chargeLevelView;
    private ImageView chargeLogo;
    private TextView chargeWattage;
    private LinearLayout chargeWattageLayout;
    private String currentLocale;
    private StringBuilder dualDecimalLevel;
    public boolean fadeinAnimating;
    public boolean isSuperVooc;
    public boolean isVooc;
    public boolean isWirelessVooc;
    private String lastFontVariation;
    public int level;
    private ValueAnimator levelAndLogoAlphaFadeAnimation;
    private BatteryLevelToDecimalHelper levelToDecimalHelper;
    private ObjectAnimator logoAlphaFadeinAnimation;
    private TextView textLogo;
    private TextView tipsTextView;
    private Typeface typeface;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.charge.view.FrameChargeLevelAndLogoView$onFinishInflate$2, reason: invalid class name */
    public final class AnonymousClass2 implements TextWatcher {
        public /* synthetic */ FrameChargeLevelAndLogoView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextView textView = this.this$0.tipsTextView;
            if (textView != null) {
                FrameChargeLevelAndLogoView frameChargeLevelAndLogoView = this.this$0;
                FrameChargeLevelAndLogoView$onFinishInflate$2$afterTextChanged$1 frameChargeLevelAndLogoView$onFinishInflate$2$afterTextChanged$1 = new FrameChargeLevelAndLogoView$onFinishInflate$2$afterTextChanged$1();
                frameChargeLevelAndLogoView$onFinishInflate$2$afterTextChanged$1.this$0 = frameChargeLevelAndLogoView;
                VarHandle.storeStoreFence();
                textView.post(frameChargeLevelAndLogoView$onFinishInflate$2$afterTextChanged$1);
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
    public FrameChargeLevelAndLogoView(Context context, AttributeSet attributeSet) {
        super(context.getResources().getConfiguration().densityDpi != 296 ? ChargeUtil.updateDisplayConfiguration(context) : context, attributeSet);
        Companion.getClass();
        this.currentLocale = "zh-CN";
        this.typeface = ChargeUtil.getSansTypeFace(context);
    }

    public static final void access$relinesTipsTextView(FrameChargeLevelAndLogoView frameChargeLevelAndLogoView) {
        TextView textView = frameChargeLevelAndLogoView.tipsTextView;
        CharSequence text = textView != null ? textView.getText() : null;
        if (text == null || text.length() == 0) {
            return;
        }
        TextView textView2 = frameChargeLevelAndLogoView.tipsTextView;
        Integer numValueOf = textView2 != null ? Integer.valueOf(textView2.getLineCount()) : null;
        TextView textView3 = frameChargeLevelAndLogoView.tipsTextView;
        ChargeLogUtil.d(TAG, "relinesTipsTextView " + numValueOf + " " + ((Object) (textView3 != null ? textView3.getText() : null)));
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            TextView textView4 = frameChargeLevelAndLogoView.tipsTextView;
            if (iIntValue >= 3) {
                if (textView4 != null) {
                    textView4.setSingleLine(true);
                }
                TextView textView5 = frameChargeLevelAndLogoView.tipsTextView;
                if (textView5 != null) {
                    textView5.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
                TextView textView6 = frameChargeLevelAndLogoView.tipsTextView;
                if (textView6 != null) {
                    textView6.setSelected(true);
                }
            } else {
                if (textView4 != null) {
                    textView4.setGravity(17);
                }
                TextView textView7 = frameChargeLevelAndLogoView.tipsTextView;
                if (textView7 != null) {
                    textView7.setLineSpacing(0.0f, 1.1f);
                }
            }
        }
        TextView textView8 = frameChargeLevelAndLogoView.tipsTextView;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
    }

    private final void setCurrentLocale(String str) {
        this.currentLocale = str;
    }

    private final void setOplusFontVariationSettings(String str) {
        TextView textView;
        Typeface sansTypefaceWithWeight = ChargeUtil.getSansTypefaceWithWeight(getContext(), str);
        if (sansTypefaceWithWeight == null || (textView = this.chargeLevelView) == null) {
            return;
        }
        textView.setTypeface(sansTypefaceWithWeight);
    }

    private final void setTipsText(String str) {
        TextView textView = this.tipsTextView;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.tipsTextView;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    private final void setTypeFace(Typeface typeface) {
        TextView textView = this.chargeLevelView;
        if (textView != null) {
            textView.setTypeface(typeface);
        }
        TextView textView2 = this.batteryLevelPercent;
        if (textView2 != null) {
            textView2.setTypeface(typeface);
        }
        TextView textView3 = this.textLogo;
        if (textView3 != null) {
            textView3.setTypeface(typeface);
        }
        TextView textView4 = this.chargeWattage;
        if (textView4 != null) {
            textView4.setTypeface(typeface);
        }
        TextView textView5 = this.tipsTextView;
        if (textView5 != null) {
            textView5.setTypeface(typeface);
        }
    }

    public final void changeToSpeedUpCharge() {
        setTipsText("");
        this.canAcceptLongClick = false;
        ChargeLogUtil.d(TAG, "updateTextColor");
        TextView textView = this.chargeLevelView;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.frame_single_smart_charge_color));
        }
        TextView textView2 = this.batteryLevelPercent;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(R.color.frame_single_smart_charge_color));
        }
        TextView textView3 = this.textLogo;
        if (textView3 != null) {
            textView3.setTextColor(getResources().getColor(R.color.frame_single_smart_charge_color));
        }
        TextView textView4 = this.chargeWattage;
        if (textView4 != null) {
            textView4.setTextColor(getResources().getColor(R.color.frame_single_smart_charge_color));
        }
    }

    public final void createLevelAndLogoFadeAnimation$1(final boolean z) {
        if (this.levelAndLogoAlphaFadeAnimation != null) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.levelAndLogoAlphaFadeAnimation = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(500L);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.levelAndLogoAlphaFadeAnimation = valueAnimatorOfFloat2;
            if (valueAnimatorOfFloat2 != null) {
                valueAnimatorOfFloat2.setDuration(500L);
            }
        }
        ValueAnimator valueAnimator = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator != null) {
            FrameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$1 frameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$1 = new FrameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$1();
            frameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(frameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$1);
        }
        ValueAnimator valueAnimator2 = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.charge.view.FrameChargeLevelAndLogoView$createLevelAndLogoFadeAnimation$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (!z) {
                        this.setVisibility(8);
                        this.setFadeinAnimating(false);
                    }
                    this.levelAndLogoAlphaFadeAnimation = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    if (z) {
                        this.setVisibility(0);
                    }
                }
            });
        }
    }

    public final boolean getFadeinAnimating() {
        return this.fadeinAnimating;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onConfigurationChanged(android.content.res.Configuration r3) throws java.lang.NumberFormatException {
        /*
            r2 = this;
            super.onConfigurationChanged(r3)
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            java.lang.String r3 = r3.getFontVariationSettings()
            if (r3 != 0) goto L25
            android.content.Context r3 = r2.getContext()
            java.lang.String r0 = "'wght' 500"
            android.graphics.Typeface r3 = com.oplus.charge.util.ChargeUtil.getSansTypefaceWithWeight(r3, r0)
            if (r3 == 0) goto L21
            android.widget.TextView r0 = r2.chargeLevelView
            if (r0 == 0) goto L21
            r0.setTypeface(r3)
        L21:
            r3 = 0
            r2.lastFontVariation = r3
            return
        L25:
            java.lang.String r0 = r2.lastFontVariation
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L63
            r2.lastFontVariation = r3
            android.graphics.Typeface r0 = com.oplus.charge.util.ChargeUtil.mTypeface
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L38
            goto L4a
        L38:
            java.lang.String r0 = " "
            java.lang.String[] r3 = r3.split(r0)
            int r0 = r3.length
            r1 = 2
            if (r0 != r1) goto L4a
            r0 = 1
            r3 = r3[r0]
            int r3 = java.lang.Integer.parseInt(r3)
            goto L4c
        L4a:
            r3 = 500(0x1f4, float:7.0E-43)
        L4c:
            java.lang.String r0 = "'wght' "
            java.lang.String r3 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r3, r0)
            android.content.Context r0 = r2.getContext()
            android.graphics.Typeface r3 = com.oplus.charge.util.ChargeUtil.getSansTypefaceWithWeight(r0, r3)
            if (r3 == 0) goto L63
            android.widget.TextView r2 = r2.chargeLevelView
            if (r2 == 0) goto L63
            r2.setTypeface(r3)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.view.FrameChargeLevelAndLogoView.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // android.view.View
    public final void onFinishInflate() throws NumberFormatException {
        super.onFinishInflate();
        this.chargeLevelView = (TextView) findViewById(R.id.oplus_charge_level);
        this.batteryLevelPercent = (TextView) findViewById(R.id.oplus_charge_percent);
        this.chargeLogo = (ImageView) findViewById(R.id.oplus_charge_type_logo);
        this.textLogo = (TextView) findViewById(R.id.oplus_charge_text_logo);
        this.chargeWattageLayout = (LinearLayout) findViewById(R.id.oplus_technology_wattage);
        this.chargeWattage = (TextView) findViewById(R.id.oplus_charge_wattage);
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper = BatteryLevelToDecimalHelper.getInstance();
        updatePowerFormat(batteryLevelToDecimalHelper.getCurrentShowPowerStatus());
        this.levelToDecimalHelper = batteryLevelToDecimalHelper;
        TextView textView = (TextView) findViewById(R.id.tips_text);
        this.tipsTextView = textView;
        if (textView != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            textView.addTextChangedListener(anonymousClass2);
        }
    }

    public final void onLocaleChanged(String str, String str2, int i) {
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
        updateTextLogo();
    }

    public final void setFadeinAnimating(boolean z) {
        this.fadeinAnimating = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
        }
    }

    public final void showSmartOrArcticChargeAnim(boolean z) {
        ChargeLogUtil.d(TAG, "isSingleSmartCharge = " + z);
        if (z) {
            this.canAcceptLongClick = true;
            TextView textView = this.tipsTextView;
            if (textView != null) {
                textView.setText(getResources().getString(R.string.long_press_to_speed));
            }
        }
    }

    public final void startLevelAndLogoFadeinAnimation() {
        if (this.fadeinAnimating) {
            return;
        }
        createLevelAndLogoFadeAnimation$1(true);
        ValueAnimator valueAnimator = this.levelAndLogoAlphaFadeAnimation;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        this.fadeinAnimating = true;
    }

    public final void startLevelAndLogoFadeoutAnimation() {
        createLevelAndLogoFadeAnimation$1(false);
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

    @Override // com.oplus.charge.BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback
    public final void updateBatteryLevelView(int i, int i2, int i3) throws NumberFormatException {
        if (this.dualDecimalLevel == null) {
            this.dualDecimalLevel = new StringBuilder();
        }
        if (i == 100) {
            updatePowerFormat(0);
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
        TextView textView = this.chargeLevelView;
        if (textView != null) {
            textView.setText(this.dualDecimalLevel);
        }
        StringBuilder sb2 = this.dualDecimalLevel;
        if (sb2 != null) {
            sb2.setLength(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateChargeAnim(com.oplus.charge.model.OplusChargeInfo r8) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.view.FrameChargeLevelAndLogoView.updateChargeAnim(com.oplus.charge.model.OplusChargeInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // com.oplus.charge.BatteryLevelToDecimalHelper.BatteryLevelToDecimalCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePowerFormat(int r3) throws java.lang.NumberFormatException {
        /*
            r2 = this;
            android.widget.TextView r3 = r2.chargeLevelView
            if (r3 == 0) goto Le
            int r0 = r3.getVisibility()
            if (r0 == 0) goto Le
            r0 = 0
            r3.setVisibility(r0)
        Le:
            java.lang.String r3 = "'wght' 500"
            r2.setOplusFontVariationSettings(r3)
            android.graphics.Typeface r0 = r2.typeface
            if (r0 == 0) goto L1a
            r2.setTypeFace(r0)
        L1a:
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            java.lang.String r0 = r0.getFontVariationSettings()
            if (r0 == 0) goto L48
            android.graphics.Typeface r3 = com.oplus.charge.util.ChargeUtil.mTypeface
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L2e
            goto L40
        L2e:
            java.lang.String r3 = " "
            java.lang.String[] r3 = r0.split(r3)
            int r0 = r3.length
            r1 = 2
            if (r0 != r1) goto L40
            r0 = 1
            r3 = r3[r0]
            int r3 = java.lang.Integer.parseInt(r3)
            goto L42
        L40:
            r3 = 500(0x1f4, float:7.0E-43)
        L42:
            java.lang.String r0 = "'wght' "
            java.lang.String r3 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r3, r0)
        L48:
            r2.setOplusFontVariationSettings(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.view.FrameChargeLevelAndLogoView.updatePowerFormat(int):void");
    }

    public final void updateTextLogo() {
        LinearLayout linearLayout;
        ImageView imageView;
        if (this.textLogo == null || this.chargeLogo == null || (linearLayout = this.chargeWattageLayout) == null || linearLayout.getVisibility() != 0) {
            return;
        }
        if ("zh-CN".equals(this.currentLocale) || StringsKt__StringsJVMKt.startsWith(this.currentLocale, "zh-Hans", false)) {
            TextView textView = this.textLogo;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ImageView imageView2 = this.chargeLogo;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.textLogo;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ImageView imageView3 = this.chargeLogo;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        if (this.isWirelessVooc) {
            ImageView imageView4 = this.chargeLogo;
            if (imageView4 != null) {
                imageView4.setImageDrawable(((LinearLayout) this).mContext.getResources().getDrawable(R.drawable.wireless_charge_airvooc_logo));
                return;
            }
            return;
        }
        if (this.isSuperVooc) {
            ImageView imageView5 = this.chargeLogo;
            if (imageView5 != null) {
                imageView5.setImageDrawable(((LinearLayout) this).mContext.getResources().getDrawable(R.drawable.wired_charge_supervooc_logo));
                return;
            }
            return;
        }
        if (!this.isVooc || (imageView = this.chargeLogo) == null) {
            return;
        }
        imageView.setImageDrawable(((LinearLayout) this).mContext.getResources().getDrawable(R.drawable.wired_charge_vooc_logo));
    }

    public final void updateBatteryLevelView(int i) {
        this.level = i;
        BatteryLevelToDecimalHelper batteryLevelToDecimalHelper = this.levelToDecimalHelper;
        if (batteryLevelToDecimalHelper == null || batteryLevelToDecimalHelper.getCurrentShowPowerStatus() != 1) {
            BatteryLevelToDecimalHelper batteryLevelToDecimalHelper2 = this.levelToDecimalHelper;
            if (batteryLevelToDecimalHelper2 != null) {
                updatePowerFormat(batteryLevelToDecimalHelper2.getCurrentShowPowerStatus());
            }
            String str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            TextView textView = this.chargeLevelView;
            if (textView != null) {
                textView.setText(str);
            }
        }
    }
}
