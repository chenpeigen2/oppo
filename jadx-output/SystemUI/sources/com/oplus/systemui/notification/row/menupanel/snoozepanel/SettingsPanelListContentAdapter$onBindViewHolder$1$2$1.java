package com.oplus.systemui.notification.row.menupanel.snoozepanel;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SettingsPanelListContentAdapter$onBindViewHolder$1$2$1 implements View.OnClickListener {
    public /* synthetic */ ButtonModel $model;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 doClickAction = this.$model.getTemplate().getDoClickAction();
        if (doClickAction != null) {
            doClickAction.invoke(this.$model.getTemplate().getClickAction());
        }
    }
}
