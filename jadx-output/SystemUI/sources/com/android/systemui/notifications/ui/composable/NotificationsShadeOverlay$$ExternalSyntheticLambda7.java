package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ NotificationsShadeOverlay f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationsShadeOverlay notificationsShadeOverlay = this.f$0;
        ContentScope contentScope = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        notificationsShadeOverlay.Content(contentScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
