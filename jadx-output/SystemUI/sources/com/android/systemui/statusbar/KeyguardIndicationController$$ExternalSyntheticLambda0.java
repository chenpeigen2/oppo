package com.android.systemui.statusbar;

import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;

    public /* synthetic */ KeyguardIndicationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        switch (i) {
            case 0:
                keyguardIndicationController.mCoExFaceAcquisitionMsgIdsToShow = (Set) obj;
                break;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    keyguardIndicationController.showTrustAgentErrorMessage(keyguardIndicationController.mTrustAgentErrorMessage);
                    break;
                }
                break;
            case 2:
                if (keyguardIndicationController.mVisible) {
                    keyguardIndicationController.updateDeviceEntryIndication(false);
                    break;
                }
                break;
            default:
                keyguardIndicationController.mAuthenticationFlags = (AuthenticationFlags) obj;
                break;
        }
    }
}
