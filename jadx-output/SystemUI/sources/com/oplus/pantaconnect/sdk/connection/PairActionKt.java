package com.oplus.pantaconnect.sdk.connection;

import com.oplus.pantaconnect.agents.InternalPairAction;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PairActionKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PairAction.values().length];
            try {
                iArr[PairAction.ACCEPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PairAction.REJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PairAction.PIN_AUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PairAction.CUSTOMIZE_AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final InternalPairAction toPairAction(PairAction pairAction) {
        int i = WhenMappings.$EnumSwitchMapping$0[pairAction.ordinal()];
        if (i == 1) {
            return InternalPairAction.ACCEPT;
        }
        if (i == 2) {
            return InternalPairAction.REJECT;
        }
        if (i == 3) {
            return InternalPairAction.PIN_AUTH;
        }
        if (i == 4) {
            return InternalPairAction.CUSTOMIZE_AUTH;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
