package com.android.systemui.kairos.util;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class These {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Both extends These {
        public Object first;
        public Object second;

        public final Object getFirst() {
            return this.first;
        }

        public final Object getSecond() {
            return this.second;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final <A, B> These both(A a, B b) {
            Both both = new Both();
            both.first = a;
            both.second = b;
            VarHandle.storeStoreFence();
            return both;
        }

        public final <A> These first(A a) {
            First first = new First();
            first.value = a;
            VarHandle.storeStoreFence();
            return first;
        }

        public final <B> These second(B b) {
            Second second = new Second();
            second.value = b;
            VarHandle.storeStoreFence();
            return second;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class First extends These {
        public Object value;

        public final Object getValue() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Second extends These {
        public Object value;

        public final Object getValue() {
            return this.value;
        }
    }
}
