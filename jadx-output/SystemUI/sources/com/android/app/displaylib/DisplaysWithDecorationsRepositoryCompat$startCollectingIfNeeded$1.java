package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<Set<Integer>> $oldDisplays;
    int label;
    final /* synthetic */ DisplaysWithDecorationsRepositoryCompat this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Ref$ObjectRef $oldDisplays;
        public /* synthetic */ DisplaysWithDecorationsRepositoryCompat this$0;

        /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.Set] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00dc -> B:20:0x00df). Please report as a decompilation issue!!! */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.util.Set r17, kotlin.coroutines.Continuation r18) {
            /*
                Method dump skipped, instructions count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1.AnonymousClass1.emit(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1(DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displaysWithDecorationsRepositoryCompat;
        this.$oldDisplays = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1(this.this$0, this.$oldDisplays, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow displayIdsWithSystemDecorations = this.this$0.displayRepository.getDisplayIdsWithSystemDecorations();
            Ref$ObjectRef<Set<Integer>> ref$ObjectRef = this.$oldDisplays;
            DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$oldDisplays = ref$ObjectRef;
            anonymousClass1.this$0 = displaysWithDecorationsRepositoryCompat;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (displayIdsWithSystemDecorations.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
