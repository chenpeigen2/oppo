package com.android.systemui.ambient.statusbar.ui;

import android.graphics.RectF;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AmbientStatusBarViewModel extends ExclusiveActivatable {
    private final StateFlow ongoingActivityChips;
    private final OngoingActivityChipsViewModel ongoingActivityChipsViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AmbientStatusBarViewModel create(OngoingActivityChipsViewModel ongoingActivityChipsViewModel);
    }

    public AmbientStatusBarViewModel(OngoingActivityChipsViewModel ongoingActivityChipsViewModel) {
        this.ongoingActivityChipsViewModel = ongoingActivityChipsViewModel;
        this.ongoingActivityChips = ongoingActivityChipsViewModel.getChips();
    }

    public final StateFlow getOngoingActivityChips() {
        return this.ongoingActivityChips;
    }

    public final void onChipBoundsChanged(String str, RectF rectF) {
        this.ongoingActivityChipsViewModel.onChipBoundsChanged(str, rectF);
    }
}
