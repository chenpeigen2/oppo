package com.android.systemui.qs.pipeline.domain.upgrade;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomTileAddedRepositoryUpgrader {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CustomTileAddedRepositoryUpgrader";
    private final CoroutineScope backgroundScope;
    private final CustomTileAddedRepository customTileAddedRepository;
    private final QSPipelineLogger qsPipelineLogger;
    private final List<CustomTileAddedUpgrade> sortedUpgrades;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $userFlow;
        int label;
        final /* synthetic */ CustomTileAddedRepositoryUpgrader this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader$start$1$1, reason: invalid class name and collision with other inner class name */
        public final /* synthetic */ class C03591 implements FlowCollector, FunctionAdapter {
            public /* synthetic */ CustomTileAddedRepositoryUpgrader $tmp0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objAccess$upgradeUser = CustomTileAddedRepositoryUpgrader.access$upgradeUser(this.$tmp0, ((Number) obj).intValue(), continuation);
                return objAccess$upgradeUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$upgradeUser : Unit.INSTANCE;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.$tmp0, CustomTileAddedRepositoryUpgrader.class, "upgradeUser", "upgradeUser(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader, Continuation continuation) {
            super(2, continuation);
            this.$userFlow = flow;
            this.this$0 = customTileAddedRepositoryUpgrader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$userFlow, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$userFlow;
                CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader = this.this$0;
                C03591 c03591 = new C03591();
                c03591.$tmp0 = customTileAddedRepositoryUpgrader;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c03591, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public CustomTileAddedRepositoryUpgrader(CustomTileAddedRepository customTileAddedRepository, Set<CustomTileAddedUpgrade> set, CoroutineScope coroutineScope, QSPipelineLogger qSPipelineLogger) {
        this.customTileAddedRepository = customTileAddedRepository;
        this.backgroundScope = coroutineScope;
        this.qsPipelineLogger = qSPipelineLogger;
        List<CustomTileAddedUpgrade> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(set, new CustomTileAddedRepositoryUpgrader$special$$inlined$sortedBy$1());
        this.sortedUpgrades = listSortedWith;
        if (!listSortedWith.isEmpty()) {
            List<CustomTileAddedUpgrade> list = listSortedWith;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((CustomTileAddedUpgrade) it.next()).getVersion()));
            }
            if (!arrayList.equals(CollectionsKt___CollectionsKt.toList(new IntRange(2, ((CustomTileAddedUpgrade) CollectionsKt___CollectionsKt.last((List) this.sortedUpgrades)).getVersion(), 1)))) {
                Path$$ExternalSyntheticBUOutline0.m((Object) FileProvider$$ExternalSyntheticOutline0.m("Upgrade versions must all be different and sequential 2..N. Found: ", CollectionsKt___CollectionsKt.joinToString$default(this.sortedUpgrades, ",", null, null, new CustomTileAddedRepositoryUpgrader$$ExternalSyntheticLambda0(), 30)));
                throw null;
            }
        }
        this.qsPipelineLogger.logCustomTileAddedRepositoryUpgradeList(this.sortedUpgrades);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a0 -> B:34:0x00a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$upgradeUser(com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader.access$upgradeUser(com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void start(Flow flow) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(flow, this, null), 3);
    }
}
