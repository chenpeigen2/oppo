package com.android.app.displaylib;

import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DisplayDecorationListener $listener;
    final /* synthetic */ Set<Integer> $newDisplaysWithDecorations;
    final /* synthetic */ Set<Integer> $removedDisplays;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1(Set set, Set set2, DisplayDecorationListener displayDecorationListener, Continuation continuation) {
        super(2, continuation);
        this.$newDisplaysWithDecorations = set;
        this.$removedDisplays = set2;
        this.$listener = displayDecorationListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1(this.$newDisplaysWithDecorations, this.$removedDisplays, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Set<Integer> set = this.$newDisplaysWithDecorations;
        DisplayDecorationListener displayDecorationListener = this.$listener;
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            displayDecorationListener.onDisplayAddSystemDecorations(((Number) it.next()).intValue());
        }
        Set<Integer> set2 = this.$removedDisplays;
        DisplayDecorationListener displayDecorationListener2 = this.$listener;
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            displayDecorationListener2.onDisplayRemoveSystemDecorations(((Number) it2.next()).intValue());
        }
        return Unit.INSTANCE;
    }
}
