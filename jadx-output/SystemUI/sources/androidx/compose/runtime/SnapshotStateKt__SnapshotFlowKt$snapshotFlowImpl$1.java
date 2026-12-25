package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $block;
    final /* synthetic */ SnapshotFlowManager $externalManager;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1(SnapshotFlowManager snapshotFlowManager, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$externalManager = snapshotFlowManager;
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1(this.$externalManager, this.$block, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:25:0x006d, B:30:0x008a], limit reached: 40 */
    /* JADX WARN: Path cross not found for [B:30:0x008a, B:25:0x006d], limit reached: 40 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: all -> 0x0024, PHI: r1 r4 r5 r6
  0x007e: PHI (r1v5 java.lang.Object) = (r1v4 java.lang.Object), (r1v9 java.lang.Object) binds: [B:26:0x007b, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v5 kotlinx.coroutines.channels.Channel) = (r4v4 kotlinx.coroutines.channels.Channel), (r4v9 kotlinx.coroutines.channels.Channel) binds: [B:26:0x007b, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r5v7 ??) = (r5v12 ??), (r5v13 ??) binds: [B:26:0x007b, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r6v3 kotlinx.coroutines.flow.FlowCollector) = (r6v2 kotlinx.coroutines.flow.FlowCollector), (r6v7 kotlinx.coroutines.flow.FlowCollector) binds: [B:26:0x007b, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0024, blocks: (B:15:0x003b, B:28:0x007e, B:25:0x006d, B:30:0x008a, B:8:0x0020), top: B:40:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:15:0x003b, B:28:0x007e, B:25:0x006d, B:30:0x008a, B:8:0x0020), top: B:40:0x000a }] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.runtime.SnapshotFlowManager, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0088 -> B:25:0x006d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009b -> B:25:0x006d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L3f
            if (r1 == r5) goto L12
            if (r1 == r3) goto L2d
            if (r1 != r2) goto L27
        L12:
            java.lang.Object r1 = r8.L$3
            java.lang.Object r4 = r8.L$2
            kotlinx.coroutines.channels.Channel r4 = (kotlinx.coroutines.channels.Channel) r4
            java.lang.Object r5 = r8.L$1
            androidx.compose.runtime.SnapshotFlowManager r5 = (androidx.compose.runtime.SnapshotFlowManager) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L24
            goto L6d
        L24:
            r9 = move-exception
            goto La0
        L27:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L2d:
            java.lang.Object r1 = r8.L$3
            java.lang.Object r4 = r8.L$2
            kotlinx.coroutines.channels.Channel r4 = (kotlinx.coroutines.channels.Channel) r4
            java.lang.Object r5 = r8.L$1
            androidx.compose.runtime.SnapshotFlowManager r5 = (androidx.compose.runtime.SnapshotFlowManager) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L24
            goto L7e
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            r6 = r9
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            androidx.compose.runtime.SnapshotFlowManager r9 = r8.$externalManager
            if (r9 != 0) goto L50
            androidx.compose.runtime.SnapshotFlowManager r9 = new androidx.compose.runtime.SnapshotFlowManager
            r9.<init>()
        L50:
            r1 = 6
            kotlinx.coroutines.channels.Channel r4 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r5, r1, r4)
            kotlin.jvm.functions.Function0 r1 = r8.$block     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r1 = r9.runAndWatch$runtime(r4, r1)     // Catch: java.lang.Throwable -> L9d
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L9d
            r8.L$1 = r9     // Catch: java.lang.Throwable -> L9d
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L9d
            r8.L$3 = r1     // Catch: java.lang.Throwable -> L9d
            r8.label = r5     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r5 = r6.emit(r1, r8)     // Catch: java.lang.Throwable -> L9d
            if (r5 != r0) goto L6c
            goto L9a
        L6c:
            r5 = r9
        L6d:
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L24
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L24
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L24
            r8.L$3 = r1     // Catch: java.lang.Throwable -> L24
            r8.label = r3     // Catch: java.lang.Throwable -> L24
            java.lang.Object r9 = r4.receive(r8)     // Catch: java.lang.Throwable -> L24
            if (r9 != r0) goto L7e
            goto L9a
        L7e:
            kotlin.jvm.functions.Function0 r9 = r8.$block     // Catch: java.lang.Throwable -> L24
            java.lang.Object r9 = r5.runAndWatch$runtime(r4, r9)     // Catch: java.lang.Throwable -> L24
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L6d
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L24
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L24
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L24
            r8.L$3 = r9     // Catch: java.lang.Throwable -> L24
            r8.label = r2     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r6.emit(r9, r8)     // Catch: java.lang.Throwable -> L24
            if (r1 != r0) goto L9b
        L9a:
            return r0
        L9b:
            r1 = r9
            goto L6d
        L9d:
            r0 = move-exception
            r5 = r9
            r9 = r0
        La0:
            r5.reportSnapshotFlowCancellation$runtime(r4)
            androidx.compose.runtime.SnapshotFlowManager r8 = r8.$externalManager
            if (r8 != 0) goto Laa
            r5.dispose()
        Laa:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
