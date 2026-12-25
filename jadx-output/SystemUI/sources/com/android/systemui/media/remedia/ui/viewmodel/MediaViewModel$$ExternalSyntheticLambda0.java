package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                ((MediaViewModel) obj).interactor.setIsGutsVisible(false);
                break;
            case 6:
                ((MediaViewModel) obj).interactor.setIsGutsVisible(false);
                break;
            case 7:
                MediaViewModel mediaViewModel = (MediaViewModel) obj;
                MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
                MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(5);
                mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
                VarHandle.storeStoreFence();
                mediaFalsingSystem.runIfNotFalseTap(1, mediaViewModel$$ExternalSyntheticLambda0);
                break;
            case 8:
                MediaViewModel mediaViewModel2 = (MediaViewModel) obj;
                MediaFalsingSystem mediaFalsingSystem2 = mediaViewModel2.falsingSystem;
                MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda02 = new MediaViewModel$$ExternalSyntheticLambda0(6);
                mediaViewModel$$ExternalSyntheticLambda02.f$0 = mediaViewModel2;
                VarHandle.storeStoreFence();
                mediaFalsingSystem2.runIfNotFalseTap(1, mediaViewModel$$ExternalSyntheticLambda02);
                break;
            case 9:
                ((MediaViewModel) obj).interactor.setIsGutsVisible(false);
                break;
            default:
                ((MediaInteractorImpl$toMediaSessionModel$1) ((MediaSessionModel) obj)).getOutputDevice().getOnClick().invoke(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
