package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$handleImmersiveTypeChange$1;
import com.oplusos.systemui.common.blurability.screenshot.ScreenshotsCallback;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$requestAppSleepScreenshot$2$1$1 implements ScreenshotsCallback {
    public /* synthetic */ int $token;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // com.oplusos.systemui.common.blurability.screenshot.ScreenshotsCallback
    public final Object onFinished(Bitmap bitmap, Continuation continuation) {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        OplusKgdImmersiveController$handler$1 oplusKgdImmersiveController$handler$1 = oplusKgdImmersiveController.handler;
        int i = this.$token;
        OplusKgdImmersiveController$handleImmersiveTypeChange$1.AnonymousClass1 anonymousClass1 = new OplusKgdImmersiveController$handleImmersiveTypeChange$1.AnonymousClass1(2);
        anonymousClass1.this$0 = oplusKgdImmersiveController;
        anonymousClass1.$loadGeneration = i;
        anonymousClass1.$loaded = bitmap;
        VarHandle.storeStoreFence();
        oplusKgdImmersiveController$handler$1.post(anonymousClass1);
        return Unit.INSTANCE;
    }
}
