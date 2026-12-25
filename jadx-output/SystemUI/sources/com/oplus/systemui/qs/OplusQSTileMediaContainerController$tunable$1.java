package com.oplus.systemui.qs;

import com.android.systemui.tuner.TunerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSTileMediaContainerController$tunable$1 implements TunerService.Tunable {
    public /* synthetic */ OplusQSTileMediaContainerController this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        OplusQSTileMediaContainerController.access$updateViewVisibilityForTuningValue(this.this$0, str, str2);
    }
}
