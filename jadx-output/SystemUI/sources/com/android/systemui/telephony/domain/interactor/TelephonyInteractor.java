package com.android.systemui.telephony.domain.interactor;

import com.android.systemui.telephony.data.repository.TelephonyRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TelephonyInteractor {
    private final Flow callState;
    private final StateFlow isInCall;
    private final TelephonyRepository repository;

    public TelephonyInteractor(TelephonyRepository telephonyRepository) {
        this.repository = telephonyRepository;
        this.callState = telephonyRepository.getCallState();
        this.isInCall = telephonyRepository.isInCall();
    }

    public static /* synthetic */ void getCallState$annotations() {
    }

    public final Flow getCallState() {
        return this.callState;
    }

    public final boolean getHasTelephonyRadio() {
        return this.repository.getHasTelephonyRadio();
    }

    public final StateFlow isInCall() {
        return this.isInCall;
    }
}
