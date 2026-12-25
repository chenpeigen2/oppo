package com.android.systemui.display.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DisplayStateInteractorImpl f$0;
    public /* synthetic */ DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayStateInteractorImpl displayStateInteractorImpl = this.f$0;
        displayStateInteractorImpl.screenSizeFoldProvider.unregisterCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
