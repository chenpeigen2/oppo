package com.android.app.displaylib;

import android.os.Looper;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerDisplayInstanceRepositoryImpl$get$instance$1$1 implements Function {
    public /* synthetic */ int $displayId;
    public /* synthetic */ Ref$BooleanRef $newlyCreated;
    public /* synthetic */ PerDisplayInstanceRepositoryImpl this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Integer num = (Integer) obj;
        PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = this.this$0;
        if (perDisplayInstanceRepositoryImpl.createInstanceEagerly && perDisplayInstanceRepositoryImpl.mainThreadForDefaultDisplayEagerlyCreation && this.$displayId == 0 && !Looper.getMainLooper().isCurrentThread()) {
            this.this$0.errorLog("get(" + this.$displayId + "): called from a non main-thread despite mainThreadForDefaultDisplayEagerlyCreation is true. Thread.currentThread()=" + Thread.currentThread().getName());
        }
        this.this$0.log("creating instance for displayId=" + num + ", as it wasn't available.");
        TrackTracer trackTracer = this.this$0.t;
        PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl2 = this.this$0;
        PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2(1);
        perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2.f$0 = perDisplayInstanceRepositoryImpl2;
        perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2.f$1 = num;
        VarHandle.storeStoreFence();
        PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda22 = new PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2(2);
        perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda22.f$0 = perDisplayInstanceRepositoryImpl2;
        perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda22.f$1 = num;
        VarHandle.storeStoreFence();
        Object objTraceSyncAndAsync = trackTracer.traceSyncAndAsync(perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2, perDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda22);
        this.this$0.log("creation for displayId=" + num + " finished.");
        if (objTraceSyncAndAsync == null) {
            this.this$0.errorLog("get(" + this.$displayId + "): returning null because createInstance(" + num + ") returned null.");
        }
        this.$newlyCreated.element = true;
        return objTraceSyncAndAsync;
    }
}
