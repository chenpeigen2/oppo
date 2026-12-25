package com.android.systemui.bouncer.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BouncerInputSideKt {
    public static final BouncerInputSide toBouncerInputSide(int i) {
        if (i == 0) {
            return BouncerInputSide.LEFT;
        }
        if (i != 1) {
            return null;
        }
        return BouncerInputSide.RIGHT;
    }
}
