package com.android.systemui.volume.panel.component.captioning.domain;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.accessibility.domain.interactor.CaptioningInteractor;
import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CaptioningAvailabilityCriteria implements ComponentAvailabilityCriteria {
    private final StateFlow availability;
    private final CoroutineScope scope;
    private final UiEventLogger uiEventLogger;

    public CaptioningAvailabilityCriteria(CaptioningInteractor captioningInteractor, CoroutineScope coroutineScope, UiEventLogger uiEventLogger) {
        this.scope = coroutineScope;
        this.uiEventLogger = uiEventLogger;
        this.availability = FlowKt.stateIn(FlowKt.onEach(captioningInteractor.isSystemAudioCaptioningUiEnabled(), new CaptioningAvailabilityCriteria$availability$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    @Override // com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria
    public Flow isAvailable() {
        return this.availability;
    }
}
