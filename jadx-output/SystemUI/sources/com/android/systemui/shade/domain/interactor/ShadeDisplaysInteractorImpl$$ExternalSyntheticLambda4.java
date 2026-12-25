package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.shade.ShadeDisplayChangePerformanceTracker;
import com.android.systemui.shade.ShadeTraceLogger;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeDisplaysInteractorImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ShadeDisplaysInteractorImpl.$r8$lambda$pCFHtLylGX7v5iVaJt29JkfhUFQ(this.f$0, this.f$1);
            default:
                ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.f$0;
                int i = this.f$1;
                ((ShadeDisplayChangePerformanceTracker) shadeDisplaysInteractorImpl.shadeDisplayChangePerformanceTrackerLazy.get()).onShadeDisplayChanging(i);
                TrackTracer t = ShadeTraceLogger.INSTANCE.getT();
                ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda3 shadeDisplaysInteractorImpl$$ExternalSyntheticLambda3 = new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda3();
                shadeDisplaysInteractorImpl$$ExternalSyntheticLambda3.f$0 = i;
                VarHandle.storeStoreFence();
                ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4 = new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda4(0);
                shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4.f$0 = shadeDisplaysInteractorImpl;
                shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4.f$1 = i;
                VarHandle.storeStoreFence();
                t.traceSyncAndAsync(shadeDisplaysInteractorImpl$$ExternalSyntheticLambda3, shadeDisplaysInteractorImpl$$ExternalSyntheticLambda4);
                return Unit.INSTANCE;
        }
    }
}
