package com.android.systemui.statusbar.quickactions.data.repository;

import androidx.compose.runtime.State;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionPanelModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface QuickActionChipsRepository {
    State getActivePanel();

    void setActivePanel(QuickActionPanelModel quickActionPanelModel);
}
