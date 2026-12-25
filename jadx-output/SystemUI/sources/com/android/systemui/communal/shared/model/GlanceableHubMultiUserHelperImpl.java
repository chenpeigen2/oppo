package com.android.systemui.communal.shared.model;

import android.os.UserHandle;
import android.os.UserManager;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubMultiUserHelperImpl implements GlanceableHubMultiUserHelper {
    private final UserHandle userHandle;

    public GlanceableHubMultiUserHelperImpl(UserHandle userHandle) {
        this.userHandle = userHandle;
    }

    public final void assertNotInHeadlessSystemUser() {
        if (getGlanceableHubHsumFlagEnabled() && isInHeadlessSystemUser()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        }
    }

    @Override // com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper
    public boolean getGlanceableHubHsumFlagEnabled() {
        return false;
    }

    public final boolean isInHeadlessSystemUser() {
        return UserManager.isHeadlessSystemUserMode() && this.userHandle.isSystem();
    }

    public final boolean isSystemUser() {
        return this.userHandle.isSystem();
    }
}
