package com.oplus.keyguard.powersave;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.IObserverListener;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardSuperPowerSaveCtrl {
    public static final Companion Companion = new Companion();
    private static final String KEY_ATTENTION_ADAPTIVE_SLEEP = "adaptive_sleep";
    private static final String KEY_FACE_FP_COMBINE_UNLOCK = "fingerprint_face_combination_unlock_switch";
    private static final String OPLUS_CUSTOMIZE_FACE_SECURITY_VERIFY_SWITCH = "oplus_customize_face_security_verify_switch";
    private static final String OPLUS_CUSTOMIZE_FACE_UNLOCK_APP_ENCRYPTION_SWITCH = "oplus_customize_face_unlock_app_encryption_switch";
    private static final String OPLUS_CUSTOMIZE_FACE_UNLOCK_FILE_ENCRYPTION_SWITCH = "oplus_customize_face_unlock_file_encryption_switch";
    private static final String OPLUS_CUSTOMIZE_FACE_UNLOCK_SWITCH_SETTINGS = "oplus_customize_face_unlock_switch";
    private static final String SP_SUPER_POWER_SAVE = "sp_super_power_save";
    private static final String TAG = "KeyguardSuperPowerSaveCtrl";
    private final Context mContext;
    public boolean mIsSuperPowerSave;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private final IObserverListener mObserverListener;
    private final Lazy oplusFlavorManagerLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardSuperPowerSaveCtrl(Context context, Lazy lazy) {
        this.mContext = context;
        this.oplusFlavorManagerLazy = lazy;
        KeyguardSuperPowerSaveCtrl$mObserverListener$1 keyguardSuperPowerSaveCtrl$mObserverListener$1 = new KeyguardSuperPowerSaveCtrl$mObserverListener$1();
        keyguardSuperPowerSaveCtrl$mObserverListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mObserverListener = keyguardSuperPowerSaveCtrl$mObserverListener$1;
    }

    public static final void access$updateKeyguardForPowerSave(KeyguardSuperPowerSaveCtrl keyguardSuperPowerSaveCtrl) {
        String string;
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue(OPLUS_CUSTOMIZE_FACE_UNLOCK_SWITCH_SETTINGS);
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue(OPLUS_CUSTOMIZE_FACE_UNLOCK_APP_ENCRYPTION_SWITCH);
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue(OPLUS_CUSTOMIZE_FACE_UNLOCK_FILE_ENCRYPTION_SWITCH);
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue(OPLUS_CUSTOMIZE_FACE_SECURITY_VERIFY_SWITCH);
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue(KEY_FACE_FP_COMBINE_UNLOCK);
        keyguardSuperPowerSaveCtrl.updateSecurityIntValue("Setting_AodSwitchEnable");
        int i = 0;
        if ((keyguardSuperPowerSaveCtrl.mIsSuperPowerSave ? MultiUserContentHelper.Companion.getSystemIntValue(keyguardSuperPowerSaveCtrl.mContext, KEY_ATTENTION_ADAPTIVE_SLEEP, -1) : keyguardSuperPowerSaveCtrl.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).getInt(KEY_ATTENTION_ADAPTIVE_SLEEP, -1)) == 1) {
            MultiUserContentHelper.Companion.setSystemIntValue(keyguardSuperPowerSaveCtrl.mContext, KEY_ATTENTION_ADAPTIVE_SLEEP, !keyguardSuperPowerSaveCtrl.mIsSuperPowerSave ? 1 : 0);
            keyguardSuperPowerSaveCtrl.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).edit().putInt(KEY_ATTENTION_ADAPTIVE_SLEEP, keyguardSuperPowerSaveCtrl.mIsSuperPowerSave ? 1 : -1).apply();
        }
        if (keyguardSuperPowerSaveCtrl.mIsSuperPowerSave) {
            string = MultiUserContentHelper.Companion.getSystemStringValue(keyguardSuperPowerSaveCtrl.mContext, KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG);
            if (string == null) {
                string = "com.android.systemui";
            }
        } else {
            string = keyguardSuperPowerSaveCtrl.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).getString(KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, "");
            if (string == null) {
                string = "";
            }
        }
        if (!"com.android.systemui".equals(string)) {
            MultiUserContentHelper.Companion.setSystemStringValue(keyguardSuperPowerSaveCtrl.mContext, KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, keyguardSuperPowerSaveCtrl.mIsSuperPowerSave ? "com.android.systemui" : string);
            keyguardSuperPowerSaveCtrl.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).edit().putString(KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, keyguardSuperPowerSaveCtrl.mIsSuperPowerSave ? string : "com.android.systemui").apply();
        }
        ((OplusFlavorManager) keyguardSuperPowerSaveCtrl.oplusFlavorManagerLazy.get()).getPalmUnlockController().switchPalmUnlockWhenSuperPowerChanged(keyguardSuperPowerSaveCtrl);
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardSuperPowerSaveCtrl.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        boolean z = keyguardSuperPowerSaveCtrl.mIsSuperPowerSave;
        KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
        KeyguardUpdateMonitor.AnonymousClass21 anonymousClass21 = new KeyguardUpdateMonitor.AnonymousClass21(i);
        anonymousClass21.this$0 = keyguardUpdateMonitor;
        anonymousClass21.val$superPowerSave = z;
        VarHandle.storeStoreFence();
        anonymousClass13.post(anonymousClass21);
    }

    public final void registerSuperPowerSaveObserver(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this.mObserverListener);
    }

    public final void updateSecurityIntValue(String str) {
        if ((this.mIsSuperPowerSave ? MultiUserContentHelper.Companion.getSecureIntValue(this.mContext, str, -1) : this.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).getInt(str, -1)) == 1) {
            MultiUserContentHelper.Companion.setSecureIntValue(this.mContext, str, !this.mIsSuperPowerSave ? 1 : 0);
            this.mContext.getSharedPreferences(SP_SUPER_POWER_SAVE, 0).edit().putInt(str, this.mIsSuperPowerSave ? 1 : -1).apply();
        }
    }

    public final void updateSecurityValueForPalm(String str) {
        updateSecurityIntValue(str);
    }
}
