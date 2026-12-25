package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Invalidator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import com.android.systemui.util.Assert;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda0 implements Pluggable.PluggableListener, SemiStableSort.StableOrder {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeListBuilder f$0;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort.StableOrder
    public Integer getRank(Object obj) {
        return ShadeListBuilder.m6743$r8$lambda$jMUUAuHZVtIMMRsi2N1ab_SXjs(this.f$0, (PipelineEntry) obj);
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable.PluggableListener
    public void onPluggableInvalidated(Pluggable pluggable, String str) {
        int i = this.$r8$classId;
        ShadeListBuilder shadeListBuilder = this.f$0;
        switch (i) {
            case 0:
                shadeListBuilder.getClass();
                Assert.isMainThread();
                shadeListBuilder.mLogger.logPreRenderInvalidated((Invalidator) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(9);
                break;
            case 1:
                Assert.isMainThread();
                shadeListBuilder.mLogger.logReorderingAllowedInvalidated((NotifStabilityManager) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(4);
                break;
            case 2:
                Assert.isMainThread();
                shadeListBuilder.mLogger.logNotifComparatorInvalidated((NotifComparator) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(7);
                break;
            case 3:
                Assert.isMainThread();
                shadeListBuilder.mLogger.logNotifSectionInvalidated((NotifSectioner) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(7);
                break;
            case 4:
                shadeListBuilder.getClass();
                Assert.isMainThread();
                shadeListBuilder.mLogger.logPreGroupFilterInvalidated((NotifFilter) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(3);
                break;
            case 5:
                shadeListBuilder.getClass();
                Assert.isMainThread();
                shadeListBuilder.mLogger.logFinalizeFilterInvalidated((NotifFilter) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(8);
                break;
            default:
                shadeListBuilder.getClass();
                Assert.isMainThread();
                shadeListBuilder.mLogger.logPromoterInvalidated((NotifPromoter) pluggable, shadeListBuilder.mPipelineState.getState(), str);
                shadeListBuilder.rebuildListIfBefore(5);
                break;
        }
    }
}
