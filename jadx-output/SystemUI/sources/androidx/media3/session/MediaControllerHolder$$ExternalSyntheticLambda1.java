package androidx.media3.session;

import androidx.media3.common.util.Util;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerHolder$$ExternalSyntheticLambda1 implements Executor {
    public /* synthetic */ MediaControllerHolder f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Util.postOrRun(this.f$0.handler, runnable);
    }
}
