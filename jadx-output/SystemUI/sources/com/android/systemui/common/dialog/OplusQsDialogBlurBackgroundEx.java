package com.android.systemui.common.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusQsDialogBlurBackgroundEx {
    public static /* synthetic */ Drawable provideBlurBackground$default(OplusQsDialogBlurBackgroundEx oplusQsDialogBlurBackgroundEx, View view, Drawable drawable, Integer num, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        return oplusQsDialogBlurBackgroundEx.provideBlurBackground(view, drawable, num, null);
    }

    public boolean isSupportBlurMix(Context context) {
        return false;
    }

    public final Drawable provideBlurBackground(View view, Drawable drawable) {
        return provideBlurBackground$default(this, view, drawable, null, 12);
    }

    public Drawable providePrivacyBackground(View view, Drawable drawable) {
        return null;
    }

    public final Drawable provideBlurBackground(View view, Drawable drawable, Integer num) {
        return provideBlurBackground$default(this, view, drawable, num, 8);
    }

    public Drawable provideBlurBackground(View view, Drawable drawable, Integer num, Float f) {
        return null;
    }
}
