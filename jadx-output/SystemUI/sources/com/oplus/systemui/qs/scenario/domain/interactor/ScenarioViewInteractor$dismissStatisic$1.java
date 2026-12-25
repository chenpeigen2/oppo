package com.oplus.systemui.qs.scenario.domain.interactor;

import com.oplus.systemui.qs.base.util.ScenarioStatUtil;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioViewInteractor$dismissStatisic$1 implements Runnable {
    public static final ScenarioViewInteractor$dismissStatisic$1 INSTANCE = new ScenarioViewInteractor$dismissStatisic$1();

    @Override // java.lang.Runnable
    public final void run() {
        SeparateQSStatisicUtil separateQSStatisicUtil = SeparateQSStatisicUtil.INSTANCE;
        separateQSStatisicUtil.getScenarioStat().getFunctionStats().clear();
        separateQSStatisicUtil.getScenarioStat().getFunctionStats().put("", 1);
        ScenarioStatUtil.INSTANCE.add(separateQSStatisicUtil.getScenarioStat());
    }
}
