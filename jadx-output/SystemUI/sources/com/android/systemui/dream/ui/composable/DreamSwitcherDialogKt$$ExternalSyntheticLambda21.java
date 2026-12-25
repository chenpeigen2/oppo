package com.android.systemui.dream.ui.composable;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.dreams.ui.model.DreamItemUiModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda21 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function0 f$1;

    public /* synthetic */ DreamSwitcherDialogKt$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                DreamSwitcherDialogKt.DreamCard((DreamItemUiModel) this.f$0, this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                Function0 function0 = this.f$1;
                ((Integer) obj2).getClass();
                DreamSwitcherDialogKt.ScrollHintArrow((Modifier) this.f$0, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}
