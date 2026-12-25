package com.oplus.systemui.statusbar.seeding.livealert;

import com.oplus.wrapper.os.SystemProperties;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LiteUmsLoader$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(SystemProperties.getLong("persist.debug.sys.ums.retry_delay", 300000L));
    }
}
