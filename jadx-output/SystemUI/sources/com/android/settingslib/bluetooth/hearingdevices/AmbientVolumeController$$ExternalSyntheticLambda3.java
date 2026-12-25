package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import android.util.Log;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            ((AudioInputControl) obj).setMute(this.f$0 ? 1 : 0);
        } catch (IllegalStateException unused) {
            Log.w("AmbientController", "Remote mute state is currently disabled.");
        }
    }
}
