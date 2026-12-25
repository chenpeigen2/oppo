package com.android.systemui.qs.brightness;

import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BrightnessMirrorHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BrightnessMirrorHandler";
    private MirroredBrightnessController brightnessController;
    private final MirrorController.BrightnessMirrorListener brightnessMirrorListener;
    private MirrorController mirrorController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public BrightnessMirrorHandler(MirroredBrightnessController mirroredBrightnessController) {
        this.brightnessController = mirroredBrightnessController;
        BrightnessMirrorHandler$brightnessMirrorListener$1 brightnessMirrorHandler$brightnessMirrorListener$1 = new BrightnessMirrorHandler$brightnessMirrorListener$1();
        brightnessMirrorHandler$brightnessMirrorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessMirrorListener = brightnessMirrorHandler$brightnessMirrorListener$1;
    }

    public final MirroredBrightnessController getBrightnessController() {
        return this.brightnessController;
    }

    public final MirrorController getMirrorController() {
        return this.mirrorController;
    }

    public final void onQsPanelAttached() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onQsPanelAttached mirrorController:" + this.mirrorController, null, 8);
        MirrorController mirrorController = this.mirrorController;
        if (mirrorController != null) {
            ((BrightnessMirrorController) mirrorController).addCallback(this.brightnessMirrorListener);
        }
    }

    public final void onQsPanelDettached() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onQsPanelDettached mirrorController:" + this.mirrorController, null, 8);
        MirrorController mirrorController = this.mirrorController;
        if (mirrorController != null) {
            ((BrightnessMirrorController) mirrorController).removeCallback(this.brightnessMirrorListener);
        }
    }

    public final void setBrightnessController(MirroredBrightnessController mirroredBrightnessController) {
        this.brightnessController = mirroredBrightnessController;
        updateBrightnessMirror();
    }

    public final void setController(MirrorController mirrorController) {
        MirrorController mirrorController2 = this.mirrorController;
        if (mirrorController2 != null) {
            ((BrightnessMirrorController) mirrorController2).removeCallback(this.brightnessMirrorListener);
        }
        this.mirrorController = mirrorController;
        if (mirrorController != null) {
            ((BrightnessMirrorController) mirrorController).addCallback(this.brightnessMirrorListener);
        }
        updateBrightnessMirror();
    }

    public final void updateBrightnessMirror() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "updateBrightnessMirror mirrorController:" + this.mirrorController, null, 8);
        ((BrightnessController) this.brightnessController).setMirror(this.mirrorController);
    }
}
