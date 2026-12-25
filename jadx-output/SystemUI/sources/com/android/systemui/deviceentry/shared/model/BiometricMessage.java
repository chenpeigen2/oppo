package com.android.systemui.deviceentry.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricMessage {
    private final String message;

    public BiometricMessage(String str) {
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }
}
