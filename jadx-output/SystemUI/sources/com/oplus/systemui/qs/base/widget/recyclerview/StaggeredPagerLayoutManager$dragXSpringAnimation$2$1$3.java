package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StaggeredPagerLayoutManager$dragXSpringAnimation$2$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StaggeredPagerLayoutManager this$0;

    public /* synthetic */ StaggeredPagerLayoutManager$dragXSpringAnimation$2$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                StaggeredPagerLayoutManager staggeredPagerLayoutManager = this.this$0;
                String str = staggeredPagerLayoutManager.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                    int scrollState = staggeredPagerLayoutManager.getRecyclerView().getScrollState();
                    StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("[dragXSpringAnimation] onAnimationEnd(", z, ", ", f, ", ");
                    sbM.append(f2);
                    sbM.append("),srcollState= ");
                    sbM.append(scrollState);
                    sbM16m.append(sbM.toString());
                    Log.d("SystemUi--QuickSettings", sbM16m.toString());
                    break;
                }
                break;
            default:
                StaggeredPagerLayoutManager staggeredPagerLayoutManager2 = this.this$0;
                String str2 = staggeredPagerLayoutManager2.TAG;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
                    int scrollState2 = staggeredPagerLayoutManager2.getRecyclerView().getScrollState();
                    StringBuilder sbM2 = NotificationPanelViewController$$ExternalSyntheticOutline0.m("[dragYSpringAnimation] onAnimationEnd(", z, ", ", f, ", ");
                    sbM2.append(f2);
                    sbM2.append("),srcollState= ");
                    sbM2.append(scrollState2);
                    sbM16m2.append(sbM2.toString());
                    Log.d("SystemUi--QuickSettings", sbM16m2.toString());
                    break;
                }
                break;
        }
    }
}
