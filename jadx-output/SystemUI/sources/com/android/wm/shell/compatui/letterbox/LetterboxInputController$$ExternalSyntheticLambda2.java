package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LetterboxInputController$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ LetterboxInputController f$0;
    public /* synthetic */ LetterboxKey f$1;
    public /* synthetic */ WindowContainerToken f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return LetterboxInputController.createLetterboxSurface$lambda$1(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, ((Integer) obj).intValue(), (Map) obj2);
    }
}
