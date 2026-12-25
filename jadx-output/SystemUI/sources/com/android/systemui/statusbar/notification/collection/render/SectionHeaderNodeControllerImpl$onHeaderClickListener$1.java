package com.android.systemui.statusbar.notification.collection.render;

import android.content.Intent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SectionHeaderNodeControllerImpl$onHeaderClickListener$1 implements View.OnClickListener {
    public /* synthetic */ SectionHeaderNodeControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.activityStarter.startActivity(new Intent(this.this$0.clickIntentAction), true, true, 536870912);
    }
}
