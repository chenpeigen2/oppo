package com.android.systemui.statusbar.phone;

import android.os.Handler;
import com.android.systemui.statusbar.phone.DozeParameters;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DozeParameters$SettingsObserver$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DozeParameters.SettingsObserver f$0;

    public /* synthetic */ DozeParameters$SettingsObserver$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DozeParameters.SettingsObserver settingsObserver = this.f$0;
        switch (i) {
            case 0:
                Handler handler = settingsObserver.mHandler;
                DozeParameters$SettingsObserver$$ExternalSyntheticLambda0 dozeParameters$SettingsObserver$$ExternalSyntheticLambda0 = new DozeParameters$SettingsObserver$$ExternalSyntheticLambda0(1);
                dozeParameters$SettingsObserver$$ExternalSyntheticLambda0.f$0 = settingsObserver;
                VarHandle.storeStoreFence();
                handler.post(dozeParameters$SettingsObserver$$ExternalSyntheticLambda0);
                break;
            default:
                settingsObserver.update(null);
                break;
        }
    }
}
