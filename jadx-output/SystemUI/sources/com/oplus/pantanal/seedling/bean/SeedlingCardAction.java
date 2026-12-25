package com.oplus.pantanal.seedling.bean;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingCardAction {
    public static final Companion Companion = new Companion();
    public static final String LIFE_CIRCLE_KEY = "life_circle";
    public final int action;
    private final Map<String, String> param;
    private final String widgetCode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SeedlingCardAction(String str, int i, Map<String, String> map) {
        this.widgetCode = str;
        this.action = i;
        this.param = map;
    }

    public final String component1() {
        return this.widgetCode;
    }

    public final Map<String, String> component3() {
        return this.param;
    }

    public final SeedlingCardAction copy(String str, int i, Map<String, String> map) {
        return new SeedlingCardAction(str, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingCardAction)) {
            return false;
        }
        SeedlingCardAction seedlingCardAction = (SeedlingCardAction) obj;
        return Intrinsics.areEqual(this.widgetCode, seedlingCardAction.widgetCode) && this.action == seedlingCardAction.action && Intrinsics.areEqual(this.param, seedlingCardAction.param);
    }

    public final int getAction() {
        return this.action;
    }

    public final Map<String, String> getParam() {
        return this.param;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.action, this.widgetCode.hashCode() * 31, 31);
        Map<String, String> map = this.param;
        return iM + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        String str = this.widgetCode;
        Map<String, String> map = this.param;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.action, "SeedlingCardAction(widgetCode=", str, ", action=", ", param=");
        sbM4621m.append(map);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }
}
