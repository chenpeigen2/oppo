package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaButton;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda20 implements Predicate {
    public /* synthetic */ MediaButton f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        MediaButton mediaButton = this.f$0;
        Integer num = (Integer) obj;
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        if (mediaButton.getActionById(num.intValue()) != null) {
            return true;
        }
        if (num.intValue() == R.id.actionPrev && mediaButton.getReservePrev()) {
            return true;
        }
        return num.intValue() == R.id.actionNext && mediaButton.getReserveNext();
    }
}
