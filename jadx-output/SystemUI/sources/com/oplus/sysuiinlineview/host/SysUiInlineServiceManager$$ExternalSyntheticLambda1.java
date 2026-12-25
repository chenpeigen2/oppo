package com.oplus.sysuiinlineview.host;

import android.os.Bundle;
import com.oplus.sysuiinlineview.ISysUiInlineCallback;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SysUiInlineServiceManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ String f$0;
    public /* synthetic */ ISysUiInlineCallback f$1;
    public /* synthetic */ Bundle f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SysUiInlineServiceWrapper) obj).onHostViewCreate(this.f$0, this.f$1, this.f$2);
    }
}
