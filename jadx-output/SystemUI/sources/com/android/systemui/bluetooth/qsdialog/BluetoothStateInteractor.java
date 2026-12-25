package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothStateInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BtStateInteractor";
    private final CoroutineDispatcher backgroundDispatcher;
    private final StateFlow bluetoothStateUpdate;
    private final CoroutineScope coroutineScope;
    private final LocalBluetoothManager localBluetoothManager;
    private final BluetoothTileDialogLogger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor$isBluetoothEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothStateInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalBluetoothAdapter bluetoothAdapter;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LocalBluetoothManager localBluetoothManager = BluetoothStateInteractor.this.localBluetoothManager;
            boolean z = false;
            if (localBluetoothManager != null && (bluetoothAdapter = localBluetoothManager.getBluetoothAdapter()) != null && bluetoothAdapter.mAdapter.isEnabled()) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor$setBluetoothEnabled$2, reason: invalid class name and case insensitive filesystem */
    final class C12412 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12412(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothStateInteractor.this.new C12412(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12412) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalBluetoothManager localBluetoothManager;
            LocalBluetoothAdapter bluetoothAdapter;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothStateInteractor bluetoothStateInteractor = BluetoothStateInteractor.this;
                this.label = 1;
                obj = bluetoothStateInteractor.isBluetoothEnabled(this);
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
            if (((Boolean) obj).booleanValue() != this.$value && (localBluetoothManager = BluetoothStateInteractor.this.localBluetoothManager) != null && (bluetoothAdapter = localBluetoothManager.getBluetoothAdapter()) != null) {
                boolean z = this.$value;
                BluetoothStateInteractor bluetoothStateInteractor2 = BluetoothStateInteractor.this;
                BluetoothAdapter bluetoothAdapter2 = bluetoothAdapter.mAdapter;
                if (z) {
                    bluetoothAdapter2.enable();
                } else {
                    bluetoothAdapter2.disable();
                }
                bluetoothStateInteractor2.logger.logBluetoothState(BluetoothStateStage.BLUETOOTH_STATE_VALUE_SET, String.valueOf(z));
            }
            return Unit.INSTANCE;
        }
    }

    public BluetoothStateInteractor(LocalBluetoothManager localBluetoothManager, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.localBluetoothManager = localBluetoothManager;
        this.logger = bluetoothTileDialogLogger;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.bluetoothStateUpdate = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothStateInteractor$bluetoothStateUpdate$1(this, null)), new BluetoothStateInteractor$bluetoothStateUpdate$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 1), Boolean.FALSE);
    }

    public final StateFlow getBluetoothStateUpdate$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.bluetoothStateUpdate;
    }

    public final Object isBluetoothEnabled(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }

    public final Object setBluetoothEnabled(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12412(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
