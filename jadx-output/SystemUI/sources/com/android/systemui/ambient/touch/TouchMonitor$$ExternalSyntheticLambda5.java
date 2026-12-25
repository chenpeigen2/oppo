package com.android.systemui.ambient.touch;

import android.os.RemoteException;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.ambient.touch.TouchMonitor.AnonymousClass2;
import com.android.systemui.log.core.Logger;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TouchMonitor$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                TouchMonitor touchMonitor = (TouchMonitor) obj;
                Logger logger = touchMonitor.mLogger;
                try {
                    touchMonitor.mGestureExclusionListener = touchMonitor.new AnonymousClass2();
                    logger.i("Registering system gesture exclusion listener");
                    touchMonitor.mWindowManagerService.registerSystemGestureExclusionListener(touchMonitor.mGestureExclusionListener, touchMonitor.mDisplayId);
                    break;
                } catch (RemoteException e) {
                    logger.e("Failed to register gesture exclusion listener", e);
                    return;
                }
            case 1:
                TouchMonitor touchMonitor2 = (TouchMonitor) obj;
                Logger logger2 = touchMonitor2.mLogger;
                try {
                    if (touchMonitor2.mGestureExclusionListener != null) {
                        logger2.i("Unregistering system gesture exclusion listener");
                        touchMonitor2.mWindowManagerService.unregisterSystemGestureExclusionListener(touchMonitor2.mGestureExclusionListener, touchMonitor2.mDisplayId);
                        touchMonitor2.mGestureExclusionListener = null;
                        break;
                    }
                } catch (RemoteException e2) {
                    logger2.e("unregisterSystemGestureExclusionListener: failed", e2);
                    return;
                }
                break;
            case 2:
                TouchMonitor touchMonitor3 = (TouchMonitor) obj;
                touchMonitor3.mActiveTouchSessions.forEach(new TouchMonitor$$ExternalSyntheticLambda6(0));
                touchMonitor3.mActiveTouchSessions.clear();
                break;
            default:
                TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) obj;
                TouchMonitor touchMonitor4 = touchSessionImpl.mTouchMonitor;
                InputSession inputSession = touchMonitor4.mCurrentInputSession;
                if (inputSession != null && !inputSession.mPilfering) {
                    inputSession.mPilfering = true;
                    inputSession.mInputMonitor.mInputMonitor.pilferPointers();
                }
                HashSet hashSet = new HashSet();
                hashSet.add(touchSessionImpl);
                TouchMonitor.m5459$$Nest$misolate(touchMonitor4, hashSet);
                break;
        }
    }
}
