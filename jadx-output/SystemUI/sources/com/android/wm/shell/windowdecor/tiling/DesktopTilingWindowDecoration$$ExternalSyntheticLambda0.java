package com.android.wm.shell.windowdecor.tiling;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTilingWindowDecoration f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DesktopTilingWindowDecoration.removeTaskIfTiled$lambda$8(this.f$0, this.f$1);
            default:
                return DesktopTilingWindowDecoration.removeTaskIfTiled$lambda$9(this.f$0, this.f$1);
        }
    }
}
