package com.oplus.systemui.media.controls.pipeline;

import android.service.notification.StatusBarNotification;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaDataManagerExImpl$needUpdateFavorite$1 implements Callable {
    public /* synthetic */ Object $oldData;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusMediaDataManagerExImpl$needUpdateFavorite$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                MediaButton semanticActions = ((MediaData) this.$oldData).getSemanticActions();
                return "needUpdateFavorite: semanticActions not userRating." + (semanticActions != null ? semanticActions.getCustom0() : null);
            case 1:
                return ConstraintSet$$ExternalSyntheticOutline0.m(((StatusBarNotification) this.$oldData).getUser().getIdentifier(), "debug: onNotificationAdded pkg=", ((StatusBarNotification) this.$oldData).getPackageName(), ",userid=", " token changed");
            default:
                return "debug: onMediaPlayerDataInfoChanged playerInfo:" + ((List) this.$oldData);
        }
    }
}
