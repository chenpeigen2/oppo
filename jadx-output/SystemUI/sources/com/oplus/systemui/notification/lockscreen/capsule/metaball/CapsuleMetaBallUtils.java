package com.oplus.systemui.notification.lockscreen.capsule.metaball;

import android.content.Context;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleMetaBallUtils {
    public static final CapsuleMetaBallUtils INSTANCE = new CapsuleMetaBallUtils();

    public static final boolean isSupportMetaBall(Context context) {
        if (context != null) {
            NotificationFeatureOption.INSTANCE.getClass();
            if (NotificationFeatureOption.isNotificationCapsuleMetaBallEnable && !GaussBlurUtils.isGaussBlurDisabled()) {
                ScrimControllerEx.Companion.getClass();
                if (!ScrimControllerEx.isThirdTheme && ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
