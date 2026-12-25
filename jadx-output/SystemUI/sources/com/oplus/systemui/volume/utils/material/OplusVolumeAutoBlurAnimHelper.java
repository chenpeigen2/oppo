package com.oplus.systemui.volume.utils.material;

import android.graphics.drawable.Drawable;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeAutoBlurAnimHelper {
    public static final OplusVolumeAutoBlurAnimHelper INSTANCE = new OplusVolumeAutoBlurAnimHelper();

    public static final void applyBlurAmount(AutoBlurDrawable autoBlurDrawable, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        if (!Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
            viewBlurProxy.setBlurAmount(fCoerceIn);
            Drawable defaultDrawable = autoBlurDrawable.getDefaultDrawable();
            if (defaultDrawable != null) {
                defaultDrawable.setAlpha(RangesKt___RangesKt.coerceIn((int) (255.0f * fCoerceIn), 0, 255));
                return;
            }
            return;
        }
        viewBlurProxy.setBlurAmount(fCoerceIn);
        viewBlurProxy.invalidatePath();
        PlatformBlurDrawable cachePlatformStaticBlurDrawable = viewBlurProxy.getCachePlatformStaticBlurDrawable();
        if (cachePlatformStaticBlurDrawable != null) {
            cachePlatformStaticBlurDrawable.invalidateSelf();
        }
    }

    public static final void restoreFullBlurAmount(AutoBlurDrawable autoBlurDrawable) {
        applyBlurAmount(autoBlurDrawable, 1.0f);
    }
}
