package com.android.systemui.telephony;

import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TelephonyCallback extends android.telephony.TelephonyCallback implements TelephonyCallback.ActiveDataSubscriptionIdListener, TelephonyCallback.CallStateListener, TelephonyCallback.ServiceStateListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final List mActiveDataSubscriptionIdListeners = new ArrayList();
    public final List mCallStateListeners = new ArrayList();
    public final List mServiceStateListeners = new ArrayList();

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        ArrayList arrayList;
        synchronized (this.mActiveDataSubscriptionIdListeners) {
            arrayList = new ArrayList(this.mActiveDataSubscriptionIdListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda1 telephonyCallback$$ExternalSyntheticLambda1 = new TelephonyCallback$$ExternalSyntheticLambda1(1);
        telephonyCallback$$ExternalSyntheticLambda1.f$0 = i;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda1);
    }

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public final void onCallStateChanged(int i) {
        ArrayList arrayList;
        synchronized (this.mCallStateListeners) {
            arrayList = new ArrayList(this.mCallStateListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda1 telephonyCallback$$ExternalSyntheticLambda1 = new TelephonyCallback$$ExternalSyntheticLambda1(0);
        telephonyCallback$$ExternalSyntheticLambda1.f$0 = i;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda1);
    }

    @Override // android.telephony.TelephonyCallback.ServiceStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        ArrayList arrayList;
        synchronized (this.mServiceStateListeners) {
            arrayList = new ArrayList(this.mServiceStateListeners);
        }
        TelephonyCallback$$ExternalSyntheticLambda0 telephonyCallback$$ExternalSyntheticLambda0 = new TelephonyCallback$$ExternalSyntheticLambda0();
        telephonyCallback$$ExternalSyntheticLambda0.f$0 = serviceState;
        VarHandle.storeStoreFence();
        arrayList.forEach(telephonyCallback$$ExternalSyntheticLambda0);
    }
}
