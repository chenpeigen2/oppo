package com.android.systemui.settings.brightness;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessDialog$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ BrightnessDialog f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BrightnessDialog brightnessDialog = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = BrightnessDialog.DIALOG_TIMEOUT_MILLIS;
        if (zBooleanValue) {
            brightnessDialog.finish();
        }
    }
}
