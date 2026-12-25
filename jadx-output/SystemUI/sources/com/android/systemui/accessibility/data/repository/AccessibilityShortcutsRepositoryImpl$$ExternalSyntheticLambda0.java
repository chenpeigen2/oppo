package com.android.systemui.accessibility.data.repository;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AccessibilityShortcutsRepositoryImpl f$0;

    public /* synthetic */ AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                return ArraysKt___ArraysKt.toList(accessibilityShortcutsRepositoryImpl.resources.getStringArray(17236249));
            default:
                return ArraysKt___ArraysKt.toList(accessibilityShortcutsRepositoryImpl.resources.getStringArray(17236252));
        }
    }
}
