package com.android.systemui.statusbar.policy.ui.dialog;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsProperties_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialog systemUIDialog = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        ModesDialogDelegate.Companion companion = ModesDialogDelegate.Companion;
        SemanticsProperties_androidKt.setTestTagsAsResourceId(semanticsPropertyReceiver, true);
        SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, systemUIDialog.getContext().getString(R.string.accessibility_desc_quick_settings));
        return Unit.INSTANCE;
    }
}
