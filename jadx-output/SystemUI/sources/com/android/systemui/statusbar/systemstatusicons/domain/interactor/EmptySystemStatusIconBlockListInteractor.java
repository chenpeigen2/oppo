package com.android.systemui.statusbar.systemstatusicons.domain.interactor;

import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EmptySystemStatusIconBlockListInteractor implements SystemStatusIconBlocklistInteractor {
    private final Flow blockedIconSlots = FlowKt.flowOf(SetsKt__SetsKt.emptySet());

    @Override // com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor
    public Flow getBlockedIconSlots() {
        return this.blockedIconSlots;
    }
}
