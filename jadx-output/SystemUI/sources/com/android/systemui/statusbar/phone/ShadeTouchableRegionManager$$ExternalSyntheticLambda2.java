package com.android.systemui.statusbar.phone;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeTouchableRegionManager$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeTouchableRegionManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, "TouchableRegionManager", "onShadeOrQsExpanded isExpanded " + bool);
                }
                if (bool.booleanValue() != shadeTouchableRegionManager.mIsAnyShadeExpanded) {
                    shadeTouchableRegionManager.mIsAnyShadeExpanded = bool.booleanValue();
                    if (bool.booleanValue()) {
                        shadeTouchableRegionManager.mForceCollapsedUntilLayout = false;
                    }
                    shadeTouchableRegionManager.updateTouchableRegion();
                    break;
                }
                break;
            default:
                shadeTouchableRegionManager.mCommunalVisible = bool;
                break;
        }
    }
}
