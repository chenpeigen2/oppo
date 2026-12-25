package com.android.systemui.qs.tiles.base.domain.interactor;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileAvailabilityInteractor {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final QSTileAvailabilityInteractor AlwaysAvailableInteractor = new QSTileAvailabilityInteractor$Companion$AlwaysAvailableInteractor$1();

        public final QSTileAvailabilityInteractor getAlwaysAvailableInteractor() {
            return AlwaysAvailableInteractor;
        }
    }

    Flow availability(UserHandle userHandle);
}
