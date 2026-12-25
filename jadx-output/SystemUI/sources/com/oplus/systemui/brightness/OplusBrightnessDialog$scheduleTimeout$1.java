package com.oplus.systemui.brightness;

import com.oplus.systemui.brightness.OplusBrightnessDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessDialog$scheduleTimeout$1 implements Runnable {
    public /* synthetic */ OplusBrightnessDialog this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBrightnessDialog oplusBrightnessDialog = this.this$0;
        OplusBrightnessDialog.Companion companion = OplusBrightnessDialog.Companion;
        oplusBrightnessDialog.dismiss();
    }
}
