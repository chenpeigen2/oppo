package com.oplus.systemui.qs.scenario.domain.tile;

import com.oplus.systemui.qs.base.util.ScenarioStatUtil;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileStatisticInfo;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDetailTile$scenarioDetailTileStatisic$1 implements Runnable {
    public /* synthetic */ ScenarioDetailTile this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SeparateQSStatisicUtil separateQSStatisicUtil = SeparateQSStatisicUtil.INSTANCE;
        separateQSStatisicUtil.setSceneTileClick(true);
        separateQSStatisicUtil.getScenarioStat().getFunctionStats().clear();
        ScenarioTileStatisticInfo statistic = this.this$0.scenarioTileInfo.getStatistic();
        String alias = statistic != null ? statistic.getAlias() : null;
        ConcurrentHashMap<String, Integer> functionStats = separateQSStatisicUtil.getScenarioStat().getFunctionStats();
        if (alias == null) {
            alias = this.this$0.scenarioTileInfo.getAliasName();
        }
        functionStats.put(alias, 1);
        ScenarioStatUtil.INSTANCE.add(separateQSStatisicUtil.getScenarioStat());
    }
}
