package com.android.systemui.media.remedia.domain.interactor;

import android.app.PendingIntent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaInteractorImpl f$0;
    public /* synthetic */ MediaDataModel f$1;

    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MediaInteractorImpl.access$startOutputSwitcherClick(this.f$0, this.f$1, (Expandable) obj);
                break;
            default:
                MediaDataModel mediaDataModel = this.f$1;
                MediaInteractorImpl mediaInteractorImpl = this.f$0;
                Expandable expandable = (Expandable) obj;
                PendingIntent clickIntent = mediaDataModel.getClickIntent();
                if (clickIntent != null) {
                    mediaInteractorImpl.startClickIntent(expandable, clickIntent);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
