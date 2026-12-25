package com.android.wm.shell.compatui.api;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUITypeUtils {
    public static final <S, T extends S> T asType(S s) {
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <S, T extends S> T asTypeJava(S s, Class<T> cls) {
        if (cls.isInstance(s)) {
            return s;
        }
        return null;
    }
}
