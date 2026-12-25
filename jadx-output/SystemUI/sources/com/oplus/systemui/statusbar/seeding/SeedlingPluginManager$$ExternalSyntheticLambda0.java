package com.oplus.systemui.statusbar.seeding;

import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SeedlingPluginManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeedlingPluginManager f$0;

    public /* synthetic */ SeedlingPluginManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SeedlingPluginManager seedlingPluginManager = this.f$0;
        switch (i) {
            case 0:
                return SeedlingPluginManager.$r8$lambda$iiXG7Ic1ttEj1QtimIz022HG5V4(seedlingPluginManager);
            case 1:
                SeedlingPluginManager.Companion companion = SeedlingPluginManager.Companion;
                SeedlingPluginManager$mScreenLifeCycleObserver$2$1 seedlingPluginManager$mScreenLifeCycleObserver$2$1 = new SeedlingPluginManager$mScreenLifeCycleObserver$2$1();
                seedlingPluginManager$mScreenLifeCycleObserver$2$1.this$0 = seedlingPluginManager;
                VarHandle.storeStoreFence();
                return seedlingPluginManager$mScreenLifeCycleObserver$2$1;
            default:
                SeedlingPluginManager.Companion companion2 = SeedlingPluginManager.Companion;
                SeedlingPluginManager.RunnableC22881 runnableC22881 = new SeedlingPluginManager.RunnableC22881(1);
                runnableC22881.this$0 = seedlingPluginManager;
                VarHandle.storeStoreFence();
                return runnableC22881;
        }
    }
}
