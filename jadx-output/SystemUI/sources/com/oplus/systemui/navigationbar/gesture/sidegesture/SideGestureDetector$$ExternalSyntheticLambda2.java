package com.oplus.systemui.navigationbar.gesture.sidegesture;

import com.android.systemui.DependencyEx;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.android.systemui.navigationbar.SideGestureViewManagerEx;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SideGestureDetector$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SideGestureDetector$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SideGestureDetector sideGestureDetector = (SideGestureDetector) obj;
                SideGestureViewManagerEx sideGestureViewManagerEx = sideGestureDetector.mSideGestureViewManager;
                if (sideGestureViewManagerEx != null) {
                    sideGestureViewManagerEx.onConfigChanged(sideGestureDetector.mRotation);
                    break;
                }
                break;
            case 1:
                SideGestureDetector sideGestureDetector2 = (SideGestureDetector) obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - sideGestureDetector2.mLastBoostRequestTime > 100) {
                    try {
                        OsenseHelper osenseHelper = (OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class);
                        if (osenseHelper != null) {
                            ((OsenseHelperImpl) osenseHelper).requestSystemUIEdegSwipeDetect();
                            sideGestureDetector2.mLastBoostRequestTime = jCurrentTimeMillis;
                            break;
                        }
                    } catch (Exception e) {
                        LogUtil.e(LogUtil.TAG_NAVBAR, "SideGestureDetector", "requestSystemUIEdegSwipeDetect failed: " + e.getMessage());
                        return;
                    }
                }
                break;
            case 2:
                SideGestureDetector.$r8$lambda$amvcDnjWy2zYLg4ZSWHWWPVzOWg((SideGestureDetector) obj);
                break;
            case 3:
                ((SideGestureDetector) obj).mIsExitMisTouchPrevention = false;
                break;
            case 4:
                SideGestureDetector.$r8$lambda$X1DEpjyg7Ps_LfFdASyP9LjyyKA((SideGestureDetector) obj);
                break;
            case 5:
                SideGestureDetector sideGestureDetector3 = (SideGestureDetector) obj;
                SideGestureConfigurationEx sideGestureConfigurationEx = sideGestureDetector3.mSideGestureConfiguration;
                sideGestureConfigurationEx.onSideBarSceneRegionChanged(sideGestureDetector3.mSideBarSceneRegion);
                sideGestureConfigurationEx.updateGestureAreaSize(sideGestureDetector3.mRotation);
                break;
            default:
                SideGestureDetector sideGestureDetector4 = ((SideGestureDetector.AnonymousClass2) obj).this$0;
                sideGestureDetector4.mSideGestureConfiguration.checkSideGestureAreaWidth(sideGestureDetector4.mRotation);
                break;
        }
    }
}
