package com.android.systemui.shade;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.shade.QuickSettingsControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QuickSettingsControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) ((QuickSettingsControllerImpl) obj).mInteractionJankMonitorLazy.get();
                if (interactionJankMonitor != null) {
                    interactionJankMonitor.end(0);
                    break;
                }
                break;
            case 1:
                InteractionJankMonitor interactionJankMonitor2 = (InteractionJankMonitor) ((QuickSettingsControllerImpl) obj).mInteractionJankMonitorLazy.get();
                if (interactionJankMonitor2 != null) {
                    interactionJankMonitor2.cancel(0);
                    break;
                }
                break;
            case 2:
                QuickSettingsControllerImpl quickSettingsControllerImpl = (QuickSettingsControllerImpl) obj;
                if (!quickSettingsControllerImpl.mSplitShadeEnabled) {
                    quickSettingsControllerImpl.onExpansionStarted();
                    if (!quickSettingsControllerImpl.getExpanded()) {
                        if (quickSettingsControllerImpl.isExpansionEnabled()) {
                            quickSettingsControllerImpl.mLockscreenGestureLogger.write(195, 0, 0);
                            quickSettingsControllerImpl.flingQs(0.0f, 0, null, true);
                            break;
                        }
                    } else {
                        quickSettingsControllerImpl.flingQs(0.0f, 1, null, true);
                        break;
                    }
                }
                break;
            case 3:
                QS qs = ((QuickSettingsControllerImpl) obj).mQs;
                if (qs != null) {
                    qs.animateHeaderSlidingOut();
                    break;
                }
                break;
            default:
                QuickSettingsControllerImpl quickSettingsControllerImpl2 = ((QuickSettingsControllerImpl.NsslOverscrollTopChangedListener) obj).this$0;
                quickSettingsControllerImpl2.setOverScrolling(false);
                quickSettingsControllerImpl2.updateQsState();
                break;
        }
    }
}
