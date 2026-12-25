package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DemoModeMobileConnectionDataSourceKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((BuildScope) obj).toEvents(this.f$0._mobileCommands, TaggingKt.nameTag("DemoModeMobileConnectionDataSourceKairosImpl.mobileEvents"));
    }
}
