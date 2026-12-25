package com.oplus.systemui.qs.scenario.domain.tile;

import android.util.Log;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTilePluginActionInfo;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTilePluginProvider implements ScenarioTileActionProvider, ScenarioTileActionProvider.ScenarioTileDetailProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScenarioTilePluginProvider";
    private final ScenarioTilePluginActionInfo pluginInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTilePluginProviderFactory {
        ScenarioTilePluginProvider create(ScenarioTilePluginActionInfo scenarioTilePluginActionInfo);
    }

    public ScenarioTilePluginProvider(ScenarioTilePluginActionInfo scenarioTilePluginActionInfo) {
        this.pluginInfo = scenarioTilePluginActionInfo;
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileDetailProvider
    public void navigationToDetail(ScenarioAssistantNavigation scenarioAssistantNavigation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioTilePluginProvider-->".concat("navigationToDetail: pluginInfo = " + this.pluginInfo));
        }
    }
}
