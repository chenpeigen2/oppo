package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$8;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaHierarchyManager$setUpListenersAndCallbacks$12 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaHierarchyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHierarchyManager$setUpListenersAndCallbacks$12(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaHierarchyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaHierarchyManager$setUpListenersAndCallbacks$12(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaHierarchyManager$setUpListenersAndCallbacks$12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow shadeExpansion = this.this$0.shadeInteractor.getShadeExpansion();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            MediaHierarchyManager$setUpListenersAndCallbacks$8.AnonymousClass1 anonymousClass1 = new MediaHierarchyManager$setUpListenersAndCallbacks$8.AnonymousClass1(3);
            anonymousClass1.this$0 = mediaHierarchyManager;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (shadeExpansion.collect(anonymousClass1, this) == coroutine_suspended) {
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
