package com.android.wm.shell.shared.compat;

import com.android.wm.shell.shared.compat.SurfaceTransition;
import java.util.function.IntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0 implements IntFunction {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        switch (this.$r8$classId) {
            case 0:
                return SurfaceTransition.ParamsShell.lambda$new$0(i);
            case 1:
                return SurfaceTransition.ParamsLegacy.lambda$new$0(i);
            case 2:
                return SurfaceTransition.ParamsLegacy.lambda$new$1(i);
            case 3:
                return SurfaceTransition.ParamsLegacy.lambda$new$2(i);
            case 4:
                return SurfaceTransition.ParamsShell.lambda$new$1(i);
            default:
                return SurfaceTransition.ParamsShell.lambda$new$2(i);
        }
    }
}
