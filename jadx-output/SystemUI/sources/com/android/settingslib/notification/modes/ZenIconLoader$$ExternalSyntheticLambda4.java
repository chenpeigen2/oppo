package com.android.settingslib.notification.modes;

import android.graphics.drawable.Drawable;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.base.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ ZenIconLoader f$0;
    public /* synthetic */ ZenIcon.Key f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        ZenIconLoader zenIconLoader = this.f$0;
        ZenIcon.Key key = this.f$1;
        Drawable drawable = (Drawable) obj;
        synchronized (zenIconLoader.mCache) {
            zenIconLoader.mCache.put(key, drawable != null ? drawable : ZenIconLoader.MISSING);
        }
        return drawable;
    }
}
