package com.android.systemui.statusbar.policy;

import android.app.PendingIntent;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SmartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ SmartReplyInflaterImpl$$ExternalSyntheticLambda0 function;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final /* synthetic */ boolean onDismiss() throws PendingIntent.CanceledException {
        this.function.invoke();
        return Boolean.FALSE.booleanValue();
    }
}
