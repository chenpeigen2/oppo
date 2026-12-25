package com.oplus.systemui.qs.media;

import com.coui.appcompat.COUIMaterialStateManager;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaViewPagerAdapter$lightAvailabilityListener$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusMediaViewPagerAdapter$lightAvailabilityListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = (OplusMediaViewPagerAdapter) this.this$0;
                COUIMaterialStateManager.INSTANCE.getClass();
                oplusMediaViewPagerAdapter.enableStrokeLight = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
                OplusNotificationLogger.logMediaPanel("OplusMediaViewPagerAdapter", "lightAvailabilityListener enableStrokeLight=" + ((OplusMediaViewPagerAdapter) this.this$0).enableStrokeLight);
                Iterator it = ((OplusMediaViewPagerAdapter) this.this$0).mViewHolderList.iterator();
                while (it.hasNext()) {
                    ((OplusMediaViewPagerAdapter.OplusMediaViewHolder) it.next()).refreshItemMultiLightBackground();
                }
                break;
            default:
                ((OplusQsMediaDetailPanelDialog) ((OplusMediaViewPagerAdapter.IClickListener) this.this$0)).onCancelClick(true);
                break;
        }
    }
}
