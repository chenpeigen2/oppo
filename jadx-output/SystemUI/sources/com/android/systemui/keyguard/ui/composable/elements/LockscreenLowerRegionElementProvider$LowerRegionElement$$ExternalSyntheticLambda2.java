package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.compose.animation.scene.Key;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenLowerRegionElementProvider.LowerRegionElement f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ Key f$2;
    public /* synthetic */ LockscreenLowerRegionViewModel f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenLowerRegionElementProvider.LowerRegionElement lowerRegionElement = this.f$0;
                LockscreenScope lockscreenScope = this.f$1;
                Key key = this.f$2;
                LockscreenLowerRegionViewModel lockscreenLowerRegionViewModel = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                lowerRegionElement.ShortcutElement(lockscreenScope, key, lockscreenLowerRegionViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                LockscreenLowerRegionElementProvider.LowerRegionElement lowerRegionElement2 = this.f$0;
                LockscreenScope lockscreenScope2 = this.f$1;
                Key key2 = this.f$2;
                LockscreenLowerRegionViewModel lockscreenLowerRegionViewModel2 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                lowerRegionElement2.ShortcutElement(lockscreenScope2, key2, lockscreenLowerRegionViewModel2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
