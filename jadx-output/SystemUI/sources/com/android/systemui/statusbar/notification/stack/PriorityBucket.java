package com.android.systemui.statusbar.notification.stack;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes4.dex */
public @interface PriorityBucket {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final int[] getAllInOrder() {
            return new int[]{1, 8, 2, 9, 3, 14, 7, 4, 5, 10, 11, 12, 13, 6, 15};
        }
    }
}
