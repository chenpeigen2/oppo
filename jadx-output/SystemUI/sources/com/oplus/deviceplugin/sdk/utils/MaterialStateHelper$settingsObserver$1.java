package com.oplus.deviceplugin.sdk.utils;

import android.database.ContentObserver;
import android.net.Uri;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MaterialStateHelper$settingsObserver$1 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        MaterialStateHelper.access$onSettingsChanged(MaterialStateHelper.INSTANCE);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        MaterialStateHelper.access$onSettingsChanged(MaterialStateHelper.INSTANCE);
    }
}
