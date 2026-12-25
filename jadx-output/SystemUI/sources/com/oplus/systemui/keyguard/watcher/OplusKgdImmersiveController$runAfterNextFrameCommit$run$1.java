package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$runAfterNextFrameCommit$run$1 implements Runnable {
    public /* synthetic */ Object $done;
    public /* synthetic */ Object $isValid;
    public /* synthetic */ Object $onReady;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusKgdImmersiveController$runAfterNextFrameCommit$run$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.$done;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    if (((Boolean) ((Function0) this.$isValid).invoke()).booleanValue()) {
                        ((Function0) this.$onReady).invoke();
                        break;
                    }
                }
                break;
            default:
                ((OplusKgdImmersiveController) this.$done).getMusicArtHostContainer().setVisibility(8);
                ((OplusKgdImmersiveMaskView) ((OplusKgdImmersiveController) this.$done).oplusKgdImmersiveMaskView.get()).setVisibility(0);
                ((OplusKgdImmersiveMaskView) ((OplusKgdImmersiveController) this.$done).oplusKgdImmersiveMaskView.get()).startImmersiveChangeTransition((Bitmap) this.$isValid, (Bitmap) this.$onReady);
                ((OplusKgdImmersiveController) this.$done).cropBitmap = (Bitmap) this.$onReady;
                OplusKgdImmersiveController oplusKgdImmersiveController = (OplusKgdImmersiveController) this.$done;
                OplusKgdImmersiveController.ImmersiveRenderMode immersiveRenderMode = OplusKgdImmersiveController.ImmersiveRenderMode.NONE;
                oplusKgdImmersiveController.immersiveRenderMode = OplusKgdImmersiveController.ImmersiveRenderMode.BITMAP;
                OplusKgdImmersiveController.access$ensureBitmapImmersiveSurfaceVisible((OplusKgdImmersiveController) this.$done);
                break;
        }
    }
}
