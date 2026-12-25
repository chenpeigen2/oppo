package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 implements Function1 {
    public static final DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 INSTANCE = new DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(((LogMessage) obj).getLong1(), "Waiting ", " seconds before showing the satellite icon");
    }
}
