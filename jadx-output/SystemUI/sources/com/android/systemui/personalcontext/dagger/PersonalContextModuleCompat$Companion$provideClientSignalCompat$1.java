package com.android.systemui.personalcontext.dagger;

import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import com.android.personalcontext.ace.visualizer.compat.ClientSignalCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PersonalContextModuleCompat$Companion$provideClientSignalCompat$1 implements ClientSignalCompat {
    @Override // com.android.personalcontext.ace.visualizer.compat.ClientSignalCompat
    public /* bridge */ /* synthetic */ boolean containsPiiHint(ContextInsight contextInsight) {
        return super.containsPiiHint(contextInsight);
    }

    @Override // com.android.personalcontext.ace.visualizer.compat.ClientSignalCompat
    public /* bridge */ /* synthetic */ void sendPiiClientSignal(IInsightSurfaceClientInfo iInsightSurfaceClientInfo) {
        super.sendPiiClientSignal(iInsightSurfaceClientInfo);
    }
}
