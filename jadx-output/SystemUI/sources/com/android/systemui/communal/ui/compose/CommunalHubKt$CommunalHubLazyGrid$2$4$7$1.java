package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$7$1 implements Function0 {
    public /* synthetic */ State $draggingPlaceHolderAlpha$delegate;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((Number) ((MutableState) this.$draggingPlaceHolderAlpha$delegate).getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) ((MutableState) this.$draggingPlaceHolderAlpha$delegate).getValue()).floatValue());
            default:
                return Float.valueOf(((Number) this.$draggingPlaceHolderAlpha$delegate.getValue()).floatValue());
        }
    }
}
