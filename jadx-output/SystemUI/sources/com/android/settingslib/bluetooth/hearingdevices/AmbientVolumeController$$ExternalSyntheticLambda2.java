package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeController$$ExternalSyntheticLambda2 implements Predicate {
    public /* synthetic */ AmbientVolumeController f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        AudioInputControl audioInputControl = (AudioInputControl) obj;
        this.f$0.getClass();
        return (audioInputControl.getAudioInputType() == 7) && (audioInputControl.getGainMode() == 2 || audioInputControl.getGainMode() == 0) && (audioInputControl.getAudioInputStatus() == 1);
    }
}
