package com.oplus.splitscreen.observer;

import android.app.AppGlobals;
import android.content.Context;
import android.content.res.Configuration;
import com.android.wm.shell.common.DisplayController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Vector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DisplayConfigurationObserver implements DisplayController.OnDisplaysChangedListener {
    public Context mContext;
    public DisplayController mDisplayController;
    public Vector mListeners;
    public boolean mRegistered;
    public int mRotation;
    public Object mSyncRoot;
    public int mUiMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LazyHolder {
        public static final DisplayConfigurationObserver INSTANCE;

        static {
            DisplayConfigurationObserver displayConfigurationObserver = new DisplayConfigurationObserver();
            displayConfigurationObserver.mListeners = new Vector();
            displayConfigurationObserver.mSyncRoot = new Object();
            displayConfigurationObserver.mContext = AppGlobals.getInitialApplication();
            VarHandle.storeStoreFence();
            INSTANCE = displayConfigurationObserver;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnDisplayConfigChangeListener {
        void onDisplayRotationChange(int i, int i2);

        default void onDisplayUiModeChange(int i, int i2) {
        }
    }

    public static DisplayConfigurationObserver getInstance() {
        return LazyHolder.INSTANCE;
    }

    public final void addListener(OnDisplayConfigChangeListener onDisplayConfigChangeListener) {
        boolean z;
        if (onDisplayConfigChangeListener == null) {
            return;
        }
        synchronized (this.mSyncRoot) {
            try {
                z = this.mListeners.size() == 0;
                if (!this.mListeners.contains(onDisplayConfigChangeListener)) {
                    this.mListeners.add(onDisplayConfigChangeListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.mRotation = this.mContext.getResources().getConfiguration().windowConfiguration.getRotation();
            this.mUiMode = this.mContext.getResources().getConfiguration().uiMode;
            DisplayController displayController = this.mDisplayController;
            if (displayController != null) {
                displayController.addDisplayWindowListener(this);
            }
            this.mRegistered = true;
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (i == 0 && this.mRegistered) {
            int i2 = this.mRotation;
            int rotation = configuration.windowConfiguration.getRotation();
            if (i2 != rotation) {
                this.mRotation = rotation;
                synchronized (this.mSyncRoot) {
                    try {
                        Iterator it = this.mListeners.iterator();
                        while (it.hasNext()) {
                            ((OnDisplayConfigChangeListener) it.next()).onDisplayRotationChange(i2, rotation);
                        }
                    } finally {
                    }
                }
            }
            int i3 = this.mUiMode;
            int i4 = configuration.uiMode;
            if (i3 != i4) {
                this.mUiMode = i4;
                synchronized (this.mSyncRoot) {
                    try {
                        Iterator it2 = this.mListeners.iterator();
                        while (it2.hasNext()) {
                            ((OnDisplayConfigChangeListener) it2.next()).onDisplayUiModeChange(i3, i4);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public final void removeListener(OnDisplayConfigChangeListener onDisplayConfigChangeListener) {
        boolean z;
        if (onDisplayConfigChangeListener == null) {
            return;
        }
        synchronized (this.mSyncRoot) {
            try {
                z = this.mListeners.remove(onDisplayConfigChangeListener) && this.mListeners.size() == 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            DisplayController displayController = this.mDisplayController;
            if (displayController != null) {
                displayController.removeDisplayWindowListener(this);
            }
            this.mRegistered = false;
        }
    }

    public void setDisplayController(DisplayController displayController) {
        this.mDisplayController = displayController;
    }
}
