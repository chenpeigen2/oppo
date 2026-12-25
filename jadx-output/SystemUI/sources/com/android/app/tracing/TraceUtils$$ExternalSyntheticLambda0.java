package com.android.app.tracing;

import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TraceUtils$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Trace.asyncTraceForTrackEnd(this.f$0, this.f$1, this.f$2);
                break;
            default:
                Trace.asyncTraceForTrackEnd(this.f$0, this.f$1, this.f$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
