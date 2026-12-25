package androidx.compose.runtime;

import androidx.compose.runtime.BroadcastFrameClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BroadcastFrameClock$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        int i = BroadcastFrameClock.$r8$clinit;
        ((BroadcastFrameClock.FrameAwaiter) obj).resume(j);
        return Unit.INSTANCE;
    }
}
