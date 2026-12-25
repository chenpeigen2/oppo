package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.State;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        return ((ModeTileViewModel) ((List) state.getValue()).get(((Integer) obj).intValue())).getId();
    }
}
