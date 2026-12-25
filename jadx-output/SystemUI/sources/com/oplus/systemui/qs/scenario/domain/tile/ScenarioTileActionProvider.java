package com.oplus.systemui.qs.scenario.domain.tile;

import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileActionInfo;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ScenarioTileActionProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScenarioTileActionProvider create(ScenarioTileActionInfo scenarioTileActionInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileDetailProvider {
        void navigationToDetail(ScenarioAssistantNavigation scenarioAssistantNavigation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileStateReadProvider {
        StateFlow getTileState();

        boolean isActive();

        boolean isInoperable();

        boolean isUnavailable();

        void setListening(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileStateWriteProvider {
        String switchTileState(boolean z, boolean z2, boolean z3);
    }
}
