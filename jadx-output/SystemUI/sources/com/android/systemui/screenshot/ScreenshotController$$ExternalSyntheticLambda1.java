package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.UserHandle;
import android.view.ScrollCaptureResponse;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenshotController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotController f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ UserHandle f$2;

    public /* synthetic */ ScreenshotController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ScreenshotController.$r8$lambda$gp6JhfydWoE6bvPTD9UquAKsz9Y(this.f$0, (UUID) this.f$1, this.f$2, (ScrollCaptureResponse) obj);
            default:
                return ScreenshotController.$r8$lambda$iLR_C0dxvOZ32xLpry0Te3WqytE((Uri) obj, this.f$2, (ScrollCaptureResponse) this.f$1, this.f$0);
        }
    }
}
