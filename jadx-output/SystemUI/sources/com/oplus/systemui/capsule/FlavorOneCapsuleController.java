package com.oplus.systemui.capsule;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.capsule.StateMonitor;
import com.oplus.systemui.capsule.flow.FlowEffectController;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorOneCapsuleController implements StateMonitor.SwitchStateListener {
    public static final Companion Companion = new Companion();
    public static final String TAG = "FlavorOneCapsuleController";
    private final Context context;
    private FlowEffectController flowEffectController;
    private HandlerThread handlerThread;
    private final SeedlingPluginManager seedlingPluginManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FlavorOneCapsuleController(Context context, SeedlingPluginManager seedlingPluginManager) {
        this.context = context;
        this.seedlingPluginManager = seedlingPluginManager;
    }

    public final void destroy() {
        LogUtil.i$default(LogUtil.TAG_MINI_CAPSULE, TAG, "destroy()", null, 8);
        StateMonitor.Companion.getInstance().removeStateListener(this);
        FlowEffectController flowEffectController = this.flowEffectController;
        if (flowEffectController != null) {
            flowEffectController.listen(false);
        }
        try {
            HandlerThread handlerThread = this.handlerThread;
            if (handlerThread != null) {
                handlerThread.join();
            }
        } catch (InterruptedException e) {
            LogUtil.i$default(LogUtil.TAG_MINI_CAPSULE, TAG, FileProvider$$ExternalSyntheticOutline0.m("join error, e:", e.getMessage()), null, 8);
        }
    }

    public final FlowEffectController getFlowEffectController() {
        return this.flowEffectController;
    }

    public final HandlerThread getHandlerThread() {
        return this.handlerThread;
    }

    public final void init() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
            Log.d("SystemUi--MiniCapsule", "FlavorOneCapsuleController-->init");
        }
        HandlerThread handlerThread = new HandlerThread("mini_capsule");
        this.handlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.handlerThread;
        if (handlerThread2 != null) {
            this.flowEffectController = new FlowEffectController(this.context, handlerThread2.getThreadHandler());
        }
    }

    public final void onPluginConnected(SeedlingPlugin seedlingPlugin, Context context) {
        LogUtil.i$default(LogUtil.TAG_MINI_CAPSULE, TAG, "onPluginConnected()", null, 8);
        StateMonitor.Companion companion = StateMonitor.Companion;
        companion.getInstance().addStateListener(this);
        companion.getInstance().init(this.context);
    }

    @Override // com.oplus.systemui.capsule.StateMonitor.SwitchStateListener
    public void onSwitchStateChanged(int i, Bundle bundle) {
        FlowEffectController flowEffectController;
        SeedlingPlugin seedlingPlugin = this.seedlingPluginManager.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(bundle);
        }
        if (i == 1) {
            FlowEffectController flowEffectController2 = this.flowEffectController;
            if (flowEffectController2 != null) {
                flowEffectController2.listen(StateMonitor.Companion.getInstance().mMiniCapsuleSwitchEnable);
                return;
            }
            return;
        }
        if (i == 7 && (flowEffectController = this.flowEffectController) != null) {
            StateMonitor companion = StateMonitor.Companion.getInstance();
            flowEffectController.listen(companion.mFlowSwitchEnable && companion.mMiniCapsuleSwitchEnable);
        }
    }

    public final void setFlowEffectController(FlowEffectController flowEffectController) {
        this.flowEffectController = flowEffectController;
    }

    public final void setHandlerThread(HandlerThread handlerThread) {
        this.handlerThread = handlerThread;
    }
}
