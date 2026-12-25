package com.android.systemui.media.controls.ui.controller;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaHierarchyManager$setUpListenersAndCallbacks$14 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaHierarchyManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$14$4, reason: invalid class name */
    /* loaded from: classes.dex */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function4 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$14$5, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaHierarchyManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mediaHierarchyManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = (Triple) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) triple.component3()).booleanValue();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            mediaHierarchyManager.isCommunalShowing = zBooleanValue;
            boolean z = false;
            mediaHierarchyManager.onCommunalDreamingAndShadeExpanding = zBooleanValue && zBooleanValue2 && zBooleanValue3;
            if (zBooleanValue && !zBooleanValue2) {
                z = true;
            }
            mediaHierarchyManager.onCommunalNotDreaming = z;
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, true, 2);
            this.this$0.updateUserVisibility();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHierarchyManager$setUpListenersAndCallbacks$14(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaHierarchyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaHierarchyManager$setUpListenersAndCallbacks$14(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaHierarchyManager$setUpListenersAndCallbacks$14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowIsUmoOnCommunal = this.this$0.communalTransitionViewModel.isUmoOnCommunal();
            StateFlow stateFlowIsDreaming = this.this$0.keyguardInteractor.isDreaming();
            StateFlow shadeExpansion = this.this$0.shadeInteractor.getShadeExpansion();
            MediaHierarchyManager$setUpListenersAndCallbacks$14$$ExternalSyntheticLambda0 mediaHierarchyManager$setUpListenersAndCallbacks$14$$ExternalSyntheticLambda0 = new MediaHierarchyManager$setUpListenersAndCallbacks$14$$ExternalSyntheticLambda0();
            Flow flowConflate = FlowKt.conflate(shadeExpansion);
            MediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1 mediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1 = new MediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1();
            mediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
            mediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1.$callee$inlined = mediaHierarchyManager$setUpListenersAndCallbacks$14$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            Flow flowCombine = FlowKt.combine(flowIsUmoOnCommunal, stateFlowIsDreaming, FlowKt.distinctUntilChanged(mediaHierarchyManager$setUpListenersAndCallbacks$14$invokeSuspend$$inlined$mapDirect$1), AnonymousClass4.INSTANCE);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowCombine, anonymousClass5, this) == coroutine_suspended) {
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
