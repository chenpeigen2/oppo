package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        Expandable expandable = this.f$1;
        State state = this.f$2;
        ShortcutElementProvider$$ExternalSyntheticLambda7 shortcutElementProvider$$ExternalSyntheticLambda7 = new ShortcutElementProvider$$ExternalSyntheticLambda7(2);
        shortcutElementProvider$$ExternalSyntheticLambda7.f$2 = shortcutElementProvider;
        shortcutElementProvider$$ExternalSyntheticLambda7.f$0 = expandable;
        shortcutElementProvider$$ExternalSyntheticLambda7.f$1 = state;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick((SemanticsPropertyReceiver) obj, null, shortcutElementProvider$$ExternalSyntheticLambda7);
        return Unit.INSTANCE;
    }
}
