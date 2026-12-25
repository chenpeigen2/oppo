package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 implements Function2 {
    public static final LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 INSTANCE = new LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(0);
    public static final LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 INSTANCE$1 = new LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((Boolean) obj2).booleanValue() ? Float.valueOf(((Number) obj).floatValue()) : Float.valueOf(1.0f);
            default:
                return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - ((Number) obj).floatValue());
        }
    }
}
