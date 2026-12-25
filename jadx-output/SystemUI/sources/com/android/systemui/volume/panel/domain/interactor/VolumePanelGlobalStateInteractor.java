package com.android.systemui.volume.panel.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.volume.panel.data.repository.VolumePanelGlobalStateRepository;
import com.android.systemui.volume.panel.shared.model.VolumePanelGlobalState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VolumePanelGlobalStateInteractor {
    private final ActivityStarter activityStarter;
    private final CoroutineScope coroutineScope;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final StateFlow globalState;
    private final VolumePanelGlobalStateRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumePanelGlobalStateInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                VolumePanelGlobalStateInteractor.this.setVisible(false);
            }
            return Unit.INSTANCE;
        }
    }

    public VolumePanelGlobalStateInteractor(CoroutineScope coroutineScope, DeviceEntryInteractor deviceEntryInteractor, VolumePanelGlobalStateRepository volumePanelGlobalStateRepository, ActivityStarter activityStarter) {
        this.coroutineScope = coroutineScope;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.repository = volumePanelGlobalStateRepository;
        this.activityStarter = activityStarter;
        this.globalState = FlowKt.stateIn(FlowKt.mapLatest(volumePanelGlobalStateRepository.getGlobalState(), new VolumePanelGlobalStateInteractor$globalState$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), new VolumePanelGlobalState(false));
        FlowKt.launchIn(FlowKt.onEach(deviceEntryInteractor.isDeviceEntered(), new AnonymousClass1(null)), coroutineScope);
    }

    public static final Object access$awaitKeyguard(VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, Continuation continuation) {
        volumePanelGlobalStateInteractor.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ActivityStarter activityStarter = volumePanelGlobalStateInteractor.activityStarter;
        VolumePanelGlobalStateInteractor$awaitKeyguard$2$1 volumePanelGlobalStateInteractor$awaitKeyguard$2$1 = new VolumePanelGlobalStateInteractor$awaitKeyguard$2$1();
        volumePanelGlobalStateInteractor$awaitKeyguard$2$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(volumePanelGlobalStateInteractor$awaitKeyguard$2$1, VolumePanelGlobalStateInteractor$awaitKeyguard$2$2.INSTANCE, true);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final StateFlow getGlobalState() {
        return this.globalState;
    }

    public final void setVisible(boolean z) {
        if (!z || ((Boolean) this.deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue()) {
            VolumePanelGlobalStateRepository volumePanelGlobalStateRepository = this.repository;
            VolumePanelGlobalStateInteractor$$ExternalSyntheticLambda0 volumePanelGlobalStateInteractor$$ExternalSyntheticLambda0 = new VolumePanelGlobalStateInteractor$$ExternalSyntheticLambda0();
            volumePanelGlobalStateInteractor$$ExternalSyntheticLambda0.f$0 = z;
            VarHandle.storeStoreFence();
            volumePanelGlobalStateRepository.updateVolumePanelState(volumePanelGlobalStateInteractor$$ExternalSyntheticLambda0);
        }
    }
}
