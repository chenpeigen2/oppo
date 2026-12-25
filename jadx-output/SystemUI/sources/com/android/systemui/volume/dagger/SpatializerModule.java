package com.android.systemui.volume.dagger;

import android.media.AudioManager;
import android.media.Spatializer;
import com.android.settingslib.media.data.repository.SpatializerRepository;
import com.android.settingslib.media.data.repository.SpatializerRepositoryImpl;
import com.android.settingslib.media.domain.interactor.SpatializerInteractor;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SpatializerModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final SpatializerRepository provdieSpatializerRepository(Spatializer spatializer, CoroutineContext coroutineContext) {
            return new SpatializerRepositoryImpl(spatializer, coroutineContext);
        }

        public final Spatializer provideSpatializer(AudioManager audioManager) {
            return audioManager.getSpatializer();
        }

        public final SpatializerInteractor provideSpatializerInetractor(SpatializerRepository spatializerRepository) {
            return new SpatializerInteractor(spatializerRepository);
        }
    }
}
