package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarContentInsetsViewModel {
    private final Flow contentArea = FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new StatusBarContentInsetsViewModel$contentArea$1(this, null)), new StatusBarContentInsetsViewModel$contentArea$2(this, null)));
    private final StatusBarContentInsetsProvider statusBarContentInsetsProvider;

    public StatusBarContentInsetsViewModel(StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        this.statusBarContentInsetsProvider = statusBarContentInsetsProvider;
    }

    public final Flow getContentArea() {
        return this.contentArea;
    }
}
