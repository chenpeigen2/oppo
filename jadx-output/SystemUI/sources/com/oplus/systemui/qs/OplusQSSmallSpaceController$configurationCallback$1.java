package com.oplus.systemui.qs;

import android.content.res.Configuration;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.qs.OplusQSSmallSpaceController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSSmallSpaceController$configurationCallback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusQSSmallSpaceController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        OplusQSSmallSpaceController.Companion companion = OplusQSSmallSpaceController.Companion;
        OplusQSSmallSpaceController oplusQSSmallSpaceController = this.this$0;
        boolean zIsSmallSpace = companion.isSmallSpace(oplusQSSmallSpaceController.context, false);
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSSmallSpaceController", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onConfigChanged: isSmallSpace= ", " -> ", OplusQSSmallSpaceController.isSmallSpace, zIsSmallSpace), null, 8);
        oplusQSSmallSpaceController.qsLogger.i("OplusQSSmallSpaceController", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onConfigChanged: isSmallSpace= ", " -> ", OplusQSSmallSpaceController.isSmallSpace, zIsSmallSpace));
        OplusQSSmallSpaceController.isSmallSpace = zIsSmallSpace;
    }
}
