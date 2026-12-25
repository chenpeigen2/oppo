package com.android.systemui.statusbar.notification.collection.provider;

import android.content.Context;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SectionHeaderVisibilityProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SectionHeaderVisibility";
    public final boolean neverShowSectionHeaders;
    public boolean sectionHeadersVisible = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SectionHeaderVisibilityProvider(Context context) {
        this.neverShowSectionHeaders = context.getResources().getBoolean(R.bool.config_notification_never_show_section_headers);
    }

    public final boolean getNeverShowSectionHeaders() {
        return this.neverShowSectionHeaders;
    }

    public final boolean getSectionHeadersVisible() {
        return this.sectionHeadersVisible;
    }

    public final void setSectionHeadersVisible(boolean z) {
        if (this.sectionHeadersVisible != z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("sectionHeadersVisible=", "SectionHeaderVisibility-->", "SystemUi--Notification", z);
        }
        this.sectionHeadersVisible = z;
    }
}
