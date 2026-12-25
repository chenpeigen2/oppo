package com.android.systemui.statusbar.notification.shelf.domain.interactor;

import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShelfInteractor {
    private final Lazy deviceEntryFaceAuthRepositoryLazy;
    private final KeyguardRepository keyguardRepository;
    private final LockscreenShadeTransitionController keyguardTransitionController;
    private final PowerInteractor powerInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.shelf.domain.interactor.NotificationShelfInteractor$isShelfStatic$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public NotificationShelfInteractor(KeyguardRepository keyguardRepository, Lazy lazy, PowerInteractor powerInteractor, ShadeModeInteractor shadeModeInteractor, LockscreenShadeTransitionController lockscreenShadeTransitionController) {
        this.keyguardRepository = keyguardRepository;
        this.deviceEntryFaceAuthRepositoryLazy = lazy;
        this.powerInteractor = powerInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.keyguardTransitionController = lockscreenShadeTransitionController;
    }

    private final DeviceEntryFaceAuthRepository getDeviceEntryFaceAuthRepository() {
        return (DeviceEntryFaceAuthRepository) this.deviceEntryFaceAuthRepositoryLazy.get();
    }

    public final void goToLockedShadeFromShelf() {
        this.powerInteractor.wakeUpIfDozing("SHADE_CLICK", 4);
        this.keyguardTransitionController.goToLockedShade(null, true);
    }

    public final Flow isAlignedToEnd() {
        StateFlow shadeMode = this.shadeModeInteractor.getShadeMode();
        NotificationShelfInteractor$special$$inlined$map$1 notificationShelfInteractor$special$$inlined$map$1 = new NotificationShelfInteractor$special$$inlined$map$1();
        notificationShelfInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        return notificationShelfInteractor$special$$inlined$map$1;
    }

    public final Flow isShelfStatic() {
        return FlowKt.combine(this.keyguardRepository.isKeyguardShowing(), getDeviceEntryFaceAuthRepository().isBypassEnabled(), new AnonymousClass1(3, null));
    }

    public final Flow isShowingOnKeyguard() {
        return this.keyguardRepository.isKeyguardShowing();
    }
}
