package com.google.android.setupcompat.util;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class KeyboardHelper {
    public static boolean hasHardwareKeyboard(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        return (configuration.keyboard == 1 || configuration.hardKeyboardHidden == 2) ? false : true;
    }

    public static boolean isKeyboardFocusEnhancementEnabled(Context context) {
        synchronized (PartnerConfigHelper.class) {
            Bundle bundle = PartnerConfigHelper.keyboardFocusEnhancementBundle;
            if (bundle == null || bundle.isEmpty()) {
                try {
                    PartnerConfigHelper.keyboardFocusEnhancementBundle = context.getContentResolver().call(PartnerConfigHelper.getContentUri(), PartnerConfigHelper.IS_KEYBOARD_FOCUS_ENHANCEMENT_ENABLED_METHOD, (String) null, (Bundle) null);
                } catch (IllegalArgumentException | SecurityException unused) {
                    Log.w("PartnerConfigHelper", "SetupWizard keyboard focus enhancement status unknown; return as false.");
                    PartnerConfigHelper.keyboardFocusEnhancementBundle = null;
                    return false;
                }
            }
            Bundle bundle2 = PartnerConfigHelper.keyboardFocusEnhancementBundle;
            if (bundle2 != null && !bundle2.isEmpty()) {
                return PartnerConfigHelper.keyboardFocusEnhancementBundle.getBoolean(PartnerConfigHelper.IS_KEYBOARD_FOCUS_ENHANCEMENT_ENABLED_METHOD);
            }
            return false;
        }
    }
}
