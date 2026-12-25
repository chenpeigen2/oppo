package com.android.systemui.contextualcursor.domain.interactor;

import com.android.systemui.cursorposition.domain.interactor.MultiDisplayCursorPositionInteractor;
import com.android.systemui.display.domain.interactor.DisplayWindowPropertiesInteractor;
import com.android.systemui.util.time.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GestureDetectionInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GestureDetectInteractor";
    private final CoroutineScope backgroundScope;
    private final MultiDisplayCursorPositionInteractor cursorInteractor;
    private Job detectionJob;
    private final DisplayWindowPropertiesInteractor displayWindowPropertiesInteractor;
    public final ConcurrentHashMap.KeySetView listeners = ConcurrentHashMap.newKeySet();
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnShakeGestureListener {
    }

    public GestureDetectionInteractor(MultiDisplayCursorPositionInteractor multiDisplayCursorPositionInteractor, DisplayWindowPropertiesInteractor displayWindowPropertiesInteractor, SystemClock systemClock, CoroutineScope coroutineScope) {
        this.cursorInteractor = multiDisplayCursorPositionInteractor;
        this.displayWindowPropertiesInteractor = displayWindowPropertiesInteractor;
        this.systemClock = systemClock;
        this.backgroundScope = coroutineScope;
    }

    public final void addShakeGestureListener(OnShakeGestureListener onShakeGestureListener) {
        this.listeners.isEmpty();
        this.listeners.add(onShakeGestureListener);
    }

    public final void removeShakeGestureListener(OnShakeGestureListener onShakeGestureListener) {
        this.listeners.remove(onShakeGestureListener);
        if (this.listeners.isEmpty()) {
            Job job = this.detectionJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.detectionJob = null;
        }
    }
}
