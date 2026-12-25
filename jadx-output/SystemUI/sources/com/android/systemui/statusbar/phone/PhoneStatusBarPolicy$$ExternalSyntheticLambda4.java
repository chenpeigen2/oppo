package com.android.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.domain.model.ZenModeInfo;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    public /* synthetic */ PhoneStatusBarPolicy$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        switch (i) {
            case 0:
                ZenModeInfo zenModeInfo = (ZenModeInfo) obj;
                boolean z2 = PhoneStatusBarPolicy.DEBUG;
                phoneStatusBarPolicy.getClass();
                z = zenModeInfo != null;
                if (z != phoneStatusBarPolicy.mZenVisible) {
                    ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotZen, z);
                    phoneStatusBarPolicy.mZenVisible = z;
                    break;
                }
                break;
            default:
                ConnectedDisplayInteractor.State state = (ConnectedDisplayInteractor.State) obj;
                boolean z3 = PhoneStatusBarPolicy.DEBUG;
                phoneStatusBarPolicy.getClass();
                z = state != ConnectedDisplayInteractor.State.DISCONNECTED;
                if (PhoneStatusBarPolicy.DEBUG) {
                    StringBuilder sb = new StringBuilder("connected_display: ");
                    sb.append(z ? "showing" : "hiding");
                    sb.append(" icon");
                    Log.d("PhoneStatusBarPolicy", sb.toString());
                }
                ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotConnectedDisplay, z);
                break;
        }
    }
}
