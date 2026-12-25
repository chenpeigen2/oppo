package com.oplus.systemui.notification.envelope.settings;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EnvelopeSoundObserver extends AbstractObserver {
    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "envelope_notice_sound_enable";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final Uri getUri(Context context) {
        return MultiUserContentHelper.getSecureUri(getKey());
    }
}
