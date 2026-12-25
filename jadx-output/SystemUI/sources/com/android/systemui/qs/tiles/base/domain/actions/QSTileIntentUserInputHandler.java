package com.android.systemui.qs.tiles.base.domain.actions;

import android.app.PendingIntent;
import android.content.Intent;
import com.android.systemui.animation.Expandable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileIntentUserInputHandler {
    void handle(Expandable expandable, PendingIntent pendingIntent, boolean z);

    void handle(Expandable expandable, Intent intent, boolean z);
}
