package com.google.android.setupcompat.util;

import android.content.Context;
import android.os.Bundle;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DelightHelper {
    public static final DelightHelper INSTANCE = new DelightHelper();

    public static final boolean shouldApplyAnimatedIcon(Context context) {
        if (context != null) {
            Bundle partnerBundle = PartnerConfigHelper.getPartnerBundle(context, PartnerConfigHelper.IS_ANIMATED_ICON_ENABLED, PartnerConfigHelper.enableAnimatedIconBundle);
            PartnerConfigHelper.enableAnimatedIconBundle = partnerBundle;
            if (partnerBundle != null && !partnerBundle.isEmpty()) {
                return PartnerConfigHelper.enableAnimatedIconBundle.getBoolean(PartnerConfigHelper.IS_ANIMATED_ICON_ENABLED, false);
            }
        }
        return false;
    }

    public static final boolean shouldApplyAnimatedQrCode(Context context) {
        if (context != null) {
            Bundle partnerBundle = PartnerConfigHelper.getPartnerBundle(context, PartnerConfigHelper.IS_ANIMATED_QR_CODE_ENABLED, PartnerConfigHelper.enableAnimatedQrCodeBundle);
            PartnerConfigHelper.enableAnimatedQrCodeBundle = partnerBundle;
            if (partnerBundle != null && !partnerBundle.isEmpty()) {
                return PartnerConfigHelper.enableAnimatedQrCodeBundle.getBoolean(PartnerConfigHelper.IS_ANIMATED_QR_CODE_ENABLED, false);
            }
        }
        return false;
    }

    public static final boolean shouldApplyDelightfulSetup(Context context) {
        if (context != null) {
            Bundle partnerBundle = PartnerConfigHelper.getPartnerBundle(context, PartnerConfigHelper.IS_DELIGHTFUL_SETUP_ENABLED, PartnerConfigHelper.enableDelightfulSetupBundle);
            PartnerConfigHelper.enableDelightfulSetupBundle = partnerBundle;
            if (partnerBundle != null && !partnerBundle.isEmpty()) {
                return PartnerConfigHelper.enableDelightfulSetupBundle.getBoolean(PartnerConfigHelper.IS_DELIGHTFUL_SETUP_ENABLED, false);
            }
        }
        return false;
    }
}
