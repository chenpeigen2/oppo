package com.android.systemui.keyboard.docking.binder;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.keyboard.docking.ui.KeyboardDockingIndicationView;
import com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel;
import com.android.systemui.surfaceeffects.view.glowboxeffect.GlowBoxEffect;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardDockingIndicationViewBinder {
    private final CoroutineScope applicationScope;
    private final KeyboardDockingIndicationViewBinder$drawCallback$1 drawCallback;
    private GlowBoxEffect glowEffect;
    private final KeyboardDockingIndicationView glowEffectView;
    private final KeyboardDockingIndicationViewBinder$stateChangedCallback$1 stateChangedCallback;
    private final KeyboardDockingIndicationViewModel viewModel;
    private final WindowManager.LayoutParams windowLayoutParams;
    private final WindowManager windowManager;

    public KeyboardDockingIndicationViewBinder(Context context, CoroutineScope coroutineScope, KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel, WindowManager windowManager) {
        this.applicationScope = coroutineScope;
        this.viewModel = keyboardDockingIndicationViewModel;
        this.windowManager = windowManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("Edge glow effect");
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        this.windowLayoutParams = layoutParams;
        this.glowEffectView = new KeyboardDockingIndicationView(context, null);
        KeyboardDockingIndicationViewBinder$drawCallback$1 keyboardDockingIndicationViewBinder$drawCallback$1 = new KeyboardDockingIndicationViewBinder$drawCallback$1();
        keyboardDockingIndicationViewBinder$drawCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.drawCallback = keyboardDockingIndicationViewBinder$drawCallback$1;
        this.stateChangedCallback = new KeyboardDockingIndicationViewBinder$stateChangedCallback$1();
    }
}
