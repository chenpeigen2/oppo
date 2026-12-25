package com.google.android.setupdesign.util;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.android.settingslib.avatarpicker.AvatarPickerActivity;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.util.ThemeResolver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ThemeHelper {
    public static final Logger LOG = new Logger("ThemeHelper");

    public static String colorIntToHex(AvatarPickerActivity avatarPickerActivity, int i) {
        return String.format("#%06X", Integer.valueOf(avatarPickerActivity.getResources().getColor(i) & 16777215));
    }

    public static int getSuwDefaultTheme(Context context) {
        Bundle bundle;
        boolean zIsSetupWizardDayNightEnabled = PartnerConfigHelper.isSetupWizardDayNightEnabled(context);
        Bundle bundle2 = PartnerConfigHelper.suwDefaultThemeBundle;
        String string = null;
        if (bundle2 == null || bundle2.isEmpty()) {
            try {
                PartnerConfigHelper.suwDefaultThemeBundle = context.getContentResolver().call(PartnerConfigHelper.getContentUri(), PartnerConfigHelper.GET_SUW_DEFAULT_THEME_STRING_METHOD, (String) null, (Bundle) null);
                bundle = PartnerConfigHelper.suwDefaultThemeBundle;
                if (bundle != null && !bundle.isEmpty()) {
                    string = PartnerConfigHelper.suwDefaultThemeBundle.getString(PartnerConfigHelper.GET_SUW_DEFAULT_THEME_STRING_METHOD);
                }
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard default theme status unknown; return as null.");
                PartnerConfigHelper.suwDefaultThemeBundle = null;
            }
        } else {
            bundle = PartnerConfigHelper.suwDefaultThemeBundle;
            if (bundle != null) {
                string = PartnerConfigHelper.suwDefaultThemeBundle.getString(PartnerConfigHelper.GET_SUW_DEFAULT_THEME_STRING_METHOD);
            }
        }
        boolean zShouldApplyModalDialog = PartnerConfigHelper.shouldApplyModalDialog(context);
        Logger logger = LOG;
        if (zShouldApplyModalDialog) {
            logger.atInfo("Applying the modal dialog style");
            return zIsSetupWizardDayNightEnabled ? R.style.SudThemeModalGlifExpressive_DayNight : R.style.SudThemeModalGlifExpressive_Light;
        }
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            logger.atInfo("Return ".concat(zIsSetupWizardDayNightEnabled ? "SudThemeGlifExpressive_DayNight" : "SudThemeGlifExpressive_Light"));
            return zIsSetupWizardDayNightEnabled ? R.style.SudThemeGlifExpressive_DayNight : R.style.SudThemeGlifExpressive_Light;
        }
        int i = zIsSetupWizardDayNightEnabled ? R.style.SudThemeGlifV4_DayNight : R.style.SudThemeGlifV4_Light;
        logger.atInfo("Default theme: " + (zIsSetupWizardDayNightEnabled ? "SudThemeGlifV4_DayNight" : "SudThemeGlifV4_Light") + ", return theme: " + string);
        return new ThemeResolver.Builder().setDefaultTheme(i).setUseDayNight(PartnerConfigHelper.isSetupWizardDayNightEnabled(context)).build().resolve(string, !PartnerConfigHelper.isSetupWizardDayNightEnabled(context));
    }
}
