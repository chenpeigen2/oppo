package com.android.systemui.qs.panels.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaInRowInLandscapeViewModel f$0;
    public /* synthetic */ MediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.f$0;
        mediaInRowInLandscapeViewModel.mediaHostStatesManager.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
