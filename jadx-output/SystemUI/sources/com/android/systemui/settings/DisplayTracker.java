package com.android.systemui.settings;

import android.view.Display;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayTracker {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface Callback {
        default void onDisplayAdded(int i) {
        }

        default void onDisplayChanged(int i) {
        }

        default void onDisplayRemoved(int i) {
        }
    }

    void addBrightnessChangeCallback(Callback callback, Executor executor);

    void addDisplayChangeCallback(Callback callback, Executor executor);

    Display[] getAllDisplays();

    int getDefaultDisplayId();

    Display getDisplay(int i);

    void removeCallback(Callback callback);
}
