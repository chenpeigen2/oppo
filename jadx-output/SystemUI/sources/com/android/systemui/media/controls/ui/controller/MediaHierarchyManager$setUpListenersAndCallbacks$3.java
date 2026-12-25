package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.complication.Complication;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.media.dream.MediaDreamComplication;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$3 implements DreamOverlayStateController.Callback {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
    public final void onComplicationsChanged() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        Collection<Complication> complications = mediaHierarchyManager.dreamOverlayStateController.getComplications();
        boolean z = false;
        if (!(complications instanceof Collection) || !complications.isEmpty()) {
            Iterator<T> it = complications.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Complication) it.next()) instanceof MediaDreamComplication) {
                    z = true;
                    break;
                }
            }
        }
        mediaHierarchyManager.setDreamMediaComplicationActive(z);
    }

    @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
    public final void onStateChanged() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.setDreamOverlayActive(mediaHierarchyManager.dreamOverlayStateController.containsState(1));
    }
}
