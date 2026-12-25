package com.google.android.msdl.data.repository;

import com.google.android.msdl.data.model.HapticToken;
import com.google.android.msdl.data.model.SoundToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MSDLRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MSDLRepository createRepository() {
            return new MSDLRepositoryImpl();
        }
    }

    MSDLSoundData getAudioData(SoundToken soundToken);

    MSDLHapticData getHapticData(HapticToken hapticToken);
}
