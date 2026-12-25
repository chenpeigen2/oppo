package com.oplus.systemui.qs.scenario.domain.tile;

import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileContentProvider;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileInlineProvider;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileIntentProvider;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTilePluginProvider;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileSettingsProvider;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileInlineActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileIntentActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTilePluginActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileProviderActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileSettingsActionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileActionProviderFactory implements ScenarioTileActionProvider.Factory {
    private final ScenarioTileContentProvider.ScenarioTileContentProviderFactory contentProviderFactory;
    private final ScenarioTileInlineProvider.ScenarioTileInlineProviderFactory inlineProviderFactory;
    private final ScenarioTileIntentProvider.ScenarioTileIntentProviderFactory intentProviderFactory;
    private final ScenarioTilePluginProvider.ScenarioTilePluginProviderFactory pluginProviderFactory;
    private final ScenarioTileSettingsProvider.ScenarioTileSettingsProviderFactory settingsProviderFactory;

    public ScenarioTileActionProviderFactory(ScenarioTileSettingsProvider.ScenarioTileSettingsProviderFactory scenarioTileSettingsProviderFactory, ScenarioTileContentProvider.ScenarioTileContentProviderFactory scenarioTileContentProviderFactory, ScenarioTileIntentProvider.ScenarioTileIntentProviderFactory scenarioTileIntentProviderFactory, ScenarioTilePluginProvider.ScenarioTilePluginProviderFactory scenarioTilePluginProviderFactory, ScenarioTileInlineProvider.ScenarioTileInlineProviderFactory scenarioTileInlineProviderFactory) {
        this.settingsProviderFactory = scenarioTileSettingsProviderFactory;
        this.contentProviderFactory = scenarioTileContentProviderFactory;
        this.intentProviderFactory = scenarioTileIntentProviderFactory;
        this.pluginProviderFactory = scenarioTilePluginProviderFactory;
        this.inlineProviderFactory = scenarioTileInlineProviderFactory;
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.Factory
    public ScenarioTileActionProvider create(ScenarioTileActionInfo scenarioTileActionInfo) {
        if (scenarioTileActionInfo instanceof ScenarioTileSettingsActionInfo) {
            return this.settingsProviderFactory.create((ScenarioTileSettingsActionInfo) scenarioTileActionInfo);
        }
        if (scenarioTileActionInfo instanceof ScenarioTileProviderActionInfo) {
            return this.contentProviderFactory.create((ScenarioTileProviderActionInfo) scenarioTileActionInfo);
        }
        if (scenarioTileActionInfo instanceof ScenarioTileIntentActionInfo) {
            return this.intentProviderFactory.create((ScenarioTileIntentActionInfo) scenarioTileActionInfo);
        }
        if (scenarioTileActionInfo instanceof ScenarioTilePluginActionInfo) {
            return this.pluginProviderFactory.create((ScenarioTilePluginActionInfo) scenarioTileActionInfo);
        }
        if (scenarioTileActionInfo instanceof ScenarioTileInlineActionInfo) {
            return this.inlineProviderFactory.create((ScenarioTileInlineActionInfo) scenarioTileActionInfo);
        }
        return null;
    }
}
