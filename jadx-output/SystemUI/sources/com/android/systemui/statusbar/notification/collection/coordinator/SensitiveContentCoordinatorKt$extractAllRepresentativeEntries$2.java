package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ PipelineEntry $pipelineEntry;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2(PipelineEntry pipelineEntry, Continuation continuation) {
        super(2, continuation);
        this.$pipelineEntry = pipelineEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 = new SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2(this.$pipelineEntry, continuation);
        sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2.L$0 = obj;
        return sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r0.yieldAll(r8, r7) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        if (r0.yieldAll(r8, r7) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L2a
            if (r2 == r6) goto L25
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L17
            goto L25
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L1d:
            java.lang.Object r2 = r7.L$1
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L74
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9d
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.statusbar.notification.collection.PipelineEntry r8 = r7.$pipelineEntry
            boolean r2 = r8 instanceof com.android.systemui.statusbar.notification.collection.BundleEntry
            if (r2 == 0) goto L54
            com.android.systemui.statusbar.notification.collection.BundleEntry r8 = (com.android.systemui.statusbar.notification.collection.BundleEntry) r8
            java.util.List r8 = r8.getChildren()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlin.sequences.Sequence r8 = kotlin.collections.CollectionsKt___CollectionsKt.asSequence(r8)
            com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1 r2 = com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1.INSTANCE
            kotlin.sequences.Sequence r8 = kotlin.sequences.SequencesKt___SequencesKt.flatMap(r8, r2)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            r7.label = r6
            java.lang.Object r7 = r0.yieldAll(r8, r7)
            if (r7 != r1) goto L9d
            goto L9c
        L54:
            boolean r2 = r8 instanceof com.android.systemui.statusbar.notification.collection.ListEntry
            if (r2 == 0) goto La0
            com.android.systemui.statusbar.notification.collection.ListEntry r8 = (com.android.systemui.statusbar.notification.collection.ListEntry) r8
            com.android.systemui.statusbar.notification.collection.NotificationEntry r8 = r8.getRepresentativeEntry()
            if (r8 == 0) goto L74
            r7.L$0 = r0
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r2
            r2 = 0
            r7.I$0 = r2
            r7.label = r5
            java.lang.Object r8 = r0.yield(r8, r7)
            if (r8 != r1) goto L74
            goto L9c
        L74:
            com.android.systemui.statusbar.notification.collection.PipelineEntry r8 = r7.$pipelineEntry
            boolean r2 = r8 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r2 == 0) goto L9d
            com.android.systemui.statusbar.notification.collection.GroupEntry r8 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r8
            java.util.List r8 = r8.getChildren()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            kotlin.sequences.Sequence r8 = kotlin.collections.CollectionsKt___CollectionsKt.asSequence(r8)
            com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1 r2 = com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1.INSTANCE
            kotlin.sequences.Sequence r8 = kotlin.sequences.SequencesKt___SequencesKt.flatMap(r8, r2)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            r7.L$1 = r3
            r7.label = r4
            java.lang.Object r7 = r0.yieldAll(r8, r7)
            if (r7 != r1) goto L9d
        L9c:
            return r1
        L9d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La0:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
