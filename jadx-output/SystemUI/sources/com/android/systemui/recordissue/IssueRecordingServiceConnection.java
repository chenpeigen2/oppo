package com.android.systemui.recordissue;

import android.content.Intent;
import com.android.systemui.settings.UserContextProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingServiceConnection extends UserAwareConnection {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Provider {
        private final UserContextProvider userContextProvider;

        public Provider(UserContextProvider userContextProvider) {
            this.userContextProvider = userContextProvider;
        }

        public final IssueRecordingServiceConnection create() {
            return new IssueRecordingServiceConnection(this.userContextProvider);
        }
    }

    public IssueRecordingServiceConnection(UserContextProvider userContextProvider) {
        super(userContextProvider, new Intent().setClassName("com.android.systemui", IssueRecordingService.class.getName()));
    }
}
