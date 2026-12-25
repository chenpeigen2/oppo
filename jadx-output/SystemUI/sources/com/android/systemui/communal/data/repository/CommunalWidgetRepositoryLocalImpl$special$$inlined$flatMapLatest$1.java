package com.android.systemui.communal.data.repository;

import com.android.systemui.common.data.repository.PackageChangeRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ PackageChangeRepository $packageChangeRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalWidgetRepositoryLocalImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1(Continuation continuation, PackageChangeRepository packageChangeRepository, CommunalWidgetRepositoryLocalImpl communalWidgetRepositoryLocalImpl) {
        super(3, continuation);
        this.$packageChangeRepository$inlined = packageChangeRepository;
        this.this$0 = communalWidgetRepositoryLocalImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1 = new CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$packageChangeRepository$inlined, this.this$0);
        communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[LOOP:0: B:20:0x0070->B:22:0x0076, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9 A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v7, types: [kotlinx.coroutines.flow.Flow] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r10.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r10.label
            r4 = 1
            if (r3 == 0) goto L1d
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lba
        L16:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r1
            java.util.List r11 = (java.util.List) r11
            r3 = r11
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r5 = r3 instanceof java.util.Collection
            if (r5 == 0) goto L34
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L34
            goto L61
        L34:
            java.util.Iterator r5 = r3.iterator()
        L38:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L61
            java.lang.Object r6 = r5.next()
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$CommunalWidgetEntry r6 = (com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry) r6
            android.appwidget.AppWidgetProviderInfo r6 = r6.getProviderInfo()
            if (r6 != 0) goto L38
            com.android.systemui.common.data.repository.PackageChangeRepository r3 = r10.$packageChangeRepository$inlined
            kotlinx.coroutines.flow.Flow r3 = r3.getPackageInstallSessionsForPrimaryUser()
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$communalWidgets$lambda$6$$inlined$map$1 r5 = new com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$communalWidgets$lambda$6$$inlined$map$1
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl r6 = r10.this$0
            r5.<init>()
            r5.$this_unsafeTransform$inlined = r3
            r5.$widgetEntries$inlined = r11
            r5.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            goto La5
        L61:
            java.util.ArrayList r11 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r3, r5)
            r11.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L70:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto La1
            java.lang.Object r5 = r3.next()
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$CommunalWidgetEntry r5 = (com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.CommunalWidgetEntry) r5
            com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl r6 = r10.this$0
            r6.getClass()
            com.android.systemui.communal.shared.model.CommunalWidgetContentModel$Available r6 = new com.android.systemui.communal.shared.model.CommunalWidgetContentModel$Available
            com.android.systemui.communal.data.db.CommunalWidgetItem r7 = r5.getItem()
            int r7 = r7.m5579getWidgetIdtEVnVg()
            android.appwidget.AppWidgetProviderInfo r8 = r5.getProviderInfo()
            r8.getClass()
            int r9 = r5.getRank()
            int r5 = r5.getSpanY()
            r6.<init>(r7, r8, r9, r5)
            r11.add(r6)
            goto L70
        La1:
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.flowOf(r11)
        La5:
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$1 = r11
            r10.label = r4
            java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r5, r10)
            if (r10 != r2) goto Lba
            return r2
        Lba:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
