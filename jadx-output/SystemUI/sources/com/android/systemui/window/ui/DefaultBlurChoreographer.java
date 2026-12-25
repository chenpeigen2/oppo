package com.android.systemui.window.ui;

import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.util.Assert;
import com.android.systemui.window.logging.BlurLogger;
import com.android.systemui.window.shared.model.BlurEffect;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultBlurChoreographer implements BlurChoreographer {
    private static final Companion Companion = new Companion();
    private static final String TAG = "BlurChoreographer";
    private Function1 blurAppliedListener;
    private final BlurUtils blurUtils;
    private final Choreographer choreographer;
    private BlurEffect lastScheduledBlurEffect = new BlurEffect(0.0f, 1.0f);
    private final BlurLogger logger;
    private final Choreographer.FrameCallback newFrameCallback;
    private final View rootView;
    private final String traceTag;
    public boolean wasUpdateScheduledForThisFrame;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DefaultBlurChoreographer(View view, String str, BlurUtils blurUtils, Choreographer choreographer, BlurLogger blurLogger) {
        this.rootView = view;
        this.traceTag = str;
        this.blurUtils = blurUtils;
        this.choreographer = choreographer;
        this.logger = blurLogger;
        DefaultBlurChoreographer$newFrameCallback$1 defaultBlurChoreographer$newFrameCallback$1 = new DefaultBlurChoreographer$newFrameCallback$1();
        defaultBlurChoreographer$newFrameCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.newFrameCallback = defaultBlurChoreographer$newFrameCallback$1;
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void applyBlur(BlurEffect blurEffect) {
        Assert.isMainThread();
        int radius = (int) blurEffect.getRadius();
        if (this.wasUpdateScheduledForThisFrame || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager().isSystemReboot() || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().isLockAfterUserSwitch()) {
            if (!Intrinsics.areEqual(this.lastScheduledBlurEffect, blurEffect)) {
                Log.w(TAG, "Multiple blur values emitted in the same frame");
            }
            this.lastScheduledBlurEffect = blurEffect;
        } else {
            if (Intrinsics.areEqual(this.lastScheduledBlurEffect, blurEffect)) {
                this.logger.logSkipApplyBlur(blurEffect, this.wasUpdateScheduledForThisFrame, this.lastScheduledBlurEffect);
                return;
            }
            TrackTracer.Companion.instantForGroup(this.traceTag, "preparedBlurRadius", radius);
            this.lastScheduledBlurEffect = blurEffect;
            this.wasUpdateScheduledForThisFrame = true;
            this.blurUtils.prepareBlur(radius);
            this.choreographer.postFrameCallback(this.newFrameCallback);
        }
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public final void clearOnBlurAppliedListener() {
        this.blurAppliedListener = null;
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void registerOnBlurAppliedListener(Function1 function1) {
        this.blurAppliedListener = function1;
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void setPersistentEarlyWakeup(boolean z) {
        this.blurUtils.setPersistentEarlyWakeup(z, this.rootView.getViewRootImpl());
    }
}
