package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$scrimManagerCallback$1;
import com.android.systemui.ambient.touch.scrim.ScrimManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrimManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ ScrimManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ScrimController scrimController = this.f$0.mCurrentController;
        BouncerSwipeTouchHandler bouncerSwipeTouchHandler = ((BouncerSwipeTouchHandler$scrimManagerCallback$1) ((ScrimManager.Callback) obj)).this$0;
        ScrimController scrimController2 = bouncerSwipeTouchHandler.currentScrimController;
        if (scrimController2 != null) {
            scrimController2.reset();
        }
        bouncerSwipeTouchHandler.currentScrimController = scrimController;
    }
}
