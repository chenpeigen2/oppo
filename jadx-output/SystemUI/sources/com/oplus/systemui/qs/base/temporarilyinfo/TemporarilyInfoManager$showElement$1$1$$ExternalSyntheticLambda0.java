package com.oplus.systemui.qs.base.temporarilyinfo;

import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TemporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TemporarilyInfoManager f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TemporarilyInfoManager temporarilyInfoManager = this.f$0;
        TemporarilyInfoManager.Element element = temporarilyInfoManager.showingElement;
        temporarilyInfoManager.showingElement = null;
        temporarilyInfoManager.trigger("showAfterHideFully", element);
        return Unit.INSTANCE;
    }
}
