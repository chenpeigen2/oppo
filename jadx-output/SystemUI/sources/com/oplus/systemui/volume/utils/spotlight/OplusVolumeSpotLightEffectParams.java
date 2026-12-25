package com.oplus.systemui.volume.utils.spotlight;

import android.content.Context;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeSpotLightEffectParams {
    public static final OplusVolumeSpotLightEffectParams INSTANCE = new OplusVolumeSpotLightEffectParams();

    public static final void apply(VolumeSpotLightTarget volumeSpotLightTarget, Context context, COUISpotLightEffectDrawable cOUISpotLightEffectDrawable) {
        cOUISpotLightEffectDrawable.setSpotLightType(context, volumeSpotLightTarget.getSpotLightType$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic());
    }
}
