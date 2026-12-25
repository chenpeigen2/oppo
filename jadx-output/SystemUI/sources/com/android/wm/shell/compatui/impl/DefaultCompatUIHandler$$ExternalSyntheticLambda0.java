package com.android.wm.shell.compatui.impl;

import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUISpec;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultCompatUIHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DefaultCompatUIHandler f$0;
    public /* synthetic */ CompatUIInfo f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DefaultCompatUIHandler.onCompatInfoChanged$lambda$1(this.f$0, this.f$1, (CompatUISpec) obj);
    }
}
