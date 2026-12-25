package com.android.systemui.shared.navigationbar;

import android.util.Log;
import android.view.CompositionSamplingListener;
import android.view.SurfaceControl;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionSamplingHelper$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ RegionSamplingHelper f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RegionSamplingHelper regionSamplingHelper = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        boolean z = RegionSamplingHelper.IS_INVERT_COLOR_DISABLED;
        Log.d("RegionSamplingHelper =", "   mCompositionSamplingListener.unregister");
        RegionSamplingHelper.SysuiCompositionSamplingListener sysuiCompositionSamplingListener = regionSamplingHelper.mCompositionSamplingListener;
        RegionSamplingHelper.AnonymousClass3 anonymousClass3 = regionSamplingHelper.mSamplingListener;
        sysuiCompositionSamplingListener.getClass();
        CompositionSamplingListener.unregister(anonymousClass3);
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        surfaceControl.release();
    }
}
