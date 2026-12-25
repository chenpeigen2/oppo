package com.android.systemui.media.remedia.domain.interactor;

import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaInteractorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaAction f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaAction mediaAction = this.f$0;
        MediaInteractorImpl.Companion companion = MediaInteractorImpl.Companion;
        Runnable action = mediaAction.getAction();
        if (action != null) {
            action.run();
        }
        return Unit.INSTANCE;
    }
}
