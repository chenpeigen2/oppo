package com.oplus.systemui.volume.subDisplay;

import android.view.ViewConfiguration;
import com.oplus.systemui.volume.subDisplay.VolumeSeekBarSubDisplay;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeSeekBarSubDisplay$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VolumeSeekBarSubDisplay f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VolumeSeekBarSubDisplay volumeSeekBarSubDisplay = this.f$0;
        VolumeSeekBarSubDisplay.Companion companion = VolumeSeekBarSubDisplay.Companion;
        return Integer.valueOf(ViewConfiguration.get(volumeSeekBarSubDisplay.getContext()).getScaledTouchSlop());
    }
}
