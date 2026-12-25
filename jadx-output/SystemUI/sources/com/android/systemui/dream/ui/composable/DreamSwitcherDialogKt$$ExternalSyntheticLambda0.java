package com.android.systemui.dream.ui.composable;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DreamSwitcherDialogKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setPaneTitle((SemanticsPropertyReceiver) obj, (String) obj2);
                break;
            case 1:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, (String) obj2);
                break;
            default:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                CharSequence title = ((DreamItemUiModel) obj2).getTitle();
                if (title != null) {
                    SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, title.toString());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
