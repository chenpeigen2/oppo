package com.android.systemui.shared.navigationbar;

import android.graphics.Rect;
import android.util.Log;
import android.view.CompositionSamplingListener;
import android.view.SurfaceControl;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionSamplingHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RegionSamplingHelper f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ Rect f$2;

    @Override // java.lang.Runnable
    public final void run() {
        RegionSamplingHelper regionSamplingHelper = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        Rect rect = this.f$2;
        if (surfaceControl != null) {
            boolean z = RegionSamplingHelper.IS_INVERT_COLOR_DISABLED;
            if (!surfaceControl.isValid()) {
                return;
            }
        }
        if (regionSamplingHelper.mSamplingRequestBounds.isEmpty()) {
            Log.e("RegionSamplingHelper", "updateSamplingListener: mSamplingRequestBounds: " + regionSamplingHelper.mSamplingRequestBounds + " is empty");
            return;
        }
        Log.d("RegionSamplingHelper =", "   mCompositionSamplingListener.register");
        RegionSamplingHelper.SysuiCompositionSamplingListener sysuiCompositionSamplingListener = regionSamplingHelper.mCompositionSamplingListener;
        RegionSamplingHelper.AnonymousClass3 anonymousClass3 = regionSamplingHelper.mSamplingListener;
        sysuiCompositionSamplingListener.getClass();
        CompositionSamplingListener.register(anonymousClass3, 0, surfaceControl, rect);
    }
}
