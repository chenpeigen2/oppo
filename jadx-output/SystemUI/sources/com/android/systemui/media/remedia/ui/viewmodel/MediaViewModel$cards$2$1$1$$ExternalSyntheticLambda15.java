package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15 implements Function0 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaSessionModel f$1;
    public /* synthetic */ Expandable f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaViewModel mediaViewModel = this.f$0;
        MediaSessionModel mediaSessionModel = this.f$1;
        Expandable expandable = this.f$2;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
        mediaViewModel.getMediaUiEventLogger().logOpenOutputSwitcher(mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
        mediaInteractorImpl$toMediaSessionModel$1.getOutputDevice().getOnClick().invoke(expandable);
        return Unit.INSTANCE;
    }
}
