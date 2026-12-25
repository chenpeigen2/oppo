package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaViewModel mediaViewModel = this.f$0;
        boolean z = this.f$1;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = this.f$2;
        int i = this.f$3;
        MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16();
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16.f$0 = z;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16.f$1 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16.f$2 = mediaInteractorImpl$toMediaSessionModel$1;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16.f$3 = (Expandable) obj;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16.f$4 = i;
        VarHandle.storeStoreFence();
        mediaFalsingSystem.runIfNotFalseTap(1, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda16);
        return Unit.INSTANCE;
    }
}
