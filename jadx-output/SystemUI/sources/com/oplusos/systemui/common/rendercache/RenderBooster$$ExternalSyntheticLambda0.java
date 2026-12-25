package com.oplusos.systemui.common.rendercache;

import android.view.View;
import android.widget.TextView;
import com.oplusos.systemui.common.rendercache.RenderBooster;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class RenderBooster$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RenderBooster.Companion companion = RenderBooster.Companion;
        return Boolean.valueOf(((View) obj) instanceof TextView);
    }
}
