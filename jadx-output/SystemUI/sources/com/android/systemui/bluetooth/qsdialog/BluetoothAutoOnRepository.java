package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothEventManager;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothAutoOnRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "BluetoothAutoOnRepository";
    private final CoroutineDispatcher backgroundDispatcher;
    private final BluetoothAdapter bluetoothAdapter;
    private final CoroutineScope coroutineScope;
    private final Flow isAutoOn;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$isAutoOnSupported$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothAutoOnRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean zIsAutoOnSupported = false;
            try {
                BluetoothAdapter bluetoothAdapter = BluetoothAutoOnRepository.this.bluetoothAdapter;
                if (bluetoothAdapter != null) {
                    zIsAutoOnSupported = bluetoothAdapter.isAutoOnSupported();
                }
            } catch (Exception e) {
                Log.e(BluetoothAutoOnRepository.TAG, "Error calling isAutoOnSupported", e);
            } catch (NoSuchMethodError e2) {
                Log.e(BluetoothAutoOnRepository.TAG, "Non-existed api isAutoOnSupported", e2);
            }
            return Boxing.boxBoolean(zIsAutoOnSupported);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository$setAutoOn$2, reason: invalid class name and case insensitive filesystem */
    final class C12392 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12392(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BluetoothAutoOnRepository.this.new C12392(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12392) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                BluetoothAdapter bluetoothAdapter = BluetoothAutoOnRepository.this.bluetoothAdapter;
                if (bluetoothAdapter == null) {
                    return null;
                }
                bluetoothAdapter.setAutoOnEnabled(this.$value);
                return Unit.INSTANCE;
            } catch (Exception e) {
                return Boxing.boxInt(Log.e(BluetoothAutoOnRepository.TAG, "Error calling setAutoOnEnabled", e));
            } catch (NoSuchMethodError e2) {
                return Boxing.boxInt(Log.e(BluetoothAutoOnRepository.TAG, "Non-existed api setAutoOn", e2));
            }
        }
    }

    public BluetoothAutoOnRepository(LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        BluetoothEventManager eventManager;
        Flow flowStateIn;
        this.bluetoothAdapter = bluetoothAdapter;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.isAutoOn = (localBluetoothManager == null || (eventManager = localBluetoothManager.getEventManager()) == null || (flowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new BluetoothAutoOnRepository$isAutoOn$1$1(eventManager, null)), new BluetoothAutoOnRepository$isAutoOn$1$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 1), Boolean.FALSE)) == null) ? FlowKt.flowOf(Boolean.FALSE) : flowStateIn;
    }

    public final Flow isAutoOn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.isAutoOn;
    }

    public final Object isAutoOnSupported(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }

    public final Object setAutoOn(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12392(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
