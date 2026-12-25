package com.android.systemui.accessibility.data.repository;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AccessibilityQsShortcutsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = accessibilityQsShortcutsRepositoryImpl;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2 accessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2 = new AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2(this.this$0, this.$context, continuation);
        accessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2.L$0 = obj;
        return accessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsyncTraced$default;
        Deferred deferred;
        Set set;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsyncTraced$default2 = CoroutineTracingKt.asyncTraced$default(coroutineScope, null, this.this$0.backgroundDispatcher, new AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2$a11yServiceTileServices$1(this.this$0, null), 5);
            deferredAsyncTraced$default = CoroutineTracingKt.asyncTraced$default(coroutineScope, null, this.this$0.backgroundDispatcher, new AccessibilityQsShortcutsRepositoryImpl$getAccessibilityTileServices$2$a11yShortcutInfoTileServices$1(this.this$0, this.$context, null), 5);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsyncTraced$default2);
            this.L$2 = deferredAsyncTraced$default;
            this.label = 1;
            Object objAwait = deferredAsyncTraced$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsyncTraced$default2;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = (Set) this.L$3;
            ResultKt.throwOnFailure(obj);
            return SetsKt___SetsKt.plus(set, (Iterable) obj);
        }
        deferredAsyncTraced$default = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        Set set2 = (Set) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsyncTraced$default);
        this.L$3 = set2;
        this.label = 2;
        Object objAwait2 = deferredAsyncTraced$default.await(this);
        if (objAwait2 != coroutine_suspended) {
            set = set2;
            obj = objAwait2;
            return SetsKt___SetsKt.plus(set, (Iterable) obj);
        }
        return coroutine_suspended;
    }
}
