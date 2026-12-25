package com.oplus.flashback.settings.base;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemProperties;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import com.android.systemui.R;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flashback.settings.utils.FlashBackDeviceManager;
import com.oplus.flashback.settings.utils.StatusBarUtils;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseSettingActivity extends AppCompatActivity {
    public FlashBackDeviceManager mFlashBackDeviceManager;

    private int getForcedDisplayDensity() {
        String stringForUser = Settings.Secure.getStringForUser(getContentResolver(), "display_density_forced", -2);
        if (stringForUser == null || stringForUser.length() == 0) {
            stringForUser = SystemProperties.get("ro.config.density_override", (String) null);
        }
        if (stringForUser == null || stringForUser.length() <= 0) {
            return 0;
        }
        try {
            return Integer.parseInt(stringForUser);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    private void setDefaultDisplay(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.fontScale = Settings.System.getFloatForUser(getContentResolver(), "font_scale", 1.0f, -2);
        configuration.densityDpi = getForcedDisplayDensity();
        if (configuration.fontScale < 0.0f) {
            configuration.fontScale = 1.0f;
        }
        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            COUIThemeOverlay.getInstance().applyThemeOverlays(this);
            setTheme(R.style.DarkForceStyle);
            setDefaultDisplay(this);
            StatusBarUtils.setStatusBarTransparentAndBlackFont(this);
            StatusBarUtils.setNavigationBarColor(this);
            StatusBarUtils.setDarkStatusIcon(this);
        } catch (Exception e) {
            LogUtils.e("BaseSettingActivity", "initialStyle:" + e);
        }
        this.mFlashBackDeviceManager = new FlashBackDeviceManager(getApplicationContext());
        updateOrientation();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        updateOrientation();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateOrientation() {
        /*
            r5 = this;
            com.oplus.flashback.settings.utils.FlashBackDeviceManager r0 = r5.mFlashBackDeviceManager
            boolean r0 = r0.getIsFoldDisplay()
            r1 = 1
            java.lang.String r2 = "BaseSettingActivity"
            if (r0 == 0) goto L2f
            if (r0 != 0) goto L13
            java.lang.String r0 = "isPadScreen false because is not fold screen yet!"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
            goto L2f
        L13:
            android.content.Context r0 = r5.getApplicationContext()
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r3 = "oplus_system_folding_mode"
            r4 = -1
            int r0 = android.provider.Settings.Global.getInt(r0, r3, r4)
            if (r0 != r1) goto L2a
            java.lang.String r0 = "isPadScreen true"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
            goto L35
        L2a:
            java.lang.String r0 = "isPadScreen false"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
        L2f:
            boolean r0 = com.oplus.flashback.settings.utils.SettingsUtils.isTabletDevice()
            if (r0 == 0) goto L40
        L35:
            java.lang.String r0 = "setRequestedOrientation behind"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
            r0 = 3
            r5.setRequestedOrientation(r0)
            return
        L40:
            java.lang.String r0 = "setRequestedOrientation protrait"
            com.oplus.flashback.utils.LogUtils.d(r2, r0)
            r5.setRequestedOrientation(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.settings.base.BaseSettingActivity.updateOrientation():void");
    }
}
