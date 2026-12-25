package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenElement f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ClockRegionElementProvider.LargeClockRegionElement largeClockRegionElement = (ClockRegionElementProvider.LargeClockRegionElement) this.f$0;
                LockscreenScope<? extends ElementContentScope> lockscreenScope = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                largeClockRegionElement.LockscreenElement(lockscreenScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ClockRegionElementProvider.SmallClockRegionElement smallClockRegionElement = (ClockRegionElementProvider.SmallClockRegionElement) this.f$0;
                LockscreenScope<? extends ElementContentScope> lockscreenScope2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                smallClockRegionElement.LockscreenElement(lockscreenScope2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
