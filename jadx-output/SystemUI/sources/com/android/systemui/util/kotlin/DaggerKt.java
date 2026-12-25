package com.android.systemui.util.kotlin;

import dagger.Lazy;
import java.util.Optional;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DaggerKt {
    public static final <T> T getValue(Optional<T> optional, Object obj, KProperty kProperty) {
        return optional.orElse(null);
    }

    public static final <T> T getValue(Lazy lazy, Object obj, KProperty kProperty) {
        return (T) lazy.get();
    }
}
