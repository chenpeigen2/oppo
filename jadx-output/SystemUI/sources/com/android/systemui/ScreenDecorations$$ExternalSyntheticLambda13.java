package com.android.systemui;

import com.android.systemui.decor.ScreenDecorCommand;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda13 implements Function0 {
    public /* synthetic */ ScreenDecorations f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenDecorations screenDecorations = this.f$0;
        boolean z = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
        return new ScreenDecorCommand(screenDecorations.mScreenDecorCommandCallback);
    }
}
