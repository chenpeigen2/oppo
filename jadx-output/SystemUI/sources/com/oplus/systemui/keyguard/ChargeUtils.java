package com.oplus.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.view.ClockExtraTextView;
import com.oplus.systemui.shared.clocks.SingleClockController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChargeUtils {
    public static final ChargeUtils INSTANCE = new ChargeUtils();
    private static final PathInterpolator INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final String KEY_STICK_WALLPAPER = "isStickWallpaper";
    private static final String PROPERTY_ALPHA = "alpha";
    private static final String PROPERTY_SCALE_X = "scaleX";
    private static final String PROPERTY_SCALE_Y = "scaleY";
    private static final String SETTING_WIRELESS_REVERSE_STYLUS = "flag_disable_wireleseReverse_function";
    public static final String UPDATE_ANIM_CHARGING_DISCONNECT = "charging disconnect";
    public static final String UPDATE_ANIM_HOME_CARD_HIDE = "home card hide";
    public static final String UPDATE_ANIM_KEYGUARD_GONE = "keyguard gone";
    public static final String UPDATE_ANIM_LAUNCHER_GONE = "launcher gone";
    public static final String UPDATE_ANIM_OCCLUDE_GONE = "occluded gone";
    public static final String UPDATE_ANIM_PLUGGED_IN = "plugged in";
    public static final String UPDATE_ANIM_PLUGGED_OUT = "plugged out";
    public static final String UPDATE_ANIM_PREVENT_SHOW = "prevent show";
    public static final String UPDATE_ANIM_SCREEN_OFF = "screen off";
    public static boolean mBatteryIsLow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ChargeUtils$getDisChargingAnim$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ ClockExtraTextView $normalView;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (ChargeUtils.mBatteryIsLow) {
                return;
            }
            this.$normalView.setAlpha(0.0f);
            this.$normalView.setText("");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ChargeUtils$getDisChargingAnim$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Animator.AnimatorListener {
        public /* synthetic */ ClockExtraTextView $bigView;
        public /* synthetic */ ClockExtraTextView $normalView;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            KgdLogUtil.i(SingleClockController.TAG, "mBigFadeoutAnim onAnimationEnd, cancel prev discharging anim and show date");
            this.$bigView.setText("");
            if (ChargeUtils.mBatteryIsLow) {
                this.$normalView.setAlpha(1.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final boolean checkRequestPanormicUiUpdate(Context context, OplusAddBatteryStatus oplusAddBatteryStatus, OplusAddBatteryStatus oplusAddBatteryStatus2) {
        return !Intrinsics.areEqual(getPanormicChargeInfo(context, oplusAddBatteryStatus), getPanormicChargeInfo(context, oplusAddBatteryStatus2));
    }

    public static final Pair<String, String> getChargeInfo(Context context, boolean z, OplusAddBatteryStatus oplusAddBatteryStatus) {
        String str = NumberFormat.getPercentInstance().format(oplusAddBatteryStatus.getLevel() / 100.0f);
        if (!oplusAddBatteryStatus.isRealCharging() && !oplusAddBatteryStatus.isClockFullCharge() && !oplusAddBatteryStatus.isWirelessChargingReverse) {
            if (oplusAddBatteryStatus.getLevel() <= 0 || oplusAddBatteryStatus.getLevel() >= 20) {
                return new Pair<>(getCurrentLevelTipKey(context), context.getString(R.string.keyguard_battery_level_current, str));
            }
            if (oplusAddBatteryStatus.isHighOrLowTmpFull() || (oplusAddBatteryStatus.notifyCode & 512) != 0 || oplusAddBatteryStatus.isPluggin()) {
                return new Pair<>(getCurrentLevelTipKey(context), context.getString(R.string.keyguard_battery_level_current, str));
            }
            String string = context.getString(R.string.keyguard_low_battery);
            return new Pair<>(string, string);
        }
        if (oplusAddBatteryStatus.isClockFullCharge()) {
            String string2 = context.getString(R.string.keyguard_charge_full);
            return new Pair<>(string2, string2);
        }
        if (!oplusAddBatteryStatus.isWirelessChargingReverse) {
            if (!z) {
                return getChargingTipByTechnology(context, oplusAddBatteryStatus, str);
            }
            String string3 = context.getString(R.string.night_charging_optimization_info);
            return new Pair<>(string3, string3);
        }
        if (!oplusAddBatteryStatus.isRealCharging() || !witchPenCap(context)) {
            String string4 = context.getString(R.string.keyguard_wireless_reverse_charging);
            return new Pair<>(string4, string4);
        }
        if (!z) {
            return getChargingTipByTechnology(context, oplusAddBatteryStatus, str);
        }
        String string5 = context.getString(R.string.night_charging_optimization_info);
        return new Pair<>(string5, string5);
    }

    public static final String getChargeLevel(Context context, int i) {
        return NumberFormat.getPercentInstance().format(i / 100.0f);
    }

    public static final Pair getChargingTipByTechnology(Context context, OplusAddBatteryStatus oplusAddBatteryStatus, String str) {
        String string;
        String string2;
        FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
        if (flavorOneFeatureOption.isShowRealmeCustomizedChargingAnimOrOPPOVfxAnim() && !flavorOneFeatureOption.isCfgFileExist("ChargingAnim_HuoYing.apk") && !flavorOneFeatureOption.isCfgFileExist("ChargingAnim_LuigiCocacola.apk")) {
            return new Pair(context.getString(R.string.keyguard_charging_progress), context.getString(R.string.keyguard_charging_progress, str));
        }
        if (oplusAddBatteryStatus.isHeatStateActive) {
            string = context.getString(R.string.arctic_mode_started);
        } else if (oplusAddBatteryStatus.isWirelessVoocCharge()) {
            string = context.getString(R.string.keyguard_charging_progress_airvooc);
        } else if (oplusAddBatteryStatus.isWirelessNormalCharge()) {
            string = context.getString(R.string.keyguard_wireless_charging_progress);
        } else if (oplusAddBatteryStatus.isSuperVoocCharge150W()) {
            string = context.getString(getVisibleNotification150WResId(context));
        } else if (oplusAddBatteryStatus.isSuperVoocCharge()) {
            string = context.getString(R.string.keyguard_charging_progress_supervooc);
        } else {
            int i = oplusAddBatteryStatus.chargerTechnology;
            string = i == 2 ? context.getString(R.string.keyguard_charging_progress_vooc) : i == 1 ? context.getString(R.string.keyguard_charging_progress_fastcharge) : context.getString(R.string.keyguard_charging_progress);
        }
        if (oplusAddBatteryStatus.isHeatStateActive) {
            string2 = context.getString(R.string.arctic_mode_started);
        } else if (oplusAddBatteryStatus.isWirelessVoocCharge()) {
            string2 = context.getString(R.string.keyguard_charging_progress_airvooc, str);
        } else if (oplusAddBatteryStatus.isWirelessNormalCharge()) {
            string2 = context.getString(R.string.keyguard_wireless_charging_progress, str);
        } else if (oplusAddBatteryStatus.isSuperVoocCharge150W()) {
            string2 = context.getString(getVisibleNotification150WResId(context), str);
        } else if (oplusAddBatteryStatus.isSuperVoocCharge()) {
            string2 = context.getString(R.string.keyguard_charging_progress_supervooc, str);
        } else {
            int i2 = oplusAddBatteryStatus.chargerTechnology;
            string2 = i2 == 2 ? context.getString(R.string.keyguard_charging_progress_vooc, str) : i2 == 1 ? context.getString(R.string.keyguard_charging_progress_fastcharge, str) : context.getString(R.string.keyguard_charging_progress, str);
        }
        return new Pair(string, string2);
    }

    public static final String getCurrentLevelTipKey(Context context) {
        return "";
    }

    public static final AnimatorSet getDisChargingAnim(ClockExtraTextView clockExtraTextView, LinearLayout linearLayout, ClockExtraTextView clockExtraTextView2) {
        if (clockExtraTextView == null || linearLayout == null || clockExtraTextView2 == null) {
            return null;
        }
        ObjectAnimator objectAnimator = getObjectAnimator(linearLayout, "alpha", 1.0f, 0.0f, 300L);
        ObjectAnimator objectAnimator2 = getObjectAnimator(clockExtraTextView, "alpha", 0.0f, 1.0f, 300L);
        if (objectAnimator2 != null) {
            objectAnimator2.setStartDelay(200L);
        }
        if (objectAnimator2 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$normalView = clockExtraTextView2;
            VarHandle.storeStoreFence();
            objectAnimator2.addListener(anonymousClass1);
        }
        ObjectAnimator objectAnimator3 = getObjectAnimator(clockExtraTextView, "alpha", 1.0f, 0.0f, 300L);
        if (objectAnimator3 != null) {
            objectAnimator3.setStartDelay(3000L);
        }
        ObjectAnimator objectAnimator4 = getObjectAnimator(linearLayout, "alpha", 0.0f, 1.0f, 300L);
        if (objectAnimator4 != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$bigView = clockExtraTextView;
            anonymousClass2.$normalView = clockExtraTextView2;
            VarHandle.storeStoreFence();
            objectAnimator4.addListener(anonymousClass2);
        }
        if (objectAnimator4 != null) {
            objectAnimator4.setStartDelay(3200L);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimator).with(objectAnimator2).with(objectAnimator3).with(objectAnimator4);
        return animatorSet;
    }

    public static final ObjectAnimator getObjectAnimator(View view, String str, float f, float f2, long j) {
        if (view == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(INTERPOLATOR);
        return objectAnimatorOfFloat;
    }

    public static final String getPanormicChargeInfo(Context context, OplusAddBatteryStatus oplusAddBatteryStatus) {
        if (!oplusAddBatteryStatus.isPluggin() || (!(oplusAddBatteryStatus.isRealCharging() || oplusAddBatteryStatus.status == 5) || oplusAddBatteryStatus.isHighOrLowTmpFull())) {
            return context.getString(R.string.keyguard_panormic_current_battery_level);
        }
        if (oplusAddBatteryStatus.isClockFullCharge()) {
            return context.getString(R.string.keyguard_charge_full);
        }
        if (oplusAddBatteryStatus.isWirelessNormalCharge()) {
            return context.getString(R.string.keyguard_panormic_charging_wireless);
        }
        if (oplusAddBatteryStatus.isWirelessVoocCharge()) {
            return context.getString(R.string.keyguard_panormic_charging_airvooc);
        }
        if (oplusAddBatteryStatus.isSuperVoocCharge()) {
            return context.getString(R.string.keyguard_panormic_charging_supervooc);
        }
        int i = oplusAddBatteryStatus.chargerTechnology;
        return i == 2 ? context.getString(R.string.keyguard_panormic_charging_vooc) : i == 1 ? context.getString(R.string.keyguard_panormic_charging_fastcharge) : context.getString(R.string.keyguard_panormic_charging);
    }

    public static final AnimatorSet getScaleAnimSet(TextView textView) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (textView != null) {
            ObjectAnimator objectAnimator = getObjectAnimator(textView, "scaleX", 1.0f, 1.2f, 333L);
            ObjectAnimator objectAnimator2 = getObjectAnimator(textView, "scaleY", 1.0f, 1.2f, 333L);
            ObjectAnimator objectAnimator3 = getObjectAnimator(textView, "scaleX", 1.2f, 1.0f, 333L);
            animatorSet.play(objectAnimator).with(objectAnimator2).before(objectAnimator3).before(getObjectAnimator(textView, "scaleY", 1.2f, 1.0f, 333L));
        }
        return animatorSet;
    }

    public static final AnimatorSet getScreenOnAnim(ClockExtraTextView clockExtraTextView, LinearLayout linearLayout) {
        if (clockExtraTextView == null || linearLayout == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimator = getObjectAnimator(clockExtraTextView, "alpha", 1.0f, 0.0f, 300L);
        if (objectAnimator != null) {
            objectAnimator.setStartDelay(2500L);
        }
        ObjectAnimator objectAnimator2 = getObjectAnimator(linearLayout, "alpha", 0.0f, 1.0f, 300L);
        if (objectAnimator2 != null) {
            objectAnimator2.setStartDelay(2700L);
        }
        animatorSet.playTogether(objectAnimator, objectAnimator2);
        animatorSet.setDuration(500L);
        return animatorSet;
    }

    public static final int getVisibleNotification150WResId(Context context) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        return (FlavorOneFeatureOption.sShowChargingWithUltraDart && KeyguardUtils.Companion.isChinese(context)) ? R.string.keyguard_charging_progress_pps : R.string.keyguard_charging_progress_supervooc;
    }

    public static final boolean isChargingProgressTipKey(Context context, String str) {
        return Intrinsics.areEqual(str, context.getString(R.string.keyguard_charging_progress_airvooc)) || Intrinsics.areEqual(str, context.getString(R.string.keyguard_wireless_charging_progress)) || Intrinsics.areEqual(str, context.getString(getVisibleNotification150WResId(context))) || Intrinsics.areEqual(str, context.getString(R.string.keyguard_charging_progress_supervooc)) || Intrinsics.areEqual(str, context.getString(R.string.keyguard_charging_progress_vooc)) || Intrinsics.areEqual(str, context.getString(R.string.keyguard_charging_progress_fastcharge)) || Intrinsics.areEqual(str, context.getString(R.string.keyguard_charging_progress));
    }

    public static final boolean isStickWallpaper(Context context) {
        WallpaperInfo wallpaperInfo;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
        if (wallpaperManager == null || (wallpaperInfo = wallpaperManager.getWallpaperInfo()) == null || wallpaperInfo.getServiceInfo() == null || wallpaperInfo.getServiceInfo().metaData == null) {
            return false;
        }
        return wallpaperInfo.getServiceInfo().metaData.getBoolean(KEY_STICK_WALLPAPER, false);
    }

    public static final void setBatteryIsLow(int i) {
        mBatteryIsLow = i < 20;
    }

    public static final boolean witchPenCap(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "flag_disable_wireleseReverse_function", 0) == 1;
    }

    public static final void setBatteryIsLow(boolean z) {
        mBatteryIsLow = z;
    }
}
