package com.android.systemui.dreams.touch.dagger;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CommunalTouchModule {
    public static final String COMMUNAL_GESTURE_INITIATION_WIDTH = "communal_gesture_initiation_width";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COMMUNAL_GESTURE_INITIATION_WIDTH = "communal_gesture_initiation_width";

        public final int providesCommunalGestureInitiationWidth(Resources resources) {
            return resources.getDimensionPixelSize(R.dimen.communal_gesture_initiation_width);
        }
    }

    static int providesCommunalGestureInitiationWidth(Resources resources) {
        return Companion.providesCommunalGestureInitiationWidth(resources);
    }
}
