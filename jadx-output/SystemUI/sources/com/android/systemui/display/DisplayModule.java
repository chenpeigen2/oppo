package com.android.systemui.display;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final DisplayStateInteractor displayStateInteractor(PerDisplayRepository perDisplayRepository) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            return ((SystemUIDisplaySubcomponent) obj).getDisplayStateInteractor();
        }
    }
}
