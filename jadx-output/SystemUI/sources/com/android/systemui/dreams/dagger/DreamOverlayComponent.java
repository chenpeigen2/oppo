package com.android.systemui.dreams.dagger;

import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.dreams.DreamOverlayContainerViewController;
import com.android.systemui.dreams.touch.CommunalTouchHandler;
import com.android.systemui.dreams.touch.DreamSwipeDelegate;
import com.android.systemui.dreams.touch.EdgeSwipeTouchHandler;
import com.android.systemui.dreams.touch.LongPressTouchHandler;
import com.android.systemui.dreams.ui.viewmodel.DreamDialogController;
import com.android.systemui.touch.TouchInsetManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamOverlayComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DreamOverlayComponent create(LifecycleOwner lifecycleOwner, ComplicationHostViewController complicationHostViewController, TouchInsetManager touchInsetManager, DreamDialogController dreamDialogController, DreamSwipeDelegate dreamSwipeDelegate);
    }

    CommunalTouchHandler getCommunalTouchHandler();

    DreamOverlayContainerViewController getDreamOverlayContainerViewController();

    EdgeSwipeTouchHandler getEdgeSwipeTouchHandler();

    LongPressTouchHandler getLongPressTouchHandler();
}
