package com.android.settingslib.notification.modes;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.base.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenIcon.Key f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ZenIcon.Key key = this.f$1;
        switch (i) {
            case 0:
                Drawable drawable = (Drawable) obj;
                drawable.getClass();
                return new ZenIcon(key, drawable);
            default:
                Log.e("ZenIconLoader", "Error while loading mode icon " + key, (Exception) obj);
                return null;
        }
    }
}
