package com.android.wm.shell.compatui.api;

import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatUILayout {
    private final int layoutParamFlags;
    private final Function4 positionFactory;
    private final Function4 sizeFactory;
    private final Function4 viewBinder;
    private final Function3 viewBuilder;
    private final Function0 viewReleaser;
    private final int zOrder;

    public /* synthetic */ CompatUILayout(int i, int i2, Function3 function3, Function4 function4, Function4 function42, Function4 function43, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 40 : i2, function3, (i3 & 8) != 0 ? new CompatUILayout$$ExternalSyntheticLambda0() : function4, (i3 & 16) != 0 ? null : function42, (i3 & 32) != 0 ? CompatUISpecKt.getMeasureSizeFactory() : function43, (i3 & 64) != 0 ? new CompatUILayout$$ExternalSyntheticLambda1() : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(View view, CompatUIInfo compatUIInfo, CompatUISharedState compatUISharedState, CompatUIComponentState compatUIComponentState) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ CompatUILayout copy$default(CompatUILayout compatUILayout, int i, int i2, Function3 function3, Function4 function4, Function4 function42, Function4 function43, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = compatUILayout.zOrder;
        }
        if ((i3 & 2) != 0) {
            i2 = compatUILayout.layoutParamFlags;
        }
        if ((i3 & 4) != 0) {
            function3 = compatUILayout.viewBuilder;
        }
        if ((i3 & 8) != 0) {
            function4 = compatUILayout.viewBinder;
        }
        if ((i3 & 16) != 0) {
            function42 = compatUILayout.positionFactory;
        }
        if ((i3 & 32) != 0) {
            function43 = compatUILayout.sizeFactory;
        }
        if ((i3 & 64) != 0) {
            function0 = compatUILayout.viewReleaser;
        }
        Function4 function44 = function43;
        Function0 function02 = function0;
        Function4 function45 = function42;
        Function3 function32 = function3;
        return compatUILayout.copy(i, i2, function32, function4, function45, function44, function02);
    }

    public final int component1() {
        return this.zOrder;
    }

    public final int component2() {
        return this.layoutParamFlags;
    }

    public final Function3 component3() {
        return this.viewBuilder;
    }

    public final Function4 component4() {
        return this.viewBinder;
    }

    public final Function4 component5() {
        return this.positionFactory;
    }

    public final Function4 component6() {
        return this.sizeFactory;
    }

    public final Function0 component7() {
        return this.viewReleaser;
    }

    public final CompatUILayout copy(int i, int i2, Function3 function3, Function4 function4, Function4 function42, Function4 function43, Function0 function0) {
        return new CompatUILayout(i, i2, function3, function4, function42, function43, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompatUILayout)) {
            return false;
        }
        CompatUILayout compatUILayout = (CompatUILayout) obj;
        return this.zOrder == compatUILayout.zOrder && this.layoutParamFlags == compatUILayout.layoutParamFlags && Intrinsics.areEqual(this.viewBuilder, compatUILayout.viewBuilder) && Intrinsics.areEqual(this.viewBinder, compatUILayout.viewBinder) && Intrinsics.areEqual(this.positionFactory, compatUILayout.positionFactory) && Intrinsics.areEqual(this.sizeFactory, compatUILayout.sizeFactory) && Intrinsics.areEqual(this.viewReleaser, compatUILayout.viewReleaser);
    }

    public final int getLayoutParamFlags() {
        return this.layoutParamFlags;
    }

    public final Function4 getPositionFactory() {
        return this.positionFactory;
    }

    public final Function4 getSizeFactory() {
        return this.sizeFactory;
    }

    public final Function4 getViewBinder() {
        return this.viewBinder;
    }

    public final Function3 getViewBuilder() {
        return this.viewBuilder;
    }

    public final Function0 getViewReleaser() {
        return this.viewReleaser;
    }

    public final int getZOrder() {
        return this.zOrder;
    }

    public int hashCode() {
        int iHashCode = (this.viewBinder.hashCode() + ((this.viewBuilder.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.layoutParamFlags, Integer.hashCode(this.zOrder) * 31, 31)) * 31)) * 31;
        Function4 function4 = this.positionFactory;
        return this.viewReleaser.hashCode() + ((this.sizeFactory.hashCode() + ((iHashCode + (function4 == null ? 0 : function4.hashCode())) * 31)) * 31);
    }

    public String toString() {
        int i = this.zOrder;
        int i2 = this.layoutParamFlags;
        Function3 function3 = this.viewBuilder;
        Function4 function4 = this.viewBinder;
        Function4 function42 = this.positionFactory;
        Function4 function43 = this.sizeFactory;
        Function0 function0 = this.viewReleaser;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CompatUILayout(zOrder=", i, i2, ", layoutParamFlags=", ", viewBuilder=");
        sbM.append(function3);
        sbM.append(", viewBinder=");
        sbM.append(function4);
        sbM.append(", positionFactory=");
        sbM.append(function42);
        sbM.append(", sizeFactory=");
        sbM.append(function43);
        sbM.append(", viewReleaser=");
        sbM.append(function0);
        sbM.append(")");
        return sbM.toString();
    }

    public CompatUILayout(int i, int i2, Function3 function3, Function4 function4, Function4 function42, Function4 function43, Function0 function0) {
        this.zOrder = i;
        this.layoutParamFlags = i2;
        this.viewBuilder = function3;
        this.viewBinder = function4;
        this.positionFactory = function42;
        this.sizeFactory = function43;
        this.viewReleaser = function0;
    }
}
