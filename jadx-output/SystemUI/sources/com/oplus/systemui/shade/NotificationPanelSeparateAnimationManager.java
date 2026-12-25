package com.oplus.systemui.shade;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationPanelSeparateAnimationManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationPanelSeparateAnimationManager create(boolean z) {
            NotificationPanelSeparateAnimationManagerImpl notificationPanelSeparateAnimationManagerImpl = new NotificationPanelSeparateAnimationManagerImpl();
            notificationPanelSeparateAnimationManagerImpl.forbidDelayWhenInterrupt = z;
            VarHandle.storeStoreFence();
            return notificationPanelSeparateAnimationManagerImpl;
        }
    }

    void cancelViewAnimation(View view, String str);

    void clearAllShowAlphaAnimateToPosition(View view, float f);

    void clearAllhide(View view, boolean z, Function1 function1, Function1 function12, Function1 function13, Function3 function3);

    void clearAllshow(View view, boolean z, Function1 function1, Function1 function12, Function1 function13, Function3 function3);

    void hide(View view, boolean z, boolean z2, long j, int i, float f, Function1 function1, Function1 function12, Function1 function13, float f2, Function1 function14, Function2 function2);

    boolean isHideAnimationsRunning(View view);

    boolean isShowAnimationsRunning(View view);

    boolean isSpacingAnimationRunning(View view);

    void show(View view, boolean z, boolean z2, long j, int i, float f, Function1 function1, Function1 function12, Function1 function13, float f2, Function1 function14);
}
