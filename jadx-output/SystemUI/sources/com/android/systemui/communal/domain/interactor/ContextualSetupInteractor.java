package com.android.systemui.communal.domain.interactor;

import android.util.IndentingPrintWriter;
import com.android.systemui.communal.data.repository.ContextualSetupRepository;
import com.android.systemui.communal.domain.definition.ContextualSetupDefinition;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.kotlin.FlowDumper;
import com.android.systemui.util.kotlin.SimpleFlowDumper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualSetupInteractor implements FlowDumper {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ContextualSetupInteractor";
    public final /* synthetic */ SimpleFlowDumper $$delegate_0 = new SimpleFlowDumper();
    private final Set<ContextualSetupDefinition> definitions;
    private final DumpManager dumpManager;
    private final Flow launchRequest;
    private final ContextualSetupRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ContextualSetupInteractor(ContextualSetupRepository contextualSetupRepository, Set<ContextualSetupDefinition> set, DumpManager dumpManager) {
        Flow flowDumpWhileCollecting;
        this.repository = contextualSetupRepository;
        this.definitions = set;
        this.dumpManager = dumpManager;
        if (set.isEmpty()) {
            flowDumpWhileCollecting = FlowKt.emptyFlow();
        } else {
            Set<ContextualSetupDefinition> set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            for (ContextualSetupDefinition contextualSetupDefinition : set2) {
                arrayList.add(FlowKt.combine(this.repository.setupState(contextualSetupDefinition.getId()), contextualSetupDefinition.isReady(), new ContextualSetupInteractor$launchRequest$1$1(contextualSetupDefinition, null)));
            }
            Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
            ContextualSetupInteractor$special$$inlined$combine$1 contextualSetupInteractor$special$$inlined$combine$1 = new ContextualSetupInteractor$special$$inlined$combine$1();
            contextualSetupInteractor$special$$inlined$combine$1.$flowArray$inlined = flowArr;
            VarHandle.storeStoreFence();
            flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(contextualSetupInteractor$special$$inlined$combine$1)), "launchRequest");
        }
        this.launchRequest = flowDumpWhileCollecting;
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ContextualSetupInteractor state:");
        dumpFlows(new IndentingPrintWriter(printWriter, "  "));
        printWriter.println();
        printWriter.println("Registered definitions (" + this.definitions.size() + "):");
        for (ContextualSetupDefinition contextualSetupDefinition : this.definitions) {
            printWriter.println("--------------------------------");
            contextualSetupDefinition.dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    public final Flow getLaunchRequest() {
        return this.launchRequest;
    }
}
