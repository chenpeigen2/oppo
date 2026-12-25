package com.android.settingslib.volume.data.repository;

import android.media.AudioManager;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda0 implements AudioManager.OnModeChangedListener {
    public /* synthetic */ ProducerScope f$0;

    @Override // android.media.AudioManager.OnModeChangedListener
    public final void onModeChanged(int i) {
        this.f$0.mo11133trySendJP2dKIU(Integer.valueOf(i));
    }
}
