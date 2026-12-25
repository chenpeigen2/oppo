package com.oplus.systemui.statusbar.pipeline.shared.ui.binder;

import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatClockViewBindingImpl implements StatClockViewBinding {
    private final OplusHomeStatusBarViewModel viewModel;

    public StatClockViewBindingImpl(OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel) {
        this.viewModel = oplusHomeStatusBarViewModel;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.binder.StatClockViewBinding
    public void onLayoutAreasChanged(Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2) {
        this.viewModel.notifyClockLayoutAreasChanged(pair, pair2);
    }
}
