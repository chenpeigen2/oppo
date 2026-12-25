package com.android.systemui.volume.dagger;

import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AudioSharingModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final AudioSharingInteractor provideAudioSharingInteractor(Lazy lazy) {
            return (AudioSharingInteractor) lazy.get();
        }
    }
}
