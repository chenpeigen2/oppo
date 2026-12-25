package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MediaViewModel mediaViewModel = this.f$0;
                MediaSessionModel mediaSessionModel = (MediaSessionModel) this.f$1;
                MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
                MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15();
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15.f$0 = mediaViewModel;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15.f$1 = mediaSessionModel;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15.f$2 = (Expandable) obj;
                VarHandle.storeStoreFence();
                mediaFalsingSystem.runIfNotFalseTap(2, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda15);
                break;
            default:
                MediaViewModel mediaViewModel2 = this.f$0;
                MediaOutputDeviceModel mediaOutputDeviceModel = (MediaOutputDeviceModel) this.f$1;
                MediaFalsingSystem mediaFalsingSystem2 = mediaViewModel2.falsingSystem;
                MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1(1);
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1.f$0 = mediaOutputDeviceModel;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1.f$1 = (Expandable) obj;
                VarHandle.storeStoreFence();
                mediaFalsingSystem2.runIfNotFalseTap(2, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1);
                break;
        }
        return Unit.INSTANCE;
    }
}
