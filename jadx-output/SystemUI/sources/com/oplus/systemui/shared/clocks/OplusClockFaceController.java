package com.oplus.systemui.shared.clocks;

import android.view.View;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusClockFaceController implements ClockFaceController {
    private final ClockAnimations animations;
    private final ClockFaceConfig config;
    private final Lazy layout$delegate;
    private ThemeConfig theme;

    public OplusClockFaceController() {
        OplusClockFaceController$$ExternalSyntheticLambda0 oplusClockFaceController$$ExternalSyntheticLambda0 = new OplusClockFaceController$$ExternalSyntheticLambda0();
        oplusClockFaceController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.layout$delegate = LazyKt__LazyJVMKt.lazy(oplusClockFaceController$$ExternalSyntheticLambda0);
        this.config = new ClockFaceConfig(null, false, false, false, 15, null);
        this.theme = new ThemeConfig(true, -1);
        this.animations = new OplusClockFaceController$animations$1();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockAnimations getAnimations() {
        return this.animations;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockFaceConfig getConfig() {
        return this.config;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public abstract OplusClockFaceEvents getEvents();

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockFaceLayout getLayout() {
        return (ClockFaceLayout) this.layout$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ThemeConfig getTheme() {
        return this.theme;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public abstract View getView();

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public void setTheme(ThemeConfig themeConfig) {
        this.theme = themeConfig;
    }
}
