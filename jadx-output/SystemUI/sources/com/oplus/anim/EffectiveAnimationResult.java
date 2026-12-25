package com.oplus.anim;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EffectiveAnimationResult {
    public final Throwable exception;
    public final Object value;

    public EffectiveAnimationResult(Object obj) {
        this.value = obj;
        this.exception = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectiveAnimationResult)) {
            return false;
        }
        EffectiveAnimationResult effectiveAnimationResult = (EffectiveAnimationResult) obj;
        if (getValue() != null && getValue().equals(effectiveAnimationResult.getValue())) {
            return true;
        }
        if (getException() == null || effectiveAnimationResult.getException() == null) {
            return false;
        }
        return getException().toString().equals(getException().toString());
    }

    public Throwable getException() {
        return this.exception;
    }

    public Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{getValue(), getException()});
    }

    public EffectiveAnimationResult(Throwable th) {
        this.exception = th;
        this.value = null;
    }
}
