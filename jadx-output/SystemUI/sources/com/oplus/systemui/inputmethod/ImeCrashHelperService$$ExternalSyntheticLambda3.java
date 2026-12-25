package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;
import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ImeCrashHelperService$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public /* synthetic */ ImeCrashHelperService f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ImeCrashHelperService imeCrashHelperService = this.f$0;
        int i = ImeCrashHelperService.$r8$clinit;
        Bundle bundle = new Bundle();
        bundle.putInt("hide_dialog_type", imeCrashHelperService.mHideDialogType);
        imeCrashHelperService.replyMessage(2, bundle);
    }
}
