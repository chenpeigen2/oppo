package com.android.systemui.keyguard.shared.model;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DozeStateModelKt {
    public static final boolean isDocked(DozeStateModel dozeStateModel) {
        return dozeStateModel == DozeStateModel.DOZE_AOD_DOCKED;
    }

    public static final boolean isDozing(DozeStateModel dozeStateModel) {
        return !DozeStateModel.Companion.isDozeOff(dozeStateModel);
    }

    public static final boolean isPulsing(DozeStateModel dozeStateModel) {
        switch (dozeStateModel.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return false;
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
        }
    }
}
