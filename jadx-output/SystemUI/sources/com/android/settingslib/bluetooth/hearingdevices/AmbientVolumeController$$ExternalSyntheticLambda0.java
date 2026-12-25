package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import android.util.Log;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ Executor f$0;
    public /* synthetic */ AmbientVolumeController.AmbientCallback f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            ((AudioInputControl) obj).registerCallback(this.f$0, this.f$1);
        } catch (IllegalArgumentException e) {
            Log.i("AmbientController", "Skip registering the callback, " + e.getMessage());
        }
    }
}
