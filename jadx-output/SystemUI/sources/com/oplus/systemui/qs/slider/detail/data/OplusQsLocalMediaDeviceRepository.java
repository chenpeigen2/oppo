package com.oplus.systemui.qs.slider.detail.data;

import com.android.settingslib.media.LocalMediaManager;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsLocalMediaDeviceRepository {
    private final MutableSharedFlow _mediaDeviceUpdateEvent;
    private final CoroutineScope backgroundScope;
    private final OplusQsLocalMediaDeviceRepository$callback$1 callback;
    private final StateFlow connectedMediaDevice;
    private LocalMediaManager localMediaManager;
    private final LocalMediaManagerFactory localMediaManagerFactory;
    private final SharedFlow mediaDeviceUpdateEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.detail.data.OplusQsLocalMediaDeviceRepository$updateMediaDevice$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusQsLocalMediaDeviceRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = OplusQsLocalMediaDeviceRepository.this._mediaDeviceUpdateEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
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

    public OplusQsLocalMediaDeviceRepository(LocalMediaManagerFactory localMediaManagerFactory, CoroutineScope coroutineScope) {
        this.localMediaManagerFactory = localMediaManagerFactory;
        this.backgroundScope = coroutineScope;
        OplusQsLocalMediaDeviceRepository$callback$1 oplusQsLocalMediaDeviceRepository$callback$1 = new OplusQsLocalMediaDeviceRepository$callback$1();
        oplusQsLocalMediaDeviceRepository$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = oplusQsLocalMediaDeviceRepository$callback$1;
        MutableSharedFlow MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 0, BufferOverflow.DROP_OLDEST);
        this._mediaDeviceUpdateEvent = MutableSharedFlow;
        SharedFlow sharedFlowAsSharedFlow = FlowKt.asSharedFlow(MutableSharedFlow);
        this.mediaDeviceUpdateEvent = sharedFlowAsSharedFlow;
        this.connectedMediaDevice = FlowKt.stateIn(FlowKt.mapLatest(sharedFlowAsSharedFlow, new OplusQsLocalMediaDeviceRepository$connectedMediaDevice$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getConnectedMediaDevice() {
        return this.connectedMediaDevice;
    }

    public final LocalMediaManager getLocalMediaManager() {
        return this.localMediaManager;
    }

    public final SharedFlow getMediaDeviceUpdateEvent() {
        return this.mediaDeviceUpdateEvent;
    }

    public final void setLocalMediaManager(LocalMediaManager localMediaManager) {
        this.localMediaManager = localMediaManager;
    }

    public final void startCollectMediaDevice() {
        if (this.localMediaManager != null) {
            return;
        }
        LocalMediaManager localMediaManagerCreate = this.localMediaManagerFactory.create("", null);
        this.localMediaManager = localMediaManagerCreate;
        localMediaManagerCreate.registerCallback(this.callback);
        updateMediaDevice();
    }

    public final void updateMediaDevice() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
