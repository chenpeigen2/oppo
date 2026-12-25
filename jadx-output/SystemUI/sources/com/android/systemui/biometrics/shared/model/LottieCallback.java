package com.android.systemui.biometrics.shared.model;

import com.airbnb.lottie.model.KeyPath;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LottieCallback {
    public final int color;
    private final KeyPath keypath;

    public LottieCallback(KeyPath keyPath, int i) {
        this.keypath = keyPath;
        this.color = i;
    }

    public final KeyPath component1() {
        return this.keypath;
    }

    public final LottieCallback copy(KeyPath keyPath, int i) {
        return new LottieCallback(keyPath, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieCallback)) {
            return false;
        }
        LottieCallback lottieCallback = (LottieCallback) obj;
        return Intrinsics.areEqual(this.keypath, lottieCallback.keypath) && this.color == lottieCallback.color;
    }

    public final int getColor() {
        return this.color;
    }

    public final KeyPath getKeypath() {
        return this.keypath;
    }

    public final int hashCode() {
        return Integer.hashCode(this.color) + (this.keypath.hashCode() * 31);
    }

    public String toString() {
        return "LottieCallback(keypath=" + this.keypath + ", color=" + this.color + ")";
    }
}
