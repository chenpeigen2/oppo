package com.oplus.keyguard.settings;

import android.content.DialogInterface;
import com.oplus.keyguard.settings.SignatureActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SignatureActivity$showEditSignatureDialog$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ SignatureActivity this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        SignatureActivity signatureActivity = this.this$0;
        SignatureActivity.Companion companion = SignatureActivity.Companion;
        signatureActivity.dismiss$1();
    }
}
