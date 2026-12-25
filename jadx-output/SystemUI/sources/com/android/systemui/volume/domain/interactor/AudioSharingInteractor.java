package com.android.systemui.volume.domain.interactor;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AudioSharingInteractor {
    Object audioSharingVolumeBarAvailable(Context context, Continuation continuation);

    Flow getPrimaryDevice();

    Flow getSecondaryDevice();

    Flow getVolume();

    int getVolumeMax();

    int getVolumeMin();

    Flow isInAudioSharing();

    void setStreamVolume(int i);
}
