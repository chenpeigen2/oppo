package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaSessionModel f$1;

    public /* synthetic */ MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2;
        int i2 = 1;
        switch (this.$r8$classId) {
            case 0:
                MediaViewModel mediaViewModel = this.f$0;
                MediaSessionModel mediaSessionModel = this.f$1;
                MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
                MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(i2);
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$0 = mediaViewModel;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$1 = mediaSessionModel;
                VarHandle.storeStoreFence();
                mediaFalsingSystem.runIfNotFalseTap(1, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2);
                break;
            case 1:
                MediaViewModel mediaViewModel2 = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                mediaViewModel2.getMediaUiEventLogger().logLongPressDismiss(mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
                mediaViewModel2.interactor.hide(mediaInteractorImpl$toMediaSessionModel$1.getKey(), 334L, true);
                mediaViewModel2.interactor.setIsGutsVisible(false);
                break;
            case 2:
                MediaViewModel mediaViewModel3 = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$12 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                mediaViewModel3.getMediaUiEventLogger().logLongPressSettings(mediaInteractorImpl$toMediaSessionModel$12.getUid(), mediaInteractorImpl$toMediaSessionModel$12.getPackageName(), mediaInteractorImpl$toMediaSessionModel$12.getKey());
                ((MediaInteractorImpl) mediaViewModel3.interactor).openMediaSettings();
                break;
            case 3:
                MediaViewModel mediaViewModel4 = this.f$0;
                MediaSessionModel mediaSessionModel2 = this.f$1;
                MediaFalsingSystem mediaFalsingSystem2 = mediaViewModel4.falsingSystem;
                MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(i);
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22.f$0 = mediaViewModel4;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22.f$1 = mediaSessionModel2;
                VarHandle.storeStoreFence();
                mediaFalsingSystem2.runIfNotFalseTap(1, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22);
                break;
            default:
                MediaViewModel mediaViewModel5 = this.f$0;
                MediaSessionModel mediaSessionModel3 = this.f$1;
                MediaFalsingSystem mediaFalsingSystem3 = mediaViewModel5.falsingSystem;
                MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(10);
                mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaSessionModel3;
                VarHandle.storeStoreFence();
                mediaFalsingSystem3.runIfNotFalseTap(2, mediaViewModel$$ExternalSyntheticLambda0);
                break;
        }
        return Unit.INSTANCE;
    }
}
