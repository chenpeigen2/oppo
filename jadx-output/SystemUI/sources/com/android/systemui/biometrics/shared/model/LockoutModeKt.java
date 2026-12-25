package com.android.systemui.biometrics.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LockoutModeKt {
    public static final LockoutMode toLockoutMode(int i) {
        return i != 1 ? i != 2 ? LockoutMode.NONE : LockoutMode.PERMANENT : LockoutMode.TIMED;
    }
}
