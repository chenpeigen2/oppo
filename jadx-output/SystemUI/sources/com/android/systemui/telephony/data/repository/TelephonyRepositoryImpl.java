package com.android.systemui.telephony.data.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telecom.TelecomManager;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TelephonyRepositoryImpl implements TelephonyRepository {
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow callState = FlowConflatedKt.conflatedCallbackFlow(new TelephonyRepositoryImpl$callState$1(this, null));
    public final boolean hasTelephonyRadio;

    @SuppressLint({"MissingPermission"})
    private final StateFlow isInCall;
    private final TelephonyListenerManager manager;
    private final TelecomManager telecomManager;

    public TelephonyRepositoryImpl(CoroutineScope coroutineScope, Context context, CoroutineDispatcher coroutineDispatcher, TelephonyListenerManager telephonyListenerManager, TelecomManager telecomManager) {
        Flow flowFlowOf;
        this.applicationScope = coroutineScope;
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.manager = telephonyListenerManager;
        this.telecomManager = telecomManager;
        if (telecomManager == null) {
            flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        } else {
            Flow callState = getCallState();
            TelephonyRepositoryImpl$special$$inlined$map$1 telephonyRepositoryImpl$special$$inlined$map$1 = new TelephonyRepositoryImpl$special$$inlined$map$1();
            telephonyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = callState;
            telephonyRepositoryImpl$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = telephonyRepositoryImpl$special$$inlined$map$1;
        }
        this.isInCall = FlowKt.stateIn(flowFlowOf, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        this.hasTelephonyRadio = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    public static /* synthetic */ void getCallState$annotations() {
    }

    @Override // com.android.systemui.telephony.data.repository.TelephonyRepository
    public Flow getCallState() {
        return this.callState;
    }

    @Override // com.android.systemui.telephony.data.repository.TelephonyRepository
    public boolean getHasTelephonyRadio() {
        return this.hasTelephonyRadio;
    }

    @Override // com.android.systemui.telephony.data.repository.TelephonyRepository
    public StateFlow isInCall() {
        return this.isInCall;
    }
}
