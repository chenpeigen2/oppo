package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.KairosActivatable;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoModeMobileConnectionDataSourceKairosImpl implements KairosBuilder, DemoModeMobileConnectionDataSourceKairos {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final Flow _mobileCommands;
    private final Flow demoCommandStream;
    private final Events mobileEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Module {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Set<KairosActivatable> kairosActivatable(Provider provider) {
                return SetsKt__SetsKt.emptySet();
            }
        }
    }

    public DemoModeMobileConnectionDataSourceKairosImpl(DemoModeController demoModeController) {
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand("network");
        this.demoCommandStream = flowDemoFlowForCommand;
        DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1 = new DemoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1();
        demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._mobileCommands = demoModeMobileConnectionDataSourceKairosImpl$special$$inlined$map$1;
        DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0 = new DemoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0();
        demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileEvents = buildEvents(demoModeMobileConnectionDataSourceKairosImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder, com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> Events buildEvents(Function1 function1) {
        return this.$$delegate_0.buildEvents(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <K, V> Incremental buildIncremental(Function1 function1) {
        return this.$$delegate_0.buildIncremental(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> State buildState(Function1 function1) {
        return this.$$delegate_0.buildState(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoModeMobileConnectionDataSourceKairos
    public Events getMobileEvents() {
        return this.mobileEvents;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
