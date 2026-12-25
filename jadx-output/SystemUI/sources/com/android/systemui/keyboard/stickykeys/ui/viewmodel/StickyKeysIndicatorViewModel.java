package com.android.systemui.keyboard.stickykeys.ui.viewmodel;

import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import com.android.systemui.keyboard.stickykeys.data.repository.StickyKeysRepository;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StickyKeysIndicatorViewModel {
    private final Flow indicatorContent;

    public StickyKeysIndicatorViewModel(StickyKeysRepository stickyKeysRepository, KeyboardRepository keyboardRepository, CoroutineScope coroutineScope) {
        this.indicatorContent = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.transformLatest(keyboardRepository.isAnyKeyboardConnected(), new StickyKeysIndicatorViewModel$special$$inlined$flatMapLatest$1(null, stickyKeysRepository)), new StickyKeysIndicatorViewModel$special$$inlined$flatMapLatest$2(null, stickyKeysRepository)), coroutineScope, SharingStarted.Companion.getLazily(), MapsKt__MapsKt.emptyMap());
    }

    public final Flow getIndicatorContent() {
        return this.indicatorContent;
    }
}
