package com.android.systemui.theme;

import android.content.res.Resources;
import java.util.function.Consumer;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ ThemeOverlayController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws JSONException, Resources.NotFoundException {
        this.f$0.reevaluateSystemThemeImmediate(((Boolean) obj).booleanValue());
    }
}
