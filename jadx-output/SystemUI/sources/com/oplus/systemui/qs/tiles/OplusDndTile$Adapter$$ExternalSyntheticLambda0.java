package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.provider.Settings;
import android.service.notification.ZenModeConfig;
import android.view.View;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.oplus.systemui.qs.tiles.OplusDndTile;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusDndTile$Adapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ OplusDndTile.Adapter f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusDndTile.Adapter adapter = this.f$0;
        int i = this.f$1;
        OplusDndTile.OnItemClickListener onItemClickListener = adapter.mItemClickListener;
        if (onItemClickListener != null) {
            OplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0 oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0 = (OplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0) onItemClickListener;
            OplusDndTile.ColorDndDetailAdapter colorDndDetailAdapter = oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0.f$0;
            Context context = oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0.f$1;
            OplusDndTile oplusDndTile = colorDndDetailAdapter.this$0;
            ZenModeController zenModeController = oplusDndTile.mController;
            if (i == 0) {
                int i2 = OplusDndTile.$r8$clinit;
                ((ZenModeControllerImpl) zenModeController).setZen("zen_mode_manual_duration", null, 1);
            } else {
                ((ZenModeControllerImpl) zenModeController).setZen("zen_mode_manual_duration", ZenModeConfig.toTimeCondition(context, oplusDndTile.mZenModeDurationTime[i - 1] * 60, oplusDndTile.mSelectedUserInteractor.getSelectedUserId()).id, 1);
            }
            Settings.Secure.putIntForUser(context.getContentResolver(), "zen_mode_duration_selected", i, -2);
            QsStatisticUtil.collectZenModeEvent(context, "event_zen_mode_duration", "zen_duration", String.valueOf(i));
        }
    }
}
