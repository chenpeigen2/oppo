package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.gesture.NestedDraggableKt;
import java.util.Collection;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SwipeToSceneKt {
    public static final boolean enabled(DraggableHandler draggableHandler, Content content) {
        if (draggableHandler.isDrivingTransition$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
            return true;
        }
        Orientation orientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = draggableHandler.getOrientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (content.getUserActions().isEmpty()) {
            return false;
        }
        Set<UserAction.Resolved> setKeySet = content.getUserActions().keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        for (UserAction.Resolved resolved : setKeySet) {
            if ((resolved instanceof Swipe.Resolved) && ((Swipe.Resolved) resolved).getDirection().getOrientation() == orientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout) {
                return true;
            }
        }
        return false;
    }

    public static final Modifier swipeToScene(Modifier modifier, DraggableHandler draggableHandler) {
        Content contentContentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        boolean zEnabled = enabled(draggableHandler, contentContentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
        return NestedDraggableKt.nestedDraggable(modifier, draggableHandler, draggableHandler.getOrientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), draggableHandler.getOverscrollEffect$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), zEnabled, zEnabled && contentContentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.areNestedSwipesAllowed());
    }
}
