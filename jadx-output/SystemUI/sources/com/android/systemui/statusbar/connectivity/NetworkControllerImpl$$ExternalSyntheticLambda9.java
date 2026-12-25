package com.android.systemui.statusbar.connectivity;

import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        boolean z = NetworkControllerImpl.DEBUG;
        ((LogMessage) obj).setStr1(str);
        return Unit.INSTANCE;
    }
}
