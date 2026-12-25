package com.oplus.systemui.keyguard.pluginer;

import android.content.Context;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ForeignPackage {
    public final Context mForeignCtx;
    public final String mPackageName;
    public HashMap mTypefaces = null;

    public ForeignPackage(Context context, String str) {
        this.mPackageName = str;
        this.mForeignCtx = context.createPackageContext(str, 3);
    }

    public Context getContext() {
        return this.mForeignCtx;
    }

    public String getPackagename() {
        return this.mPackageName;
    }
}
