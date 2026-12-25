package com.android.systemui.shade.domain.interactor;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeExpandedStateInteractorImpl implements ShadeExpandedStateInteractor {
    private final CoroutineScope bgScope;
    private final StateFlow currentlyExpandedElement = StateFlowKt.MutableStateFlow(null);
    private final NotificationShadeElement notificationElement;
    private final QSShadeElement qsElement;

    public ShadeExpandedStateInteractorImpl(ShadeInteractor shadeInteractor, CoroutineScope coroutineScope, NotificationShadeElement notificationShadeElement, QSShadeElement qSShadeElement) {
        this.bgScope = coroutineScope;
        this.notificationElement = notificationShadeElement;
        this.qsElement = qSShadeElement;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor
    public StateFlow getCurrentlyExpandedElement() {
        return this.currentlyExpandedElement;
    }
}
