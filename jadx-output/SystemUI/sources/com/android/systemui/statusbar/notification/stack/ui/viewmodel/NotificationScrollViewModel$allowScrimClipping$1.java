package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationScrollViewModel$allowScrimClipping$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SceneInteractor $sceneInteractor;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationScrollViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationScrollViewModel$allowScrimClipping$1(SceneInteractor sceneInteractor, NotificationScrollViewModel notificationScrollViewModel, Continuation continuation) {
        super(2, continuation);
        this.$sceneInteractor = sceneInteractor;
        this.this$0 = notificationScrollViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationScrollViewModel$allowScrimClipping$1 notificationScrollViewModel$allowScrimClipping$1 = new NotificationScrollViewModel$allowScrimClipping$1(this.$sceneInteractor, this.this$0, continuation);
        notificationScrollViewModel$allowScrimClipping$1.L$0 = obj;
        return notificationScrollViewModel$allowScrimClipping$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationScrollViewModel$allowScrimClipping$1) create((ShadeMode) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (shadeMode instanceof ShadeMode.Dual) {
            StateFlow transitionStateFlow = this.$sceneInteractor.getTransitionStateFlow();
            NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$1 = new NotificationScrollViewModel$special$$inlined$map$1(1);
            notificationScrollViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStateFlow;
            VarHandle.storeStoreFence();
            return notificationScrollViewModel$special$$inlined$map$1;
        }
        if (shadeMode instanceof ShadeMode.Split) {
            return FlowKt.flowOf(Boxing.boxBoolean(true));
        }
        if (!(shadeMode instanceof ShadeMode.Single)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateFlow qsExpansion = this.this$0.shadeInteractor.getQsExpansion();
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$12 = new NotificationScrollViewModel$special$$inlined$map$1(2);
        notificationScrollViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = qsExpansion;
        VarHandle.storeStoreFence();
        return notificationScrollViewModel$special$$inlined$map$12;
    }
}
