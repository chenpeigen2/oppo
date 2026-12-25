package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewClockViewModel {
    private final MutableStateFlow _showClock;
    private final KeyguardPreviewInteractor interactor;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final Flow previewClockSize;
    private final Flow showClock;

    public KeyguardPreviewClockViewModel(KeyguardPreviewInteractor keyguardPreviewInteractor, KeyguardClockViewModel keyguardClockViewModel) {
        this.interactor = keyguardPreviewInteractor;
        this.keyguardClockViewModel = keyguardClockViewModel;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(!getShouldHideClock()));
        this._showClock = MutableStateFlow;
        this.showClock = FlowKt.asStateFlow(MutableStateFlow);
        this.previewClockSize = keyguardPreviewInteractor.getPreviewClockSize();
    }

    public final Flow getPreviewClockSize() {
        return this.previewClockSize;
    }

    public final boolean getShouldHideClock() {
        return this.interactor.getShouldHideClock();
    }

    public final boolean getShouldHighlightSelectedAffordance() {
        return this.interactor.getShouldHighlightSelectedAffordance();
    }

    public final Flow getShowClock() {
        return this.showClock;
    }

    public final Flow isLargeClockVisible() {
        Flow flow = this.previewClockSize;
        KeyguardPreviewClockViewModel$special$$inlined$map$1 keyguardPreviewClockViewModel$special$$inlined$map$1 = new KeyguardPreviewClockViewModel$special$$inlined$map$1(0);
        keyguardPreviewClockViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return keyguardPreviewClockViewModel$special$$inlined$map$1;
    }

    public final Flow isSmallClockVisible() {
        Flow flow = this.previewClockSize;
        KeyguardPreviewClockViewModel$special$$inlined$map$1 keyguardPreviewClockViewModel$special$$inlined$map$1 = new KeyguardPreviewClockViewModel$special$$inlined$map$1(1);
        keyguardPreviewClockViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return keyguardPreviewClockViewModel$special$$inlined$map$1;
    }

    public final void setShowClock(boolean z) {
        this._showClock.setValue(Boolean.valueOf(z));
    }

    public final boolean shouldSmallDateWeatherBeBelowLargeClock() {
        return ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock().getValue()).booleanValue();
    }

    public final boolean shouldSmallDateWeatherBeBelowSmallClock() {
        return ((Boolean) this.keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock().getValue()).booleanValue();
    }
}
