package com.oplus.systemui.qs.slider;

import android.content.Context;
import com.oplus.systemui.qs.base.util.QsUserContextProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSVolumeDialogController$userContextProvider$1 implements QsUserContextProvider {
    public /* synthetic */ OplusQSVolumeDialogController this$0;

    @Override // com.oplus.systemui.qs.base.util.QsUserContextProvider
    public Context getCurrentUserContext() {
        return this.this$0.userTracker.getUserContext();
    }
}
