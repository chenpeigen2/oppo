package com.android.compose.animation;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.animation.ComposableControllerFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ ComposableControllerFactory f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ String f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = this.f$0;
        Shape shape = this.f$1;
        Modifier modifier = this.f$2;
        long j2 = this.f$3;
        BorderStroke borderStroke = this.f$4;
        Function1 function1 = this.f$5;
        String str = this.f$6;
        MutableInteractionSource mutableInteractionSource = this.f$7;
        boolean z = this.f$8;
        boolean z2 = this.f$9;
        ComposableControllerFactory composableControllerFactory = this.f$10;
        Function3 function3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        ExpandableKt.m4851Expandabledu11N4(j, shape, modifier, j2, borderStroke, function1, str, mutableInteractionSource, z, z2, composableControllerFactory, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
