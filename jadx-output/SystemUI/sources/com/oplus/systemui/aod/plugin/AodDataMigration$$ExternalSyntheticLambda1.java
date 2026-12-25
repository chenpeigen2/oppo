package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.net.Uri;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodDataMigration$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ Context f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.revokeUriPermission((Uri) obj, 1);
    }
}
