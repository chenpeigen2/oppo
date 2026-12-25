package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaHierarchyManager$setUpListenersAndCallbacks$8 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaHierarchyManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$8$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaHierarchyManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager = this.this$0;
                    mediaHierarchyManager.skipQqsOnExpansion = zBooleanValue;
                    MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
                    break;
                case 1:
                    boolean z = ((KeyguardState) obj) == KeyguardState.LOCKSCREEN;
                    MediaHierarchyManager mediaHierarchyManager2 = this.this$0;
                    if (mediaHierarchyManager2.isOnLockscreen != z) {
                        mediaHierarchyManager2.isOnLockscreen = z;
                        mediaHierarchyManager2.updateUserVisibility();
                    }
                    break;
                case 2:
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager3 = this.this$0;
                    mediaHierarchyManager3.isPrimaryBouncerShowing = zBooleanValue2;
                    mediaHierarchyManager3.updateUserVisibility();
                    break;
                case 3:
                    float fFloatValue = ((Number) obj).floatValue();
                    if (fFloatValue >= 1.0f || fFloatValue <= 0.0f) {
                        this.this$0.setTransitionToFullShadeAmount(fFloatValue);
                    }
                    break;
                case 4:
                    MediaHierarchyManager mediaHierarchyManager4 = this.this$0;
                    mediaHierarchyManager4.inSplitShade = ((ShadeMode) obj) instanceof ShadeMode.Split;
                    mediaHierarchyManager4.updateConfiguration$5();
                    mediaHierarchyManager4.updateDesiredLocation(true, true);
                    break;
                default:
                    boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                    MediaHierarchyManager mediaHierarchyManager5 = this.this$0;
                    mediaHierarchyManager5.isAnyShadeFullyExpanded = zBooleanValue3;
                    mediaHierarchyManager5.updateUserVisibility();
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaHierarchyManager$setUpListenersAndCallbacks$8(MediaHierarchyManager mediaHierarchyManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaHierarchyManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaHierarchyManager$setUpListenersAndCallbacks$8(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaHierarchyManager$setUpListenersAndCallbacks$8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowIsQsBypassingShade = this.this$0.shadeInteractor.isQsBypassingShade();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = mediaHierarchyManager;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowIsQsBypassingShade.collect(anonymousClass1, this) == coroutine_suspended) {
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
