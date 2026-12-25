package com.android.systemui.media.remedia.data;

import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
import com.android.systemui.media.remedia.data.repository.MediaRepository;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaDataModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MediaPipelineRepository providesMediaPipelineRepository(Provider provider) {
            return (MediaPipelineRepository) provider.get();
        }

        public final MediaRepository providesMediaRepository(MediaRepositoryImpl mediaRepositoryImpl) {
            return mediaRepositoryImpl;
        }
    }
}
