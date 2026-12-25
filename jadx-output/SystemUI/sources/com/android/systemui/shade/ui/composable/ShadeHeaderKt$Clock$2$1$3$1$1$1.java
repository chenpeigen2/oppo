package com.android.systemui.shade.ui.composable;

import android.view.View;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeaderKt$Clock$2$1$3$1$1$1 implements View.OnClickListener {
    public /* synthetic */ Object $onClick;
    public final /* synthetic */ int $r8$classId;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.$onClick).invoke();
                break;
            default:
                ((ShadeHeaderViewModel) this.$onClick).onShadeCarrierGroupClicked();
                break;
        }
    }
}
