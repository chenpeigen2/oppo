package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MediaViewModel f$1;
    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1 f$2;
    public /* synthetic */ Expandable f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        MediaViewModel mediaViewModel = this.f$1;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = this.f$2;
        Expandable expandable = this.f$3;
        int i = this.f$4;
        if (z) {
            mediaViewModel.getMediaUiEventLogger().logTapContentView(mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
            mediaInteractorImpl$toMediaSessionModel$1.getOnClick().invoke(expandable);
        } else {
            mediaViewModel.onCardSelected(i);
        }
        return Unit.INSTANCE;
    }
}
