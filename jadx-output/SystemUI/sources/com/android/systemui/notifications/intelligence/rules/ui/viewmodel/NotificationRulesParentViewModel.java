package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.Context;
import com.android.systemui.lifecycle.Activatable;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationRulesParentViewModel extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationRulesParentViewModel create();
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    void launchNotificationRulesActivity(Context context);
}
