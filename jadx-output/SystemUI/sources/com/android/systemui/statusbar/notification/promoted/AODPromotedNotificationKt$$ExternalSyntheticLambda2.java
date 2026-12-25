package com.android.systemui.statusbar.notification.promoted;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ PromotedNotificationContentModel f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        PromotedNotificationContentModel promotedNotificationContentModel = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$3;
        Modifier modifier = this.f$4;
        Function0 function03 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        AODPromotedNotificationKt.AODPromotedNotificationView(function1, promotedNotificationContentModel, function0, function02, modifier, function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
