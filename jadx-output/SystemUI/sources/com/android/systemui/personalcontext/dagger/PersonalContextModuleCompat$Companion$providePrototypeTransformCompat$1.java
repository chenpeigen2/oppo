package com.android.systemui.personalcontext.dagger;

import android.service.personalcontext.hint.ContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1 implements PrototypeTransformCompat {
    @Override // com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat
    public /* bridge */ /* synthetic */ Object transform(ContextHint contextHint) {
        return super.transform(contextHint);
    }

    @Override // com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat
    public /* bridge */ /* synthetic */ List transformChildren(InsightCollection insightCollection) {
        return super.transformChildren(insightCollection);
    }

    @Override // com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat
    public /* bridge */ /* synthetic */ Object transform(ContextInsight contextInsight) {
        return super.transform(contextInsight);
    }
}
