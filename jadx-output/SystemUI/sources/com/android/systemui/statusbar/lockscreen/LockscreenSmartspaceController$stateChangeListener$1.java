package com.android.systemui.statusbar.lockscreen;

import android.view.View;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.shared.regionsampling.RegionSampler;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$stateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = (BcSmartspaceDataPlugin.SmartspaceView) view;
        smartspaceView.setSplitShadeEnabled(false);
        smartspaceView.setMediaTarget(this.this$0.getMediaTarget());
        this.this$0.getSmartspaceViews().add(smartspaceView);
        this.this$0.connectSession();
        LockscreenSmartspaceController.access$updateBackgroundColorFromWallpaper(this.this$0);
        LockscreenSmartspaceController.access$updateTextColorFromWallpaper(this.this$0);
        this.this$0.statusBarStateListener.onDozeAmountChanged(0.0f, this.this$0.statusBarStateController.getDozeAmount());
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        if (!lockscreenSmartspaceController.regionSamplingEnabled || lockscreenSmartspaceController.regionSamplers.containsKey(view)) {
            return;
        }
        Executor executor = this.this$0.uiExecutor;
        Executor executor2 = this.this$0.bgExecutor;
        LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
        boolean z = lockscreenSmartspaceController2.regionSamplingEnabled;
        LockscreenSmartspaceController$$ExternalSyntheticLambda0 lockscreenSmartspaceController$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$$ExternalSyntheticLambda0(1);
        lockscreenSmartspaceController$$ExternalSyntheticLambda0.f$0 = lockscreenSmartspaceController2;
        VarHandle.storeStoreFence();
        RegionSampler regionSampler = new RegionSampler(view, executor, executor2, z, true, (Function0) lockscreenSmartspaceController$$ExternalSyntheticLambda0, 32);
        LockscreenSmartspaceController.access$initializeTextColors(this.this$0, regionSampler);
        this.this$0.regionSamplers.put(view, regionSampler);
        regionSampler.startRegionSampler();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = (BcSmartspaceDataPlugin.SmartspaceView) view;
        this.this$0.getSmartspaceViews().remove(smartspaceView);
        RegionSampler regionSampler = (RegionSampler) this.this$0.regionSamplers.get(view);
        if (regionSampler != null) {
            regionSampler.stopRegionSampler();
        }
        this.this$0.regionSamplers.remove(smartspaceView);
        if (this.this$0.getSmartspaceViews().isEmpty()) {
            this.this$0.disconnect();
        }
    }
}
