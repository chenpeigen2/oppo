package com.android.systemui.kairos.util;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Maybe {
    public static final Companion Companion = new Companion();
    private static final Object absent = MissingValue.INSTANCE;
    private final Object _value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAbsent-f9iE5qs, reason: not valid java name */
        public final Object m5872getAbsentf9iE5qs() {
            return Maybe.absent;
        }

        /* renamed from: present-ae06X6M, reason: not valid java name */
        public final <A> Object m5873presentae06X6M(A a) {
            return a;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MissingValue {
        public static final MissingValue INSTANCE = new MissingValue();
    }

    public static /* synthetic */ void get_value$annotations() {
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Maybe) && Intrinsics.areEqual(this._value, ((Maybe) obj)._value);
    }

    public final Object get_value() {
        return this._value;
    }

    public final int hashCode() {
        Object obj = this._value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return Ripple_androidKt$$ExternalSyntheticOutline0.m(this._value, "Maybe(_value=", ")");
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m5871unboximpl() {
        return this._value;
    }
}
