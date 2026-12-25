package com.android.settingslib.volume.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RingerMode {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final Set<Integer> supportedRingerModes = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 2});
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getSupportedRingerModes() {
            return RingerMode.supportedRingerModes;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ RingerMode m5399boximpl(int i) {
        RingerMode ringerMode = new RingerMode();
        ringerMode.value = i;
        VarHandle.storeStoreFence();
        return ringerMode;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static void m5400constructorimpl(int i) {
        if (supportedRingerModes.contains(Integer.valueOf(i))) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unsupported stream="));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5401toStringimpl(int i) {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "RingerMode(value=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof RingerMode) && this.value == ((RingerMode) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m5401toStringimpl(this.value);
    }
}
