package com.android.systemui.telephony.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TelephonyRepository {
    static /* synthetic */ void getCallState$annotations() {
    }

    Flow getCallState();

    boolean getHasTelephonyRadio();

    StateFlow isInCall();
}
