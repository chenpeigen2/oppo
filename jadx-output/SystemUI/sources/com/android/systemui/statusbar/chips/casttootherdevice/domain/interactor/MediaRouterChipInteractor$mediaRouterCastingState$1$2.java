package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaRouterChipInteractor$mediaRouterCastingState$1$2 implements Function1 {
    public static final MediaRouterChipInteractor$mediaRouterCastingState$1$2 INSTANCE = new MediaRouterChipInteractor$mediaRouterCastingState$1$2(0);
    public static final MediaRouterChipInteractor$mediaRouterCastingState$1$2 INSTANCE$1 = new MediaRouterChipInteractor$mediaRouterCastingState$1$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaRouterChipInteractor$mediaRouterCastingState$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("State: Casting(", ((LogMessage) obj).getStr1(), ")");
            default:
                return "State: DoingNothing";
        }
    }
}
