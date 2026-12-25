package com.android.systemui.statusbar.notification.animation;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AlphaState {
    public final float alpha;
    public static final Companion Companion = new Companion();
    private static final AlphaState INVALID = new AlphaState(1.0f);
    private static final AlphaState ALPHA_0 = new AlphaState(0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AlphaState getALPHA_0() {
            return AlphaState.ALPHA_0;
        }

        public final AlphaState getINVALID() {
            return AlphaState.INVALID;
        }
    }

    public AlphaState(float f) {
        this.alpha = f;
    }

    public final AlphaState copy(float f) {
        return new AlphaState(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AlphaState) && Float.compare(this.alpha, ((AlphaState) obj).alpha) == 0;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final int hashCode() {
        return Float.hashCode(this.alpha);
    }

    public final AlphaState plus(AlphaState alphaState) {
        return new AlphaState(this.alpha * alphaState.alpha);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.alpha, "AlphaState(alpha=", ")");
    }
}
