package com.android.systemui.dreams.complication.dagger;

import com.android.systemui.complication.Complication;
import com.android.systemui.dreams.complication.HideComplicationTouchHandler;
import com.android.systemui.touch.TouchInsetManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamComplicationComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DreamComplicationComponent create(Complication.VisibilityController visibilityController, TouchInsetManager touchInsetManager);
    }

    HideComplicationTouchHandler getHideComplicationTouchHandler();
}
