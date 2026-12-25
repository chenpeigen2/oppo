package com.oplus.systemui.qs.slider.detail.data;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.media.BluetoothMediaDevice;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusQsVolumeDetailTileController$collectEarAvailableState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusQsVolumeDetailTileController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.detail.data.OplusQsVolumeDetailTileController$collectEarAvailableState$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OplusQsVolumeDetailTileController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.slider.detail.data.OplusQsVolumeDetailTileController$collectEarAvailableState$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C08811 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ OplusQsVolumeDetailTileController this$0;

            public /* synthetic */ C08811(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CachedBluetoothDevice cachedDevice;
                switch (this.$r8$classId) {
                    case 0:
                        OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController = this.this$0;
                        LocalMediaManager localMediaManager = oplusQsVolumeDetailTileController.localMediaDeviceRepository.getLocalMediaManager();
                        MediaDevice currentConnectedDevice = localMediaManager != null ? localMediaManager.getCurrentConnectedDevice() : null;
                        BluetoothMediaDevice bluetoothMediaDevice = currentConnectedDevice instanceof BluetoothMediaDevice ? (BluetoothMediaDevice) currentConnectedDevice : null;
                        String address = (bluetoothMediaDevice == null || (cachedDevice = bluetoothMediaDevice.getCachedDevice()) == null) ? null : cachedDevice.getAddress();
                        EarphoneController.ActiveDevice activeDevice = oplusQsVolumeDetailTileController.earphoneController.getActiveDevice();
                        boolean zAreEqual = Intrinsics.areEqual(address, activeDevice != null ? activeDevice.getAddress() : null);
                        boolean z = !zAreEqual;
                        if (address != null) {
                            oplusQsVolumeDetailTileController.earphoneController.registerCallback(oplusQsVolumeDetailTileController.earCallback);
                        } else {
                            oplusQsVolumeDetailTileController.earphoneController.unregisterCallback(oplusQsVolumeDetailTileController.earCallback);
                        }
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("collectEarAvailableState: mediaDevice update address change = ", "OplusQsVolumeDetailTileController-->", "SystemUi--QuickSettings", z);
                        }
                        if (!zAreEqual) {
                            oplusQsVolumeDetailTileController.earphoneController.refreshActiveDevice();
                            oplusQsVolumeDetailTileController.earphoneController.refreshSupportType();
                            oplusQsVolumeDetailTileController.earphoneController.refreshWearState();
                            oplusQsVolumeDetailTileController.tileRepository.updateTiles();
                        }
                        break;
                    default:
                        int iIntValue = ((Number) obj).intValue();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            KeyguardService$$ExternalSyntheticOutline0.m(iIntValue, "collectEarAvailableState: earState = ", "OplusQsVolumeDetailTileController-->", "SystemUi--QuickSettings");
                        }
                        this.this$0.tileRepository.updateTiles();
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusQsVolumeDetailTileController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                SharedFlow mediaDeviceUpdateEvent = this.this$0.localMediaDeviceRepository.getMediaDeviceUpdateEvent();
                OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController = this.this$0;
                C08811 c08811 = new C08811(0);
                c08811.this$0 = oplusQsVolumeDetailTileController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (mediaDeviceUpdateEvent.collect(c08811, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.detail.data.OplusQsVolumeDetailTileController$collectEarAvailableState$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OplusQsVolumeDetailTileController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusQsVolumeDetailTileController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow earState = this.this$0.earphoneController.getEarState();
                OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController = this.this$0;
                AnonymousClass1.C08811 c08811 = new AnonymousClass1.C08811(i2);
                c08811.this$0 = oplusQsVolumeDetailTileController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (earState.collect(c08811, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQsVolumeDetailTileController$collectEarAvailableState$1(OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusQsVolumeDetailTileController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusQsVolumeDetailTileController$collectEarAvailableState$1 oplusQsVolumeDetailTileController$collectEarAvailableState$1 = new OplusQsVolumeDetailTileController$collectEarAvailableState$1(this.this$0, continuation);
        oplusQsVolumeDetailTileController$collectEarAvailableState$1.L$0 = obj;
        return oplusQsVolumeDetailTileController$collectEarAvailableState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusQsVolumeDetailTileController$collectEarAvailableState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
        return Unit.INSTANCE;
    }
}
