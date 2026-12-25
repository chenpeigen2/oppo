package com.oplus.systemui.notification.lockscreen.capsule.utils;

import android.content.Context;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleBlurHelper {
    public static final CapsuleBlurHelper INSTANCE = new CapsuleBlurHelper();

    public final boolean supportBlurDrawable(Context context) {
        return ScrimUtil.isMiddleOrHighAnimLevel(context, false);
    }

    public final boolean supportBlurMetaBall(Context context) {
        return supportBlurDrawable(context);
    }

    public final boolean userNormalDrawable(Context context) {
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            return true;
        }
        ScrimControllerEx.Companion.getClass();
        return ScrimControllerEx.isThirdTheme || GaussBlurUtils.isGaussBlurDisabled() || !supportBlurDrawable(context);
    }
}
