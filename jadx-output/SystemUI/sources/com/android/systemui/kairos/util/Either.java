package com.android.systemui.kairos.util;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface Either {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final <A> Either first(A a) {
            return First.m5868boximpl(First.m5869constructorimpl(a));
        }

        public final <B> Either second(B b) {
            Object objM5870constructorimpl = Second.m5870constructorimpl(b);
            Second second = new Second();
            second.value = objM5870constructorimpl;
            VarHandle.storeStoreFence();
            return second;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class First implements Either {
        public Object value;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ First m5868boximpl(Object obj) {
            First first = new First();
            first.value = obj;
            VarHandle.storeStoreFence();
            return first;
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static <A> Object m5869constructorimpl(A a) {
            return a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof First) && Intrinsics.areEqual(this.value, ((First) obj).value);
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.value, "First(value=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Second implements Either {
        public Object value;

        /* renamed from: constructor-impl, reason: not valid java name */
        public static <B> Object m5870constructorimpl(B b) {
            return b;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Second) && Intrinsics.areEqual(this.value, ((Second) obj).value);
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.value, "Second(value=", ")");
        }
    }

    static <A> Either first(A a) {
        return Companion.first(a);
    }

    static <B> Either second(B b) {
        return Companion.second(b);
    }
}
