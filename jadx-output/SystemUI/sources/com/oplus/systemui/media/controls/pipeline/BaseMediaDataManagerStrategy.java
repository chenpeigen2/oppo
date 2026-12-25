package com.oplus.systemui.media.controls.pipeline;

import android.media.session.MediaController;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BaseMediaDataManagerStrategy {
    MediaButton createActionsFromState(String str, MediaData mediaData, MediaController mediaController);

    default MediaAction getHeartAction(MediaController mediaController, String str) {
        return null;
    }

    boolean onMatching(String str);
}
