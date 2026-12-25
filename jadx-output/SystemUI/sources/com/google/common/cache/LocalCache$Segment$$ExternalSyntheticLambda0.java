package com.google.common.cache;

import com.google.common.cache.LocalCache;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LocalCache$Segment$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LocalCache.Segment f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ LocalCache.LoadingValueReference f$3;
    public /* synthetic */ ListenableFuture f$4;

    @Override // java.lang.Runnable
    public final void run() {
        LocalCache.Segment segment = this.f$0;
        Object obj = this.f$1;
        int i = this.f$2;
        LocalCache.LoadingValueReference loadingValueReference = this.f$3;
        ListenableFuture listenableFuture = this.f$4;
        int i2 = LocalCache.Segment.$r8$clinit;
        try {
            segment.getAndRecordStats(obj, i, loadingValueReference, listenableFuture);
        } catch (Throwable th) {
            LocalCache.logger.log(Level.WARNING, "Exception thrown during refresh", th);
            loadingValueReference.setException(th);
        }
    }
}
