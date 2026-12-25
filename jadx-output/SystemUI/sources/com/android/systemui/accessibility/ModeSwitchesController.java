package com.android.systemui.accessibility;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.accessibility.MagnificationModeSwitch;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ModeSwitchesController implements MagnificationModeSwitch.ClickListener {
    public MagnificationModeSwitch.ClickListener mClickListenerDelegate;
    public final DisplayIdIndexSupplier mSwitchSupplier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SwitchSupplier extends DisplayIdIndexSupplier {
        public ModeSwitchesController$$ExternalSyntheticLambda0 mClickListener;
        public Context mContext;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2039, null);
            WindowManager windowManager = ((WindowManagerProviderImpl) this.mWindowManagerProvider).getWindowManager(contextCreateWindowContext);
            ModeSwitchesController$$ExternalSyntheticLambda0 modeSwitchesController$$ExternalSyntheticLambda0 = this.mClickListener;
            ImageView imageView = new ImageView(contextCreateWindowContext);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setFocusable(true);
            imageView.setAlpha(0.0f);
            return new MagnificationModeSwitch(contextCreateWindowContext, windowManager, imageView, new SfVsyncFrameCallbackProvider(), modeSwitchesController$$ExternalSyntheticLambda0);
        }
    }

    public ModeSwitchesController(Context context, DisplayManager displayManager, WindowManagerProvider windowManagerProvider) {
        ModeSwitchesController$$ExternalSyntheticLambda0 modeSwitchesController$$ExternalSyntheticLambda0 = new ModeSwitchesController$$ExternalSyntheticLambda0();
        modeSwitchesController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SwitchSupplier switchSupplier = new SwitchSupplier(displayManager);
        switchSupplier.mContext = context;
        switchSupplier.mClickListener = modeSwitchesController$$ExternalSyntheticLambda0;
        switchSupplier.mWindowManagerProvider = windowManagerProvider;
        VarHandle.storeStoreFence();
        this.mSwitchSupplier = switchSupplier;
    }

    @Override // com.android.systemui.accessibility.MagnificationModeSwitch.ClickListener
    public final void onClick(int i) {
        MagnificationModeSwitch.ClickListener clickListener = this.mClickListenerDelegate;
        if (clickListener != null) {
            clickListener.onClick(i);
        }
    }

    public void setClickListenerDelegate(MagnificationModeSwitch.ClickListener clickListener) {
        this.mClickListenerDelegate = clickListener;
    }

    @VisibleForTesting
    public ModeSwitchesController(DisplayIdIndexSupplier displayIdIndexSupplier) {
        this.mSwitchSupplier = displayIdIndexSupplier;
    }
}
