package com.oplus.systemui.qs.policy;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.data.model.SecurityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSSecurityViewInteractor$showDialogRunnable$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ SecurityModel $s;
    public /* synthetic */ OplusQSSecurityViewInteractor this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        OplusQSSecurityViewInteractor.access$dismissDialog(this.this$0);
        if (SecurityReposityExKt.isShowVpn(this.$s)) {
            this.this$0.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.VPN_SETTINGS"), 0);
        }
        if (this.$s.isDeviceManaged) {
            this.this$0.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.ENTERPRISE_PRIVACY_SETTINGS"), 0);
        }
    }
}
