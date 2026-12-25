package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FpQLSetting {
    public static volatile FpQLSetting sInstance;
    public final Context mContext;
    public boolean mIsFpQuickLaunchEnable = false;
    public boolean mIsFpQuickLaunchTmpEnable = false;

    public FpQLSetting(Context context) {
        final int i = 0;
        this.mContext = context.getApplicationContext();
        Handler workerHandler = KeyguardFingerprintUtils.getWorkerHandler();
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("oplus_fingerprint_quick_launch_switch"), false, new ContentObserver(this, workerHandler) { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting.1
            public final /* synthetic */ FpQLSetting this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        this.this$0.handleFpQuickLaunchEnableChange();
                        break;
                    default:
                        FpQLSetting fpQLSetting = this.this$0;
                        int intForUser = Settings.Secure.getIntForUser(fpQLSetting.mContext.getContentResolver(), "quick_launch_switch_when_fingerprint_is_turned_off", 0, -2);
                        fpQLSetting.mIsFpQuickLaunchTmpEnable = intForUser == 1;
                        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "handleFpQuickLaunchTmpEnableChange val=", "FpQLSetting");
                        break;
                }
            }
        }, -1);
        final int i2 = 1;
        MultiUserContentHelper.registerForUserSwitch(context, MultiUserContentHelper.getSecureUri("quick_launch_switch_when_fingerprint_is_turned_off"), false, new ContentObserver(this, workerHandler) { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting.1
            public final /* synthetic */ FpQLSetting this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        this.this$0.handleFpQuickLaunchEnableChange();
                        break;
                    default:
                        FpQLSetting fpQLSetting = this.this$0;
                        int intForUser = Settings.Secure.getIntForUser(fpQLSetting.mContext.getContentResolver(), "quick_launch_switch_when_fingerprint_is_turned_off", 0, -2);
                        fpQLSetting.mIsFpQuickLaunchTmpEnable = intForUser == 1;
                        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "handleFpQuickLaunchTmpEnableChange val=", "FpQLSetting");
                        break;
                }
            }
        }, -1);
    }

    public static FpQLSetting getInstance(Context context) {
        if (sInstance == null) {
            synchronized (FpQLSetting.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FpQLSetting(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void setFpQuickLaunchEnable(Context context, boolean z) {
        ContentResolver contentResolver;
        if (context == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        Settings.Secure.putIntForUser(contentResolver, "oplus_fingerprint_quick_launch_switch", z ? 1 : 0, -2);
    }

    public final void handleFpQuickLaunchEnableChange() {
        int intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "oplus_fingerprint_quick_launch_switch", 0, -2);
        this.mIsFpQuickLaunchEnable = intForUser == 1;
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "handleFpQuickLaunchEnableChange val=", "FpQLSetting");
    }
}
