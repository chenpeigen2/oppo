package com.android.systemui.deviceentry.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryInteractor$isDeviceEnteredDirectly$2$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceEntryInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$isDeviceEnteredDirectly$2$2$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((DeviceUnlockStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(deviceUnlockStatus.isUnlocked);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryInteractor$isDeviceEnteredDirectly$2$2(DeviceEntryInteractor deviceEntryInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryInteractor$isDeviceEnteredDirectly$2$2 deviceEntryInteractor$isDeviceEnteredDirectly$2$2 = new DeviceEntryInteractor$isDeviceEnteredDirectly$2$2(this.this$0, continuation);
        deviceEntryInteractor$isDeviceEnteredDirectly$2$2.L$0 = obj;
        return deviceEntryInteractor$isDeviceEnteredDirectly$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryInteractor$isDeviceEnteredDirectly$2$2) create((SceneKey) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SceneKey sceneKey = (SceneKey) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(sceneKey, Scenes.Gone)) {
                StateFlow deviceUnlockStatus = ((DeviceUnlockedInteractor) this.this$0.deviceUnlockedInteractor.get()).getDeviceUnlockStatus();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(sceneKey);
                this.label = 1;
                if (FlowKt.first(deviceUnlockStatus, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                z = false;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }
}
