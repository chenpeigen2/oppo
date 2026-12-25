package com.android.systemui.statusbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CommonProcessObserverEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ICommonProcessObserver {
        default void onProcessDied(int i, int i2, String str) {
        }
    }

    public void addProcessObserver(ICommonProcessObserver iCommonProcessObserver) {
    }

    public void removeProcessObserver(ICommonProcessObserver iCommonProcessObserver) {
    }
}
