package com.android.systemui.shared.plugins;

import android.os.Build;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PluginEnvironment {
    public final boolean isDebugPropSet;
    public final boolean isDebuggable;
    public final boolean isEng;
    public final boolean isTestHarness;
    private final BuildVariant variant;

    public /* synthetic */ PluginEnvironment(int i, boolean z, boolean z2) {
        this(BuildVariant.Companion.getCURRENT(), Build.IS_DEBUGGABLE, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }

    public final BuildVariant component1() {
        return this.variant;
    }

    public final PluginEnvironment copy(BuildVariant buildVariant, boolean z, boolean z2, boolean z3) {
        return new PluginEnvironment(buildVariant, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginEnvironment)) {
            return false;
        }
        PluginEnvironment pluginEnvironment = (PluginEnvironment) obj;
        return this.variant == pluginEnvironment.variant && this.isDebuggable == pluginEnvironment.isDebuggable && this.isTestHarness == pluginEnvironment.isTestHarness && this.isDebugPropSet == pluginEnvironment.isDebugPropSet;
    }

    public final BuildVariant getVariant() {
        return this.variant;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isDebugPropSet) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.variant.hashCode() * 31, 31, this.isDebuggable), 31, this.isTestHarness);
    }

    public final boolean isTestMode() {
        if (this.isTestHarness) {
            return true;
        }
        return this.isDebuggable && this.isDebugPropSet;
    }

    public String toString() {
        BuildVariant buildVariant = this.variant;
        StringBuilder sb = new StringBuilder("PluginEnvironment(variant=");
        sb.append(buildVariant);
        sb.append(", isDebuggable=");
        sb.append(this.isDebuggable);
        sb.append(", isTestHarness=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isDebugPropSet=", ")", sb, this.isTestHarness, this.isDebugPropSet);
    }

    public PluginEnvironment(BuildVariant buildVariant, boolean z, boolean z2, boolean z3) {
        this.variant = buildVariant;
        this.isDebuggable = z;
        this.isTestHarness = z2;
        this.isDebugPropSet = z3;
        this.isEng = buildVariant == BuildVariant.Eng;
    }
}
