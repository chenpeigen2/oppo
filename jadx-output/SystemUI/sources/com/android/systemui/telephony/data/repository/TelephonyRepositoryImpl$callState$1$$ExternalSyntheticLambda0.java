package com.android.systemui.telephony.data.repository;

import com.android.systemui.telephony.TelephonyListenerManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TelephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TelephonyRepositoryImpl f$0;
    public /* synthetic */ TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TelephonyRepositoryImpl telephonyRepositoryImpl = this.f$0;
        TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 = this.f$1;
        TelephonyListenerManager telephonyListenerManager = telephonyRepositoryImpl.manager;
        telephonyListenerManager.mTelephonyCallback.mCallStateListeners.remove(telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0);
        telephonyListenerManager.updateListening();
        return Unit.INSTANCE;
    }
}
