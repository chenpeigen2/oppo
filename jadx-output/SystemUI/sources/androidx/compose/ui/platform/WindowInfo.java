package androidx.compose.ui.platform;

import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.unit.DpSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface WindowInfo {
    /* renamed from: getContainerDpSize-MYxV2XQ */
    default long mo4044getContainerDpSizeMYxV2XQ() {
        return DpSize.Companion.m4545getUnspecifiedMYxV2XQ();
    }

    /* renamed from: getContainerSize-YbymL2g */
    default long mo4045getContainerSizeYbymL2g() {
        return -9223372034707292160L;
    }

    /* renamed from: getKeyboardModifiers-k7X9c1A */
    default int mo4046getKeyboardModifiersk7X9c1A() {
        return ((PointerKeyboardModifiers) WindowInfoImpl.Companion.getGlobalKeyboardModifiers$ui().getValue()).packedValue;
    }
}
