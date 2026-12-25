package com.oplus.systemui.aod.display;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$updateCurrentAODType$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmoothTransitionController this$0;

    public /* synthetic */ SmoothTransitionController$updateCurrentAODType$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Iterator it = this.this$0.clients.iterator();
                while (it.hasNext()) {
                    ((SmoothTransitionClient) it.next()).updateAODType(this.this$0.aodTypeForClient.ordinal());
                }
                break;
            case 1:
                this.this$0.leaveTransitionScreenStateControl();
                break;
            case 2:
                AodData.getInstance(this.this$0.getMContext()).initAodRegion();
                int i = AodData.getInstance(this.this$0.getMContext()).getmAodAreaTop();
                AodData.getInstance(this.this$0.getMContext()).setAodUpdateIndex(this.this$0.changePositionToIndex(i));
                SmoothTransitionController smoothTransitionController = this.this$0;
                smoothTransitionController.currentDeburninPostionY = i;
                SmoothTransitionController.access$updateUiDeBurnin(smoothTransitionController, i, 50);
                break;
            case 3:
                this.this$0.enterTransitionScreenStateControl();
                break;
            case 4:
                this.this$0.leaveTransitionScreenStateControl();
                break;
            case 5:
                int workShopAodClockMarginTop = AodData.getInstance(this.this$0.getMContext()).getWorkShopAodClockMarginTop();
                AodData.getInstance(this.this$0.getMContext()).setAodUpdateIndex(this.this$0.changePositionToIndex(workShopAodClockMarginTop));
                SmoothTransitionController smoothTransitionController2 = this.this$0;
                smoothTransitionController2.currentDeburninPostionY = workShopAodClockMarginTop;
                SmoothTransitionController.access$updateUiDeBurnin(smoothTransitionController2, workShopAodClockMarginTop, 50);
                break;
            case 6:
                Iterator it2 = this.this$0.clients.iterator();
                while (it2.hasNext()) {
                    ((SmoothTransitionClient) it2.next()).onAODUiStateChanged(this.this$0.panoramicAodUiState);
                }
                break;
            default:
                LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "updateWorkShopAODViewPosition", null, 8);
                if (this.this$0.currentUiState == SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD) {
                    this.this$0.kgClockPkg = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getConfigName();
                    int i2 = AodData.getInstance(this.this$0.getMContext()).getmAodAreaTop();
                    int workShopAodClockHeight = AodData.getInstance(this.this$0.getMContext()).getWorkShopAodClockHeight();
                    int workShopAodWallpaperHeight = AodData.getInstance(this.this$0.getMContext()).getWorkShopAodWallpaperHeight();
                    LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("updateWorkShopAODViewPosition aodAreaTop:", i2, this.this$0.currentDeburninPostionY, ", currentDeburninPostionY:", "workShopAodWallpaperHeight:"), workShopAodWallpaperHeight, workShopAodClockHeight, "workShopAodClockHeight:"), null, 8);
                    AodData.getInstance(this.this$0.getMContext()).setAodUpdateIndex(this.this$0.changePositionToIndex(i2));
                    SmoothTransitionController smoothTransitionController3 = this.this$0;
                    smoothTransitionController3.currentDeburninPostionY = i2;
                    boolean zShouldWindowBeTransparent = smoothTransitionController3.shouldWindowBeTransparent();
                    int i3 = this.this$0.currentDeburninPostionY;
                    int i4 = zShouldWindowBeTransparent ? i3 + workShopAodClockHeight + workShopAodWallpaperHeight : i3 + workShopAodClockHeight;
                    if (i4 != 0) {
                        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
                        if (iDreamPolicy != null) {
                            iDreamPolicy.updateNextPosition(i4);
                        }
                        Iterator it3 = this.this$0.clients.iterator();
                        while (it3.hasNext()) {
                            ((SmoothTransitionClient) it3.next()).requestUiDeBurnin(this.this$0.currentDeburninPostionY, 0);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
