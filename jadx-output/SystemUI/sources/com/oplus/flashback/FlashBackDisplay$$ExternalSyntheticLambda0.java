package com.oplus.flashback;

import android.content.res.Configuration;
import com.oplus.flashback.utils.SurfaceConfigurationUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackDisplay$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FlashBackDisplay f$0;
    public /* synthetic */ Configuration f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FlashBackDisplay flashBackDisplay = this.f$0;
        SurfaceConfigurationUtil.Companion companion = SurfaceConfigurationUtil.Companion;
        companion.resetDisplayDensity();
        flashBackDisplay.mDefaultDensityDpi = companion.getDefaultDisplayDensity().getDensity();
    }
}
