package com.android.systemui.theme;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ ThemeOverlayController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        this.f$0.reevaluateSystemTheme(((Boolean) obj).booleanValue());
        return null;
    }
}
