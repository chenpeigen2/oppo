package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.statusbar.notification.emptyshade.ui.shared.model.IconMessageModel;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda2 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.show_icon_in_empty_shade to be enabled.");
        return FlowKt.flowOf(new IconMessageModel(new Icon.Resource(R.drawable.ic_error_outline, null), "Something went wrong"));
    }
}
