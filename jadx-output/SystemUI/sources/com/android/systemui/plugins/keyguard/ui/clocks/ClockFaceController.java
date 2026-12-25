package com.android.systemui.plugins.keyguard.ui.clocks;

import android.view.View;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.SimpleProperty;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockFaceController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void updateTheme(ClockFaceController clockFaceController, Function1 function1) {
            ThemeConfig themeConfig = (ThemeConfig) function1.invoke(clockFaceController.getTheme());
            if (!Intrinsics.areEqual(clockFaceController.getTheme(), themeConfig) || themeConfig.getSeedColor() == null) {
                clockFaceController.getEvents().onThemeChanged(themeConfig);
                clockFaceController.setTheme(themeConfig);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static /* synthetic */ void getView$annotations() {
        }
    }

    @SimpleProperty
    ClockAnimations getAnimations();

    @SimpleProperty
    ClockFaceConfig getConfig();

    @SimpleProperty
    ClockFaceEvents getEvents();

    @SimpleProperty
    ClockFaceLayout getLayout();

    @SimpleProperty
    ThemeConfig getTheme();

    @SimpleProperty
    View getView();

    void setTheme(ThemeConfig themeConfig);
}
