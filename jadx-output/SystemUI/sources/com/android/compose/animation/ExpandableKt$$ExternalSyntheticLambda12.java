package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.unit.Density;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ ViewGroupOverlay f$3;
    public /* synthetic */ ExpandableControllerImpl f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ View f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Density f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Expandable expandable = this.f$0;
        Function0 function0 = this.f$1;
        long j = this.f$2;
        ViewGroupOverlay viewGroupOverlay = this.f$3;
        ExpandableControllerImpl expandableControllerImpl = this.f$4;
        Function3 function3 = this.f$5;
        View view = this.f$6;
        Function1 function1 = this.f$7;
        Density density = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).getClass();
        ExpandableKt.m4850AnimatedContentInOverlayvzilyM(expandable, function0, j, viewGroupOverlay, expandableControllerImpl, function3, view, function1, density, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
