package com.android.settingslib.notification.modes;

import android.content.Context;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import com.android.settingslib.notification.modes.ZenIcon;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ ZenIcon.Key f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ZenIcon.Key key = this.f$0;
        Context context = this.f$1;
        boolean z = this.f$2;
        if (TextUtils.isEmpty(key.resPackage)) {
            return context.getDrawable(key.resId);
        }
        Drawable drawable = context.createPackageContext(key.resPackage, 0).getDrawable(key.resId);
        if (!z || !(drawable instanceof AdaptiveIconDrawable)) {
            return drawable;
        }
        AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
        return adaptiveIconDrawable.getMonochrome() != null ? new InsetDrawable(adaptiveIconDrawable.getMonochrome(), AdaptiveIconDrawable.getExtraInsetFraction() * (-2.0f)) : drawable;
    }
}
