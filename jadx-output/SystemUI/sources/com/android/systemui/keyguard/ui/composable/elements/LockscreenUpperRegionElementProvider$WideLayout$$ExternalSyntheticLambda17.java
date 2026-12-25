package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                LockscreenScope lockscreenScope = (LockscreenScope) this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout.LargeClockEnd_NotifsStart_MediaStart(lockscreenScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout2 = this.f$0;
                LockscreenScope lockscreenScope2 = (LockscreenScope) this.f$1;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout2.LargeClockStart_NotifsEnd_MediaEnd(lockscreenScope2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout3 = this.f$0;
                LockscreenScope lockscreenScope3 = (LockscreenScope) this.f$1;
                Modifier modifier3 = this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout3.SmallClockStart_NotifsStart_MediaStart(lockscreenScope3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout4 = this.f$0;
                LockscreenScope lockscreenScope4 = (LockscreenScope) this.f$1;
                Modifier modifier4 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout4.SmallClockStart_NotifsEnd_MediaStart(lockscreenScope4, modifier4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
            case 4:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout5 = this.f$0;
                LockscreenScope lockscreenScope5 = (LockscreenScope) this.f$1;
                Modifier modifier5 = this.f$2;
                int i5 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout5.LargeClockStart_NotifsEnd(lockscreenScope5, modifier5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
                break;
            case 5:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout6 = this.f$0;
                LockscreenScope lockscreenScope6 = (LockscreenScope) this.f$1;
                Modifier modifier6 = this.f$2;
                int i6 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout6.SmallClockStart_NotifsEnd_MediaEnd(lockscreenScope6, modifier6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout7 = this.f$0;
                Modifier modifier7 = this.f$2;
                Function3 function3 = (Function3) this.f$1;
                int i7 = this.f$3;
                ((Integer) obj2).getClass();
                wideLayout7.TwoColumn(modifier7, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
