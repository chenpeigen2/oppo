package com.android.wm.shell.desktopmode.common;

import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToggleTaskSizeUtilsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToggleTaskSizeInteraction.AmbiguousSource.values().length];
            try {
                iArr[ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleTaskSizeInteraction.AmbiguousSource.DOUBLE_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ToggleTaskSizeInteraction.Source toSource(ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$0[ambiguousSource.ordinal()];
        if (i == 1) {
            return z ? ToggleTaskSizeInteraction.Source.HEADER_BUTTON_TO_RESTORE : ToggleTaskSizeInteraction.Source.HEADER_BUTTON_TO_MAXIMIZE;
        }
        if (i == 2) {
            return z ? ToggleTaskSizeInteraction.Source.MAXIMIZE_MENU_TO_RESTORE : ToggleTaskSizeInteraction.Source.MAXIMIZE_MENU_TO_MAXIMIZE;
        }
        if (i == 3) {
            return z ? ToggleTaskSizeInteraction.Source.DOUBLE_TAP_TO_RESTORE : ToggleTaskSizeInteraction.Source.DOUBLE_TAP_TO_MAXIMIZE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
