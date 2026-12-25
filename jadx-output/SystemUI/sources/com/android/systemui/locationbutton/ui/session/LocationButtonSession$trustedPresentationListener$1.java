package com.android.systemui.locationbutton.ui.session;

import android.util.Slog;
import com.android.systemui.recordissue.IssueRecordingState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonSession$trustedPresentationListener$1 implements Consumer {
    public /* synthetic */ LocationButtonSession this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        if (LocationButtonSession.DEBUG) {
            Slog.d("LocationButtonSession", "TPL callback for session " + this.this$0.sessionId + IssueRecordingState.TAG_TITLE_DELIMITER + bool);
        }
        LocationButtonSession locationButtonSession = this.this$0;
        bool.getClass();
        locationButtonSession.isButtonUiInTrustedState = bool.booleanValue();
    }
}
