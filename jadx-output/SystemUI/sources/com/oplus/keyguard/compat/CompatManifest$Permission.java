package com.oplus.keyguard.compat;

import com.oplus.wrapper.Manifest;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatManifest$Permission {
    public static final CompatManifest$Permission INSTANCE = new CompatManifest$Permission();
    public static final String INTERACT_ACROSS_USERS_FULL;

    static {
        String str = Manifest.Permission.INTERACT_ACROSS_USERS;
        INTERACT_ACROSS_USERS_FULL = Manifest.Permission.INTERACT_ACROSS_USERS_FULL;
    }
}
