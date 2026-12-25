package com.android.settingslib.volume.data.repository;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AudioRepositoryImpl$communicationDevice$1$$ExternalSyntheticLambda0 implements AudioManager.OnCommunicationDeviceChangedListener {
    public /* synthetic */ ProducerScope f$0;

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        this.f$0.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}
