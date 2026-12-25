package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda49 implements Function1 {
    public /* synthetic */ MediaNavigationViewModel f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 onScrubChange;
        MediaNavigationViewModel mediaNavigationViewModel = this.f$0;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$2;
        Float f = (Float) obj;
        f.getClass();
        if ((!((Boolean) mutableState.getValue()).booleanValue() || ((Boolean) mutableState2.getValue()).booleanValue()) && (onScrubChange = ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).getOnScrubChange()) != null) {
            onScrubChange.invoke(f);
        }
        return Unit.INSTANCE;
    }
}
