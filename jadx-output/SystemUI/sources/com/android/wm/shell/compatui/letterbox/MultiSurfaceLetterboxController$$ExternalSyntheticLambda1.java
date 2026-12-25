package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MultiSurfaceLetterboxController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiSurfaceLetterboxController f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ MultiSurfaceLetterboxController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return MultiSurfaceLetterboxController.createLetterboxSurface$lambda$0(this.f$0, this.f$1, (SurfaceControl) this.f$2, (LetterboxKey) this.f$3, (String) obj);
            default:
                return MultiSurfaceLetterboxController.updateLetterboxSurfaceBounds$lambda$6(this.f$0, this.f$1, (Rect) this.f$2, (Rect) this.f$3, (LetterboxSurfaces) obj);
        }
    }
}
