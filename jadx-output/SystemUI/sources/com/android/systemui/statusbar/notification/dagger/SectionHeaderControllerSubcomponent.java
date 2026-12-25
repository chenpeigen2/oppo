package com.android.systemui.statusbar.notification.dagger;

import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SectionHeaderControllerSubcomponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        SectionHeaderControllerSubcomponent build();

        Builder clickIntentAction(String str);

        Builder headerText(int i);

        Builder nodeLabel(String str);
    }

    SectionHeaderController getHeaderController();

    NodeController getNodeController();
}
