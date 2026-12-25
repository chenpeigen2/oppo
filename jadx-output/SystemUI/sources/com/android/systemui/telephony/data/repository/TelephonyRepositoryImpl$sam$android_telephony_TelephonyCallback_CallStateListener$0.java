package com.android.systemui.telephony.data.repository;

import android.telephony.TelephonyCallback;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 implements TelephonyCallback.CallStateListener {
    public /* synthetic */ Function1 function;

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public final /* synthetic */ void onCallStateChanged(int i) {
        ((TelephonyRepositoryImpl$callState$1$listener$1) this.function).invoke(Integer.valueOf(i));
    }
}
