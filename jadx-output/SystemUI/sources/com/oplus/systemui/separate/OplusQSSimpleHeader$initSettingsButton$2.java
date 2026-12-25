package com.oplus.systemui.separate;

import android.util.Log;
import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSimpleHeader$initSettingsButton$2 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (view.getParent() == this.this$0.settingsContainer) {
            this.this$0.refreshSettingsButtonBackground();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.this$0.getViewBlurManager().releaseBlurProxyForView(view, true, "OplusQSSimpleHeader detached");
        OplusQSSimpleHeader oplusQSSimpleHeader = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->".concat("settingsButton detached, clear lastSettingsBgApplyKey=" + oplusQSSimpleHeader.lastSettingsBgApplyKey));
        }
        this.this$0.lastSettingsBgApplyKey = null;
    }
}
