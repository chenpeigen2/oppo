package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardListenModel {
    public abstract boolean getListening();

    public abstract long getTimeMillis();

    public abstract int getUserId();

    public abstract void setListening(boolean z);

    public abstract void setTimeMillis(long j);

    public abstract void setUserId(int i);
}
