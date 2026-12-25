package com.android.systemui.kairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EmptyEvents extends Events {
    public static final EmptyEvents INSTANCE = new EmptyEvents();

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof EmptyEvents);
    }

    public final int hashCode() {
        return -1174985670;
    }

    public String toString() {
        return "EmptyEvents";
    }
}
