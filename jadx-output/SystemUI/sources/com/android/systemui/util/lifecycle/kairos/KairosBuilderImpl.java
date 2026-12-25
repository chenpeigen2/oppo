package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalLoop;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateLoop;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class KairosBuilderImpl implements KairosBuilder {
    private List<KairosActivatable> _builds = new ArrayList();
    private List<KairosActivatable> _startables = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.lifecycle.kairos.KairosBuilderImpl$onActivated$1, reason: invalid class name */
    public final class AnonymousClass1 implements KairosActivatable {
        public /* synthetic */ Function1 $block;

        @Override // com.android.systemui.KairosActivatable
        public final void activate(BuildScope buildScope) {
            this.$block.invoke(buildScope);
        }
    }

    public static Unit $r8$lambda$UB_69JGdSy4DMRyYHvDtDRP9Muk(KairosBuilderImpl kairosBuilderImpl, BuildScope buildScope) {
        Iterator<T> it = kairosBuilderImpl.getStartables().iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        kairosBuilderImpl._startables = null;
        return Unit.INSTANCE;
    }

    private final List<KairosActivatable> getBuilds() {
        List<KairosActivatable> list = this._builds;
        if (list != null) {
            return list;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Kairos network has already been initialized");
        return null;
    }

    private final List<KairosActivatable> getStartables() {
        List<KairosActivatable> list = this._startables;
        if (list != null) {
            return list;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Kairos network has already been initialized");
        return null;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder, com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        Iterator<T> it = getBuilds().iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        this._builds = null;
        KairosBuilderImpl$$ExternalSyntheticLambda0 kairosBuilderImpl$$ExternalSyntheticLambda0 = new KairosBuilderImpl$$ExternalSyntheticLambda0();
        kairosBuilderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        buildScope.deferredBuildScopeAction(kairosBuilderImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> Events buildEvents(Function1 function1) {
        EventsLoop eventsLoop = new EventsLoop();
        List<KairosActivatable> builds = getBuilds();
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(1);
        kairosBuilderImpl$buildState$1$1.$this_apply = eventsLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        builds.add(kairosBuilderImpl$buildState$1$1);
        return eventsLoop;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <K, V> Incremental buildIncremental(Function1 function1) {
        IncrementalLoop incrementalLoop = new IncrementalLoop(null);
        List<KairosActivatable> builds = getBuilds();
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(2);
        kairosBuilderImpl$buildState$1$1.$this_apply = incrementalLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        builds.add(kairosBuilderImpl$buildState$1$1);
        return incrementalLoop;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> State buildState(Function1 function1) {
        StateLoop stateLoop = new StateLoop();
        List<KairosActivatable> builds = getBuilds();
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(0);
        kairosBuilderImpl$buildState$1$1.$this_apply = stateLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        builds.add(kairosBuilderImpl$buildState$1$1);
        return stateLoop;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        List<KairosActivatable> startables = getStartables();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$block = function1;
        VarHandle.storeStoreFence();
        startables.add(anonymousClass1);
    }
}
