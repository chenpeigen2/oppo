package com.android.systemui.statusbar.notification.promoted;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AODPromotedNotificationViewModel.Factory f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ AODPromotedNotificationKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                AODPromotedNotificationViewModel.Factory factory = this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).intValue();
                AODPromotedNotificationKt.AODPromotedNotification(factory, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                AODPromotedNotificationViewModel.Factory factory2 = this.f$0;
                Modifier modifier2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).intValue();
                AODPromotedNotificationKt.AODPromotedNotification(factory2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            case 2:
                AODPromotedNotificationViewModel.Factory factory3 = this.f$0;
                Modifier modifier3 = this.f$1;
                int i5 = this.f$2;
                int i6 = this.f$3;
                ((Integer) obj2).intValue();
                AODPromotedNotificationKt.AODPromotedNotification(factory3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
            default:
                AODPromotedNotificationViewModel.Factory factory4 = this.f$0;
                Modifier modifier4 = this.f$1;
                int i7 = this.f$2;
                int i8 = this.f$3;
                ((Integer) obj2).intValue();
                AODPromotedNotificationKt.AODPromotedNotification(factory4, modifier4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), i8);
                break;
        }
        return Unit.INSTANCE;
    }
}
