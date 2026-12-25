package com.oplus.keyguard.settings.proxy;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.settings.UserFileManagerImpl;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy;
import com.oplus.systemui.keyguard.data.personalise.observer.LunarSwitchObserver;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardSettingBackupRestoreProxy extends AbsBackupRestoreProxy {
    public static final Companion Companion = new Companion();
    public static final String SETTING_OWNER_INFO_ENABLE = "1";
    public static final String TAG = "KeyguardSettingBackupRestoreProxy";
    private final UserFileManagerImpl userFileManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardSettingBackupRestoreProxy(UserFileManagerImpl userFileManagerImpl) {
        this.userFileManager = userFileManagerImpl;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public ArraySet<String> loadKeys(Context context) {
        ArraySet<String> arraySet = new ArraySet<>();
        arraySet.add(LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR);
        arraySet.add("media_controls_lock_screen");
        arraySet.add("key_is_open_prevent_mode");
        arraySet.add("key_systemui_affordance_left");
        arraySet.add("key_systemui_affordance_right");
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            arraySet.add(ClockSettingsValueProxy.ENABLE_LAND_CLOCK_SWITCH_FLAVOR_TWO_BACKUP);
        } else {
            arraySet.add("enable_land_clock_screen_clock_switch");
        }
        arraySet.add("key_settings_ownerInfo_enable");
        arraySet.add("key_settings_ownerInfo");
        arraySet.add(OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION);
        arraySet.add("oplus_customize_comm_incallui_curved_display_notification_color");
        return arraySet;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public HashMap<String, String> onBackup(Context context) {
        HashMap<String, String> map = new HashMap<>();
        KeyguardSettingUtil.Companion companion = KeyguardSettingUtil.Companion;
        String str = companion.getLunarCalendarSettings(context) ? "true" : "false";
        String str2 = companion.getShowMediaOnLockScreenSettings(context) ? "true" : "false";
        String str3 = companion.getPreventModeSettingsForUser(context) ? "true" : "false";
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("onBackup isLunarCalendar = ", str, " showMediaOnLockscreen=", str2, getTAG());
        KgdLogUtil.i(getTAG(), "onBackup isPreventMode = ".concat(str3));
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        map.put(LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR, str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map.put("media_controls_lock_screen", str2);
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        map.put("key_is_open_prevent_mode", str3);
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            String strValueOf = String.valueOf(ClockSettingsValueProxy.Companion.getLandClockEnable(context));
            KeyguardVFXController$$ExternalSyntheticOutline0.m("onBackup FlavorTwo isLandClockEnable = ", strValueOf, TAG);
            map.put(ClockSettingsValueProxy.ENABLE_LAND_CLOCK_SWITCH_FLAVOR_TWO_BACKUP, strValueOf);
        } else {
            String strValueOf2 = String.valueOf(ClockSettingsValueProxy.Companion.getLandClockEnable(context));
            KeyguardVFXController$$ExternalSyntheticOutline0.m("onBackup isLandClockEnable = ", strValueOf2, TAG);
            map.put("enable_land_clock_screen_clock_switch", strValueOf2);
        }
        AffordanceSqlHelper.Companion companion2 = AffordanceSqlHelper.Companion;
        String strAffordanceIdToSettingsType = companion.affordanceIdToSettingsType(companion2.getInstance().queryStartSelection(context));
        String strAffordanceIdToSettingsType2 = companion.affordanceIdToSettingsType(companion2.getInstance().queryEndSelection(context));
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("onBackup affordanceLeft = ", strAffordanceIdToSettingsType, " affordanceRight = ", strAffordanceIdToSettingsType2, getTAG());
        map.put("key_systemui_affordance_left", strAffordanceIdToSettingsType);
        map.put("key_systemui_affordance_right", strAffordanceIdToSettingsType2);
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        LockPatternUtils lockPatternUtils = new LockPatternUtils(context);
        String ownerInfo = lockPatternUtils.getOwnerInfo(currentUser);
        if (!TextUtils.isEmpty(ownerInfo) && lockPatternUtils.isOwnerInfoEnabled(currentUser)) {
            KgdLogUtil.i(getTAG(), "onBackup currentUserId = " + currentUser + ",ownerInfo=" + ownerInfo);
            map.put("key_settings_ownerInfo_enable", "1");
            map.put("key_settings_ownerInfo", ownerInfo);
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().getFpType(true) == 2) {
            ContentResolver contentResolver = context.getContentResolver();
            FeatureOption.INSTANCE.getClass();
            map.put(OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION, String.valueOf(Settings.Secure.getIntForUser(contentResolver, OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION, 1 ^ (FeatureOption.isFirstApiLevelLessThanB() ? 1 : 0), -2)));
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportCurvedDisplay()) {
            String secureStringValue = AbsSettingsValueProxy.getSecureStringValue(context, "oplus_customize_comm_incallui_curved_display_notification_color");
            map.put("oplus_customize_comm_incallui_curved_display_notification_color", secureStringValue != null ? secureStringValue : "");
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0124  */
    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRestore(android.content.Context r10, java.util.HashMap<java.lang.String, java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy.onRestore(android.content.Context, java.util.HashMap):void");
    }
}
