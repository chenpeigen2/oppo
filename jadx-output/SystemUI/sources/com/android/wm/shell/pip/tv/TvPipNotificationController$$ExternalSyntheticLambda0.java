package com.android.wm.shell.pip.tv;

import android.media.session.MediaSession;
import com.android.wm.shell.common.pip.PipMediaController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipNotificationController$$ExternalSyntheticLambda0 implements PipMediaController.TokenListener {
    public /* synthetic */ TvPipNotificationController f$0;

    @Override // com.android.wm.shell.common.pip.PipMediaController.TokenListener
    public final void onMediaSessionTokenChanged(MediaSession.Token token) {
        this.f$0.onMediaSessionTokenChanged(token);
    }
}
