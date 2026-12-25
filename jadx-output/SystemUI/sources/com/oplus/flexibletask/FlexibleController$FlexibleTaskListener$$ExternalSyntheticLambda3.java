package com.oplus.flexibletask;

import android.content.res.Configuration;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ Configuration f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((FlexibleTaskManager) obj).onDisplayConfigurationChanged(this.f$0, this.f$1);
    }
}
