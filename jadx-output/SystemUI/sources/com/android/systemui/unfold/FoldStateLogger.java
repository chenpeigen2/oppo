package com.android.systemui.unfold;

import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.unfold.FoldStateLoggingProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldStateLogger implements FoldStateLoggingProvider.FoldStateLoggingListener {
    private final FoldStateLoggingProvider foldStateLoggingProvider;

    public FoldStateLogger(FoldStateLoggingProvider foldStateLoggingProvider) {
        this.foldStateLoggingProvider = foldStateLoggingProvider;
    }

    public final void init() {
        ((FoldStateLoggingProviderImpl) this.foldStateLoggingProvider).addCallback((Object) this);
    }

    @Override // com.android.systemui.unfold.FoldStateLoggingProvider.FoldStateLoggingListener
    public void onFoldUpdate(FoldStateChange foldStateChange) {
        FrameworkStatsLog.write(414, foldStateChange.getPrevious(), foldStateChange.getCurrent(), foldStateChange.getDtMillis());
    }
}
