package com.oplus.splitscreen.observer;

import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusZoomStateObserver extends IOplusZoomWindowObserver.Stub {
    private static final String TAG = "OplusZoomStateObserver";
    public static final String ZOOM_TOP_CHILD_TASK_ID = "topChildTaskId";
    private static volatile OplusZoomStateObserver sInstance;
    private final Object mLock = new Object();
    private final ArrayList<ZoomWindowObserver> mZoomWindowObservers = new ArrayList<>();
    private final ArrayList<Integer> mBackgroundSplitTasks = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ZoomWindowObserver {
        void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo);
    }

    private OplusZoomStateObserver() {
        OplusZoomWindowManager.getInstance().registerZoomWindowObserver(this);
    }

    public static OplusZoomStateObserver getInstance() {
        if (sInstance == null) {
            synchronized (OplusZoomStateObserver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusZoomStateObserver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void addForZoomWindowObserver(ZoomWindowObserver zoomWindowObserver) {
        synchronized (this.mLock) {
            this.mZoomWindowObservers.add(zoomWindowObserver);
        }
    }

    @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
    public void onInputMethodChanged(boolean z) {
    }

    @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
    public void onZoomWindowDied(String str) {
    }

    @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
    public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
        synchronized (this.mLock) {
            for (int i = 0; i < this.mZoomWindowObservers.size(); i++) {
                try {
                    this.mZoomWindowObservers.get(i).onZoomWindowHide(oplusZoomWindowInfo);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
    public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
    }
}
