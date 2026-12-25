package com.google.android.msdl.domain;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MSDLPlayerImpl$playData$1 implements Runnable {
    public /* synthetic */ VibrationAttributes $attributes;
    public /* synthetic */ VibrationEffect $effect;
    public /* synthetic */ MSDLPlayerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.vibrator.vibrate(this.$effect, this.$attributes);
    }
}
