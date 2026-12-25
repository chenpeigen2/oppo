package com.android.systemui.qs.tiles.dialog;

import android.content.res.Resources;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.lifecycle.Observer;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$initializeViews$1 implements Observer {
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        InternetDetailsContentManager.InternetContent internetContent = (InternetDetailsContentManager.InternetContent) obj;
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        if (internetContent != null) {
            InternetDetailsContentManager.Companion companion = InternetDetailsContentManager.Companion;
            internetDetailsContentManager.updateDetailsUI(internetContent);
        }
        Iterator<E> it = internetDetailsContentManager.listeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
