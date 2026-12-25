package com.android.systemui.theme;

import android.content.om.FabricatedOverlay;
import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.oplusos.systemui.util.OpUtils;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ ThemeOverlayController f$0;
    public /* synthetic */ FabricatedOverlay f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThemeOverlayController themeOverlayController = this.f$0;
        FabricatedOverlay fabricatedOverlay = this.f$1;
        Pair pair = (Pair) obj;
        String str = "android:color/system_" + ((String) pair.first);
        if (!"neutral2_900".equals(pair.first) || OpUtils.sIsClosedSuperFirewall) {
            fabricatedOverlay.setResourceValue(str.concat("_light"), 28, ((DynamicColor) pair.second).getArgb(themeOverlayController.mLightColorScheme.getMaterialScheme()), (String) null);
            fabricatedOverlay.setResourceValue(str.concat("_dark"), 28, ((DynamicColor) pair.second).getArgb(themeOverlayController.mDarkColorScheme.getMaterialScheme()), (String) null);
        } else {
            fabricatedOverlay.setResourceValue(str.concat("_light"), 28, -15262937, (String) null);
            fabricatedOverlay.setResourceValue(str.concat("_dark"), 28, -15262937, (String) null);
        }
    }
}
