package com.oplus.systemui.separate;

import android.graphics.drawable.Drawable;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSeparateQSQuickEntranceManager$onUserInfoChangedListener$1 implements UserInfoController.OnUserInfoChangedListener {
    public /* synthetic */ OplusSeparateQSQuickEntranceManager this$0;

    @Override // com.android.systemui.statusbar.policy.UserInfoController.OnUserInfoChangedListener
    public final void onUserInfoChanged(String str, Drawable drawable, String str2) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSeparateQSQuickEntranceManager", FileProvider$$ExternalSyntheticOutline0.m("onUserInfoChanged name = ", str), null, 8);
        OplusSeparateQSQuickEntranceManager.access$onUserInfoChanged(this.this$0, drawable);
    }
}
