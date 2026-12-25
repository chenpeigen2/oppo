package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TileListenerKt$TileListener$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $listeningEnabled;
    final /* synthetic */ List<TileViewModel> $tiles;
    Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ List $tiles;
        public /* synthetic */ Object $token;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            List<TileViewModel> list = this.$tiles;
            Object obj2 = this.$token;
            for (TileViewModel tileViewModel : list) {
                if (zBooleanValue) {
                    tileViewModel.startListening(obj2);
                } else {
                    tileViewModel.stopListening(obj2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileListenerKt$TileListener$1$1(List list, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$tiles = list;
        this.$listeningEnabled = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileListenerKt$TileListener$1$1(this.$tiles, this.$listeningEnabled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileListenerKt$TileListener$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[LOOP:0: B:18:0x0054->B:20:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[LOOP:1: B:26:0x0073->B:28:0x0079, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L11
            goto L4c
        L11:
            r7 = move-exception
            goto L6b
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = new java.lang.Object
            r7.<init>()
            kotlin.jvm.functions.Function0 r1 = r6.$listeningEnabled     // Catch: java.lang.Throwable -> L67
            com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$$ExternalSyntheticLambda0 r3 = new com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L67
            r3.<init>()     // Catch: java.lang.Throwable -> L67
            r3.f$0 = r1     // Catch: java.lang.Throwable -> L67
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.flow.Flow r1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r3)     // Catch: java.lang.Throwable -> L67
            com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2 r3 = new com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1$2     // Catch: java.lang.Throwable -> L67
            java.util.List<com.android.systemui.qs.panels.ui.viewmodel.TileViewModel> r4 = r6.$tiles     // Catch: java.lang.Throwable -> L67
            r3.<init>()     // Catch: java.lang.Throwable -> L67
            r3.$tiles = r4     // Catch: java.lang.Throwable -> L67
            r3.$token = r7     // Catch: java.lang.Throwable -> L67
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L67
            r6.L$0 = r7     // Catch: java.lang.Throwable -> L67
            r6.label = r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r1 = r1.collect(r3, r6)     // Catch: java.lang.Throwable -> L67
            if (r1 != r0) goto L4b
            return r0
        L4b:
            r0 = r7
        L4c:
            java.util.List<com.android.systemui.qs.panels.ui.viewmodel.TileViewModel> r6 = r6.$tiles
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L54:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L64
            java.lang.Object r7 = r6.next()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r7 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r7
            r7.stopListening(r0)
            goto L54
        L64:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L67:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L6b:
            java.util.List<com.android.systemui.qs.panels.ui.viewmodel.TileViewModel> r6 = r6.$tiles
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L73:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L83
            java.lang.Object r1 = r6.next()
            com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r1 = (com.android.systemui.qs.panels.ui.viewmodel.TileViewModel) r1
            r1.stopListening(r0)
            goto L73
        L83:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.TileListenerKt$TileListener$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
