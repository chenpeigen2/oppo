package com.android.systemui.globalactions.data.repository;

import com.android.systemui.globalactions.shared.model.GlobalActionType;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface GlobalActionsRepository {
    List<GlobalActionType> getLockedDeviceStateBlockList();

    List<GlobalActionType> getPossibleGlobalActions();

    List<GlobalActionType> getUnprovisionedDeviceStateBlockList();

    StateFlow isVisible();

    void setVisible(boolean z);
}
