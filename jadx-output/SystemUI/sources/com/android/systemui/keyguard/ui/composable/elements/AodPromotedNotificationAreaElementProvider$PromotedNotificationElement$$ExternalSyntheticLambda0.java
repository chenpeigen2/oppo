package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AodPromotedNotificationAreaElementProvider.PromotedNotificationElement f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AodPromotedNotificationAreaElementProvider.PromotedNotificationElement promotedNotificationElement = this.f$0;
        LockscreenScope<? extends ElementContentScope> lockscreenScope = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        promotedNotificationElement.LockscreenElement(lockscreenScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
