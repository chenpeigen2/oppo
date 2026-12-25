package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda43 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ Modifier f$2;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda43(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                int i = QSFragmentCompose.$r8$clinit;
                this.f$0.QuickQuickSettingsElement(this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                int i2 = QSFragmentCompose.$r8$clinit;
                this.f$0.QuickSettingsElement(this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
