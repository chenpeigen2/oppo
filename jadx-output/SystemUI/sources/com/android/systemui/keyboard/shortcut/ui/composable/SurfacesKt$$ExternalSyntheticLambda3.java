package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SurfacesKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ BorderStroke f$10;
    public /* synthetic */ String f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ long f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ IconSource f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        Modifier modifier = this.f$3;
        Shape shape = this.f$4;
        IconSource iconSource = this.f$5;
        String str = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        boolean z = this.f$9;
        BorderStroke borderStroke = this.f$10;
        String str2 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        SurfacesKt.m5926ShortcutHelperButton01TuoB8(function0, j, j2, modifier, shape, iconSource, str, f, f2, z, borderStroke, str2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
