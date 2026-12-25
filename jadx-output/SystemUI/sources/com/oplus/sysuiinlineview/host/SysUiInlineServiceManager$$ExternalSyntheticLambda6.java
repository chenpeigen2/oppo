package com.oplus.sysuiinlineview.host;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SysUiInlineServiceManager$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SysUiInlineServiceManager f$0;

    public /* synthetic */ SysUiInlineServiceManager$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SysUiInlineServiceManager sysUiInlineServiceManager = this.f$0;
        switch (i) {
            case 0:
                SysUiInlineServiceManager.m10619$r8$lambda$XYmfsNQ6sqLAwJKPhRfTGiLiMU(sysUiInlineServiceManager);
                break;
            case 1:
                SysUiInlineServiceManager.m10620$r8$lambda$cmmZ9y4tVN4dCpLw5dEpeArDjY(sysUiInlineServiceManager);
                break;
            case 2:
                SysUiInlineServiceManager.$r8$lambda$tsSFN9fXDOvpiDGg0uCxVoqcxzM(sysUiInlineServiceManager);
                break;
            default:
                boolean zIsListening = sysUiInlineServiceManager.isListening();
                Log.d("SysUiInlineServiceManager", Intrinsics.stringPlus(Boolean.valueOf(zIsListening), "checkListenerStatus: listening="));
                if (!zIsListening) {
                    sysUiInlineServiceManager.onStopListening();
                    break;
                } else {
                    sysUiInlineServiceManager.resetHandleMessageTimeout();
                    break;
                }
        }
    }
}
