package com.oplus.systemui.plugins.qs.quickentrance;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScenarioPreviewShowState {
    public static final Companion Companion = new Companion();
    private static volatile ScenarioPreviewShowState instance;
    private volatile String currentScenarioName;
    public volatile long lastShowTime;
    private final ConcurrentHashMap<String, Boolean> scenarioNameMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScenarioPreviewShowState getInstance() {
            ScenarioPreviewShowState scenarioPreviewShowState;
            ScenarioPreviewShowState scenarioPreviewShowState2 = ScenarioPreviewShowState.instance;
            if (scenarioPreviewShowState2 != null) {
                return scenarioPreviewShowState2;
            }
            synchronized (this) {
                scenarioPreviewShowState = ScenarioPreviewShowState.instance;
                if (scenarioPreviewShowState == null) {
                    scenarioPreviewShowState = new ScenarioPreviewShowState();
                    ScenarioPreviewShowState.instance = scenarioPreviewShowState;
                }
            }
            return scenarioPreviewShowState;
        }
    }

    public static final ScenarioPreviewShowState getInstance() {
        return Companion.getInstance();
    }

    public final String getCurrentScenarioName() {
        return this.currentScenarioName;
    }

    public final long getLastShowTime() {
        return this.lastShowTime;
    }

    public final Boolean getValue(String str) {
        return this.scenarioNameMap.get(str);
    }

    public final boolean isFirstShow(String str) {
        return (str == null || str.length() == 0 || !Intrinsics.areEqual(this.scenarioNameMap.get(str), Boolean.FALSE)) ? false : true;
    }

    public final void setCurrentScenarioName(String str) {
        this.currentScenarioName = str;
    }

    public final void setValue(String str, boolean z) {
        this.scenarioNameMap.put(str, Boolean.valueOf(z));
    }
}
