package com.android.systemui.shade;

import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ShadeExpansionStateManagerKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = Reflection.getOrCreateKotlinClass(ShadeExpansionStateManager.class).getSimpleName();

    public static final String panelStateToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? String.valueOf(i) : "OPEN" : "OPENING" : "CLOSED";
    }
}
