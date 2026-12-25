package com.android.systemui.utils;

import android.app.IUriGrantsManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.UserHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SafeIconLoader {
    private final Context applicationContext;
    private final IUriGrantsManager iUriGrantsManager;
    private final String packageName;
    private final Context serviceContext;
    public final int serviceUid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        SafeIconLoader create(int i, String str, int i2);
    }

    public SafeIconLoader(int i, String str, int i2, Context context, IUriGrantsManager iUriGrantsManager) {
        this.serviceUid = i;
        this.packageName = str;
        this.applicationContext = context;
        this.iUriGrantsManager = iUriGrantsManager;
        this.serviceContext = context.createPackageContextAsUser(str, 0, UserHandle.of(i2));
    }

    public final Drawable load(Icon icon) {
        return icon.loadDrawableCheckingUriGrant(this.serviceContext, this.iUriGrantsManager, this.serviceUid, this.packageName);
    }
}
