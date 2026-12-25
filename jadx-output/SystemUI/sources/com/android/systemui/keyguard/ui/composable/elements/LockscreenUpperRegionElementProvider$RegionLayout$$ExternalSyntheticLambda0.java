package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.RegionLayout f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                regionLayout.MediaCarousel(lockscreenScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout2 = this.f$0;
                LockscreenScope<? extends ContentScope> lockscreenScope2 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).getClass();
                regionLayout2.AODNotifications(lockscreenScope2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                Modifier modifier3 = this.f$2;
                LockscreenUpperRegionElementProvider.RegionLayout regionLayout3 = this.f$0;
                LockscreenScope lockscreenScope3 = this.f$1;
                int i5 = this.f$3;
                int i6 = this.f$4;
                ((Integer) obj2).intValue();
                LockscreenUpperRegionElementProvider.RegionLayout.ComposeDefaultImpls.Layout$default(modifier3, regionLayout3, lockscreenScope3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
