package com.android.systemui;

import com.android.systemui.decor.DebugRoundedCornerModel;
import com.android.systemui.decor.ScreenDecorCommand;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda3 implements ScreenDecorCommand.Callback {
    public /* synthetic */ ScreenDecorations f$0;

    @Override // com.android.systemui.decor.ScreenDecorCommand.Callback
    public final void onExecute(ScreenDecorCommand screenDecorCommand, PrintWriter printWriter) {
        ScreenDecorations screenDecorations = this.f$0;
        DelayableExecutor delayableExecutor = screenDecorations.mExecutor;
        int i = 0;
        if (screenDecorCommand.getDebug() != null && !screenDecorCommand.getDebug().booleanValue()) {
            screenDecorations.setDebug(false);
            return;
        }
        int i2 = 1;
        screenDecorations.setDebug(true);
        if (screenDecorCommand.getColor() != null) {
            screenDecorations.mDebugColor = screenDecorCommand.getColor().intValue();
            ScreenDecorations$$ExternalSyntheticLambda7 screenDecorations$$ExternalSyntheticLambda7 = new ScreenDecorations$$ExternalSyntheticLambda7(i);
            screenDecorations$$ExternalSyntheticLambda7.f$0 = screenDecorations;
            screenDecorations$$ExternalSyntheticLambda7.f$1 = screenDecorCommand;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda7);
        }
        DebugRoundedCornerModel roundedCornerDebugModel = screenDecorCommand.getRoundedTop() != null ? screenDecorCommand.getRoundedTop().toRoundedCornerDebugModel() : null;
        DebugRoundedCornerModel roundedCornerDebugModel2 = screenDecorCommand.getRoundedBottom() != null ? screenDecorCommand.getRoundedBottom().toRoundedCornerDebugModel() : null;
        if (roundedCornerDebugModel != null || roundedCornerDebugModel2 != null) {
            screenDecorations.mDebugRoundedCornerDelegate.applyNewDebugCorners(roundedCornerDebugModel, roundedCornerDebugModel2);
            ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(4);
            screenDecorations$$ExternalSyntheticLambda1.f$0 = screenDecorations;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        }
        if (screenDecorCommand.getFaceAuthScreen() != null) {
            ScreenDecorations$$ExternalSyntheticLambda7 screenDecorations$$ExternalSyntheticLambda72 = new ScreenDecorations$$ExternalSyntheticLambda7(i2);
            screenDecorations$$ExternalSyntheticLambda72.f$0 = screenDecorations;
            screenDecorations$$ExternalSyntheticLambda72.f$1 = screenDecorCommand;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda72);
        }
    }
}
