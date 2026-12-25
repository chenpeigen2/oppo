package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MediaViewModel mediaViewModel = (MediaViewModel) this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                mediaViewModel.getMediaUiEventLogger().logLongPressOpen(mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
                mediaViewModel.interactor.setIsGutsVisible(true);
                break;
            default:
                MediaOutputDeviceModel mediaOutputDeviceModel = (MediaOutputDeviceModel) this.f$0;
                mediaOutputDeviceModel.getOnClick().invoke((Expandable) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
