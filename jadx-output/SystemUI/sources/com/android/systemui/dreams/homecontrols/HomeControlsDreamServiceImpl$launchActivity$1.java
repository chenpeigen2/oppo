package com.android.systemui.dreams.homecontrols;

import android.content.ComponentName;
import android.content.Intent;
import com.android.systemui.dreams.homecontrols.service.TaskFragmentComponent;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsComponentInfo;
import com.android.systemui.log.core.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class HomeControlsDreamServiceImpl$launchActivity$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ HomeControlsDreamServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeControlsDreamServiceImpl$launchActivity$1(HomeControlsDreamServiceImpl homeControlsDreamServiceImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = homeControlsDreamServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeControlsDreamServiceImpl$launchActivity$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeControlsDreamServiceImpl$launchActivity$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow componentInfo = this.this$0.dataSource.getComponentInfo();
            this.label = 1;
            obj = FlowKt.first(componentInfo, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        HomeControlsComponentInfo homeControlsComponentInfo = (HomeControlsComponentInfo) obj;
        ComponentName componentNameComponent1 = homeControlsComponentInfo.component1();
        boolean z = homeControlsComponentInfo.allowTrivialControlsOnLockscreen;
        Logger.d$default(this.this$0.logger, "Starting embedding " + componentNameComponent1, null, 2, null);
        Intent intent = new Intent();
        intent.setComponent(componentNameComponent1);
        intent.putExtra("android.service.controls.extra.LOCKSCREEN_ALLOW_TRIVIAL_CONTROLS", z);
        intent.putExtra("android.service.controls.extra.CONTROLS_SURFACE", 1);
        TaskFragmentComponent taskFragmentComponent = this.this$0.taskFragmentComponent;
        (taskFragmentComponent != null ? taskFragmentComponent : null).startActivityInTaskFragment(intent);
        return Unit.INSTANCE;
    }
}
