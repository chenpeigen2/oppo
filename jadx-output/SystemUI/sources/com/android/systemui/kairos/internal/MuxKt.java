package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MuxKt {
    public static final <W, K, V, R> EventsImpl MuxLifecycle(MuxActivator muxActivator) {
        return new MuxLifecycle(new MuxLifecycleState.Inactive(muxActivator));
    }

    public static final <W, K, V, R> void initializeDepth(MuxNode muxNode) {
        MutableMapK switchedIn = muxNode.getSwitchedIn();
        MuxKt$$ExternalSyntheticLambda1 muxKt$$ExternalSyntheticLambda1 = new MuxKt$$ExternalSyntheticLambda1();
        muxKt$$ExternalSyntheticLambda1.f$0 = muxNode;
        VarHandle.storeStoreFence();
        switchedIn.forEach(muxKt$$ExternalSyntheticLambda1);
    }

    public static final <W, K, V, R> void initializeUpstream(MuxNode muxNode, EvalScope evalScope, Function1 function1, MutableMapK.Factory factory) {
        FastIterable fastIterable = (FastIterable) function1.invoke(evalScope);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        MuxKt$$ExternalSyntheticLambda0 muxKt$$ExternalSyntheticLambda0 = new MuxKt$$ExternalSyntheticLambda0();
        muxKt$$ExternalSyntheticLambda0.f$0 = muxNode;
        muxKt$$ExternalSyntheticLambda0.f$1 = listCreateListBuilder;
        muxKt$$ExternalSyntheticLambda0.f$2 = evalScope;
        VarHandle.storeStoreFence();
        fastIterable.forEach(muxKt$$ExternalSyntheticLambda0);
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        muxNode.setSwitchedIn(factory.create(Integer.valueOf(listBuild.size())));
        muxNode.setUpstreamData(factory.create(Integer.valueOf(listBuild.size())));
        int size = listBuild.size();
        for (int i = 0; i < size; i++) {
            Triple triple = (Triple) listBuild.get(i);
            if (triple != null) {
                Object objComponent1 = triple.component1();
                MuxNode.BranchNode branchNode = (MuxNode.BranchNode) triple.component2();
                PullNode pullNode = (PullNode) triple.component3();
                muxNode.getSwitchedIn().set(objComponent1, branchNode);
                if (pullNode != null) {
                    muxNode.getUpstreamData().set(objComponent1, pullNode);
                }
            }
        }
    }
}
