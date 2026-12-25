package com.android.systemui.media.controls.domain;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaLoggerImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractor;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaDomainModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MediaDataManager providesMediaDataManager(Provider provider, Provider provider2) {
            Object obj = provider.get();
            obj.getClass();
            return (MediaDataManager) obj;
        }

        public final MediaInteractor providesMediaInteractor(MediaInteractorImpl mediaInteractorImpl) {
            return mediaInteractorImpl;
        }

        public final MediaLogger providesMediaLogger(MediaLoggerImpl mediaLoggerImpl) {
            return mediaLoggerImpl;
        }
    }
}
