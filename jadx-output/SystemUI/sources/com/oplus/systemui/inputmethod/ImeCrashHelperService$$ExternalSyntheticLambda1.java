package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ImeCrashHelperService$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImeCrashHelperService f$0;

    public /* synthetic */ ImeCrashHelperService$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        ImeCrashHelperService imeCrashHelperService = this.f$0;
        switch (i2) {
            case 0:
                int i3 = ImeCrashHelperService.$r8$clinit;
                dialogInterface.dismiss();
                imeCrashHelperService.replyMessage(4, null);
                imeCrashHelperService.mDialog = null;
                imeCrashHelperService.mDialogBuilder = null;
                break;
            default:
                imeCrashHelperService.mHideDialogType = 1;
                break;
        }
    }
}
