package com.android.systemui.statusbar.quickactions.data.repository.impl;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.statusbar.quickactions.data.repository.QuickActionChipsRepository;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionPanelModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionChipsRepositoryImpl implements QuickActionChipsRepository {
    private final MutableState _activePanel;
    private final State activePanel;

    public QuickActionChipsRepositoryImpl() {
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this._activePanel = mutableStateMutableStateOf;
        this.activePanel = mutableStateMutableStateOf;
    }

    @Override // com.android.systemui.statusbar.quickactions.data.repository.QuickActionChipsRepository
    public State getActivePanel() {
        return this.activePanel;
    }

    @Override // com.android.systemui.statusbar.quickactions.data.repository.QuickActionChipsRepository
    public void setActivePanel(QuickActionPanelModel quickActionPanelModel) {
        this._activePanel.setValue(quickActionPanelModel);
    }
}
