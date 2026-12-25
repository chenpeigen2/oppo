package com.oplus.systemui.shade;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface NotificationPanelChildAppearAnimationManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationPanelChildAppearAnimationManager create(boolean z) {
            return new NotificationPanelChildAppearAnimationManagerImpl(z);
        }
    }

    static /* synthetic */ void hide$default(NotificationPanelChildAppearAnimationManager notificationPanelChildAppearAnimationManager, View view, boolean z, int i, float f, Function2 function2, int i2) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            f = 0.0f;
        }
        NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0 notificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0 = new NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0();
        notificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        ((NotificationPanelChildAppearAnimationManagerImpl) notificationPanelChildAppearAnimationManager).hide(view, z, 0L, i3, f, notificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda0, function2);
    }

    void cancelViewAnimation(View view, boolean z, String str);

    void hide(View view, boolean z, long j, int i, float f, Function1 function1, Function2 function2);

    void show(View view, boolean z, long j, int i, boolean z2, float f, Function1 function1, Function2 function2);
}
