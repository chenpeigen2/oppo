package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRuleEditKt$$ExternalSyntheticLambda15 implements Function3 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-566510061, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.SaveRuleButton.<anonymous> (NotificationRuleEdit.kt:221)");
            }
            if (z) {
                i = -1974675788;
                i2 = R.string.notification_rules_create_new_rule;
            } else {
                i = -1974579564;
                i2 = R.string.notification_rules_confirm_changes;
            }
            TextKt.m1734TextNvy7gAk(SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composer, i, i2, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
