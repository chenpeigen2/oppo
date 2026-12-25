package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarRegionSamplingViewModel$SamplingRegion$createRegionSamplingHelper$1 implements RegionSamplingHelper.SamplingCallback {
    public /* synthetic */ StatusBarRegionSamplingViewModel.SamplingRegion this$0;

    @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
    public final Rect getSampledRegion(View view) {
        return (Rect) this.this$0.samplingBounds.invoke();
    }

    @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
    public final void onRegionDarknessChanged(boolean z) {
        StatusBarRegionSamplingViewModel.SamplingRegion samplingRegion = this.this$0;
        if (Intrinsics.areEqual(samplingRegion.regionIsDark, Boolean.valueOf(z))) {
            return;
        }
        samplingRegion.regionIsDark = Boolean.valueOf(z);
        samplingRegion.onAppearanceRegionChanged.invoke(new AppearanceRegion(z ? 0 : 8, (Rect) samplingRegion.appearanceRegionBounds.invoke()));
    }
}
