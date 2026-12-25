package com.android.systemui.cursorposition;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.cursorposition.data.repository.SingleDisplayCursorPositionRepositoryFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CursorPositionModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PerDisplayRepository provideCursorPositionRepository(PerDisplayInstanceRepositoryImpl.Factory factory, SingleDisplayCursorPositionRepositoryFactory singleDisplayCursorPositionRepositoryFactory) {
            return factory.create("CursorPositionRepositoryPerDisplayRepo", singleDisplayCursorPositionRepositoryFactory, null, (28 & 8) == 0, (28 & 16) == 0);
        }
    }
}
