package com.oplus.systemui.plugins.qs;

import android.content.Context;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSPluginImpl$onUserRemoved$1$1 implements Runnable {
    public /* synthetic */ Context $it;
    public /* synthetic */ int $userId;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQsGuideSpUtils.clearScenarioAssistantSharedPreferences(this.$it, this.$userId);
    }
}
