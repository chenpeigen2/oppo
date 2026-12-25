package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QuickQuickSettingsRowRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickQuickSettingsRowInteractor {
    public final int defaultRows = 2;
    private final Flow rows;

    public QuickQuickSettingsRowInteractor(QuickQuickSettingsRowRepository quickQuickSettingsRowRepository) {
        this.rows = quickQuickSettingsRowRepository.getRows();
    }

    public final int getDefaultRows() {
        return this.defaultRows;
    }

    public final Flow getRows() {
        return this.rows;
    }
}
