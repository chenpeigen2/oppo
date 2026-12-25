package com.oplus.systemui.statusbar.pipeline;

import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWifiSignalExImpl$bindEx$typefaceCallback$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusWifiSignalExImpl f$0;
    public /* synthetic */ OplusWifiSignalExImpl$bindEx$typefaceCallback$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusWifiSignalExImpl oplusWifiSignalExImpl = this.f$0;
        SystemTypefaceHelper.Companion.getInstance(oplusWifiSignalExImpl.context).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
