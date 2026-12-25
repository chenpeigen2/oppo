package com.android.systemui.screenshot;

import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda3 implements Supplier {
    public /* synthetic */ TakeScreenshotService f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.mContext.getString(R.string.screenshot_blocked_by_admin);
    }
}
