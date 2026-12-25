package com.oplus.systemui.qs.customize;

import android.os.Handler;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.View;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.oplus.systemui.qs.base.customizer.OplusQSPagerDragAdapter;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.customize.OplusTileAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileAdapter$Holder$bind$2 implements View.OnClickListener {
    public /* synthetic */ OplusTileAdapter.Holder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.customize.OplusTileAdapter$Holder$bind$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusTileAdapter.Holder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQSPagerDragAdapter.Callback callback;
            OplusQSPagerDragAdapter.Callback callback2 = this.this$0.mHolderTileCallback;
            if ((callback2 == null || !callback2.checkLimitCount()) && (callback = this.this$0.mHolderTileCallback) != null) {
                callback.addRemoveTile(this.this$0.mTileInfo);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        QSTileQueryHelper.OplusTileInfo oplusTileInfo = this.this$0.mTileInfo;
        OplusTileAdapter.Holder holder = this.this$0;
        if (oplusTileInfo == null) {
            LogUtil.i$default(LogUtil.TAG_QS, FileProvider$$ExternalSyntheticOutline0.m("OplusTileAdapter-", holder.tag), "mTileInfo is null", null, 8);
            return;
        }
        if (holder.mHolderTileCallback == null) {
            LogUtil.i$default(LogUtil.TAG_QS, FileProvider$$ExternalSyntheticOutline0.m("OplusTileAdapter-", this.this$0.tag), "mHolderTileCallback is null", null, 8);
            return;
        }
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_EDIT_CLICK)) {
            return;
        }
        Handler handler = this.this$0.handler;
        OplusTileAdapter.Holder holder2 = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = holder2;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 200L);
        QsStatisticUtil.collectEditTitleTypeEvent(this.this$0.mTileView.getContext(), "edit_tile_add_del_type");
    }
}
