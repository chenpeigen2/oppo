package com.android.settingslib.volume.data.repository;

import android.content.Context;
import android.media.AudioSystem;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioSystemRepositoryImpl implements AudioSystemRepository {
    private final Context context;

    public AudioSystemRepositoryImpl(Context context) {
        this.context = context;
    }

    public final boolean isSingleVolume() {
        return AudioSystem.isSingleVolume(this.context);
    }
}
