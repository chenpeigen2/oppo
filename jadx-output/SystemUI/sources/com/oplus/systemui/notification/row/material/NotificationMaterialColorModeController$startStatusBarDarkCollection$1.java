package com.oplus.systemui.notification.row.material;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.DarkIconDispatcherImpl;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class NotificationMaterialColorModeController$startStatusBarDarkCollection$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationMaterialColorModeController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ NotificationMaterialColorModeController this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            NotificationMaterialColorModeController notificationMaterialColorModeController = this.this$0;
            if (((Boolean) notificationMaterialColorModeController.getStatusBarDark().getValue()).booleanValue() != zBooleanValue) {
                notificationMaterialColorModeController._statusBarDark.setValue(Boxing.boxBoolean(zBooleanValue));
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("statusBarDark=", "MaterialColorController-->", "SystemUi--Notification", zBooleanValue);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationMaterialColorModeController$startStatusBarDarkCollection$1(NotificationMaterialColorModeController notificationMaterialColorModeController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationMaterialColorModeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationMaterialColorModeController$startStatusBarDarkCollection$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationMaterialColorModeController$startStatusBarDarkCollection$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(((DarkIconDispatcherImpl) ((SysuiDarkIconDispatcher) this.this$0.sysuiDarkIconDispatcher.get())).mDarkChangeFlow);
            NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 = new NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1(1);
            notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowAsStateFlow;
            VarHandle.storeStoreFence();
            NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$12 = new NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1(0);
            notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$12.$this_unsafeTransform$inlined = notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$12);
            NotificationMaterialColorModeController notificationMaterialColorModeController = this.this$0;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = notificationMaterialColorModeController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass3, this) == coroutine_suspended) {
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
