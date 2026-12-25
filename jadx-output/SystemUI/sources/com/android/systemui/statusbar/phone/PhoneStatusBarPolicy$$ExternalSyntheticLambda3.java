package com.android.systemui.statusbar.phone;

import android.os.Handler;
import androidx.lifecycle.Observer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda3 implements Observer {
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        Handler handler = phoneStatusBarPolicy.mHandler;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda1 phoneStatusBarPolicy$$ExternalSyntheticLambda1 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda1(1);
        phoneStatusBarPolicy$$ExternalSyntheticLambda1.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        handler.post(phoneStatusBarPolicy$$ExternalSyntheticLambda1);
    }
}
