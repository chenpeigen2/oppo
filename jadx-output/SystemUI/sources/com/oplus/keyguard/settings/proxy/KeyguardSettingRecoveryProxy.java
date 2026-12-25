package com.oplus.keyguard.settings.proxy;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.om.OverlayManager;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.common.recovery.AbsRecoveryProxy;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardSettingRecoveryProxy extends AbsRecoveryProxy {
    public static final Companion Companion = new Companion();
    public static final String HK_TIP = "kg_pictorial_hk_tips";
    public static final String HK_TIP_PRE_TIME = "kg_hk_pretime";
    public static final String HK_TIP_SHOW_TIMES = "kg_hk_times";
    private static final String TAG = "KeyguardSettingRecoveryProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.common.recovery.AbsRecoveryProxy
    public void doRecoveryOperation(Context context) {
        KeyguardSettingRecoveryProxy keyguardSettingRecoveryProxy;
        Context context2;
        KgdLogUtil.i(getTAG(), "doRecoveryOperation");
        KeyguardSettingUtil.Companion companion = KeyguardSettingUtil.Companion;
        companion.setLunarCalendarSettings(context, "false");
        companion.setPreventModeSettings(context, "true");
        companion.setShowMediaOnLockScreenSettings(context, true);
        ClockSettingsValueProxy.Companion.setLandClockEnable(context, 1);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            OverlayManager overlayManager = (OverlayManager) context.getSystemService(OverlayManager.class);
            OnScreenFpSwitchHelper.Companion companion2 = OnScreenFpSwitchHelper.Companion;
            OnScreenFpSwitchHelper companion3 = companion2.getInstance(context);
            if (companion3 != null) {
                companion3.clearLegacyCustomFpIconForRecovery();
            }
            OnScreenFpSwitchHelper companion4 = companion2.getInstance(context);
            if (companion4 == null || !companion4.isNewStyle) {
                keyguardSettingRecoveryProxy = this;
                context2 = context;
                keyguardSettingRecoveryProxy.recoverFingerprintOverlay(context2, overlayManager, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE, "fp", false);
            } else {
                keyguardSettingRecoveryProxy = this;
                context2 = context;
                keyguardSettingRecoveryProxy.recoverFingerprintOverlay(context2, overlayManager, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON, "icon", true);
                keyguardSettingRecoveryProxy.recoverFingerprintOverlay(context2, overlayManager, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS, "press", true);
            }
        } else {
            keyguardSettingRecoveryProxy = this;
            context2 = context;
        }
        AffordanceSqlHelper.Companion.getInstance().clearSelection(context2.getApplicationContext());
        if (KeyguardFeatureOption.isSupportOtherPictorial) {
            SharedPreferences.Editor editorEdit = context2.getSharedPreferences(HK_TIP, 0).edit();
            editorEdit.putLong(HK_TIP_PRE_TIME, 0L);
            editorEdit.putInt(HK_TIP_SHOW_TIMES, 0);
            editorEdit.apply();
        }
        if (KeyguardFeatureOption.isSupportOplusGLPictorial) {
            KgdLogUtil.i(keyguardSettingRecoveryProxy.getTAG(), "doRecoveryOperation closeMainSwtich");
            PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
            pictorialMediator.closeMainSwtich();
            if (pictorialMediator.mEnablePlaySwitchOn) {
                pictorialMediator.enablePictorialAutoSwitch();
            }
        }
        LockPatternUtils lockPatternUtils = new LockPatternUtils(context2);
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        if (lockPatternUtils.isOwnerInfoEnabled(currentUser) && !TextUtils.isEmpty(lockPatternUtils.getOwnerInfo(currentUser))) {
            lockPatternUtils.setOwnerInfoEnabled(false, currentUser);
            lockPatternUtils.setOwnerInfo("", currentUser);
        }
        OnScreenFpSwitchHelper companion5 = OnScreenFpSwitchHelper.Companion.getInstance(context2);
        if (companion5 != null) {
            companion5.resetFpOverlayNotificationSwitch();
        }
    }

    public final void recoverFingerprintOverlay(Context context, OverlayManager overlayManager, String str, String str2, boolean z) {
        Object objM10817constructorimpl;
        String enableFingerprintAnimPkg = KeyguardUtils.Companion.getEnableFingerprintAnimPkg(str);
        if (enableFingerprintAnimPkg != null) {
            try {
                if (enableFingerprintAnimPkg.length() != 0 && overlayManager != null) {
                    overlayManager.setEnabled(enableFingerprintAnimPkg, false, UserHandle.CURRENT);
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
        Unit unit = null;
        if (z) {
            OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(context);
            if (companion != null) {
                companion.enableDefaultFingerResApk(null, str, true);
                unit = Unit.INSTANCE;
            }
        } else {
            OnScreenFpSwitchHelper companion2 = OnScreenFpSwitchHelper.Companion.getInstance(context);
            if (companion2 != null) {
                companion2.enableDefaultFingerResApk(null, str, false);
                unit = Unit.INSTANCE;
            }
        }
        objM10817constructorimpl = Result.m10817constructorimpl(unit);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String tag = getTAG();
            String message = thM10818exceptionOrNullimpl.getMessage();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("recover ", str2, " overlay failed: pkg=", enableFingerprintAnimPkg, ", error=");
            sbM.append(message);
            KgdLogUtil.e(tag, sbM.toString());
        }
    }
}
