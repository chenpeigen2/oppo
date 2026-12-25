package com.oplus.systemui.volume.utils;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.OplusVibrateHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusRMChangeVibrateHelper {
    private final OplusVibrateHelper vibrateHelper;

    public OplusRMChangeVibrateHelper(OplusVibrateHelper oplusVibrateHelper) {
        this.vibrateHelper = oplusVibrateHelper;
    }

    public final boolean vibrateOnRMChanged(int i, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            FeatureOption.INSTANCE.getClass();
            Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(",isSupportGameHyperButton = ", "OplusRMChangeVibrateUtil-->", KeyguardLogger$$ExternalSyntheticOutline0.m(i, "vibrateOnRMChanged: ringerMode = ", ", fromTag = ", str, ", isOplusActionButton = "), FeatureOption.isOplusActionButton(), FeatureOption.isSupportGameHyperButton()));
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportGameHyperButton() && !FeatureOption.isOplusActionButton()) {
            return false;
        }
        Integer num = i != 1 ? i != 2 ? null : 308 : 430;
        if (num == null) {
            return false;
        }
        this.vibrateHelper.vibrate(LogUtil.TAG_VOLUME, num.intValue(), -1, 5);
        return true;
    }
}
