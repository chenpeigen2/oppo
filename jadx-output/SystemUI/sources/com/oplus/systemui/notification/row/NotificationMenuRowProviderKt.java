package com.oplus.systemui.notification.row;

import android.graphics.drawable.Drawable;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationMenuRowProviderKt {
    public static final void setBlendRange(MetaBallBlurDrawable metaBallBlurDrawable, int i, String str, int i2) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() && i > 0 && i2 == 1) {
            return;
        }
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isNotificationCapsuleMetaBallEnable || i <= 0) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, LogUtil.TAG_COMMON, (metaBallBlurDrawable != null ? Integer.valueOf(metaBallBlurDrawable.hashCode()) : null) + " - setBlendRange(" + i + "); reason=" + str, null, 8);
            if (metaBallBlurDrawable != null) {
                metaBallBlurDrawable.setBlendRange(i);
            }
        }
    }

    public static final MetaBallBlurDrawable tryGetMetaBallBlurDrawable(Drawable drawable) {
        if (drawable instanceof MetaBallBlurDrawable) {
            return (MetaBallBlurDrawable) drawable;
        }
        if (drawable instanceof PlatformBlurDrawable) {
            BlurDrawable blurDrawable = ((PlatformBlurDrawable) drawable).getBlurDrawable();
            if (blurDrawable instanceof MetaBallBlurDrawable) {
                return (MetaBallBlurDrawable) blurDrawable;
            }
        } else if (drawable instanceof MaskBlurDrawable) {
            ViewBlurProxy viewBlurProxy = ((MaskBlurDrawable) drawable).getViewBlurProxy();
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            Drawable blurDrawable2 = viewBlurProxy.getBlurDrawable(null);
            if (blurDrawable2 != null) {
                return tryGetMetaBallBlurDrawable(blurDrawable2);
            }
        }
        return null;
    }
}
