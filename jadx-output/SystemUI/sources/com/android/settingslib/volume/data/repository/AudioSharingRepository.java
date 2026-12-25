package com.android.settingslib.volume.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AudioSharingRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Object audioSharingAvailable(Continuation continuation);

    StateFlow getInAudioSharing();

    StateFlow getPrimaryDevice();

    StateFlow getPrimaryGroupId();

    /* renamed from: getSecondaryDevice */
    StateFlow mo5384getSecondaryDevice();

    StateFlow getSecondaryGroupId();

    StateFlow getVolumeMap();

    Object setSecondaryVolume(int i, Continuation continuation);
}
