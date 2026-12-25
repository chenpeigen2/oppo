package com.android.systemui.accessibility;

import android.util.Size;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowMagnificationFrameSpec {
    public static final Companion Companion = new Companion();
    public final int index;
    private final Size size;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final WindowMagnificationFrameSpec deserialize(String str) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', 0, false, 6);
            if (iIndexOf$default < 0) {
                throw new NumberFormatException(Bundler$$ExternalSyntheticOutline0.m("Invalid WindowMagnificationFrameSpec: \"", str, "\""));
            }
            try {
                return new WindowMagnificationFrameSpec(Integer.parseInt(str.substring(0, iIndexOf$default)), Size.parseSize(str.substring(iIndexOf$default + 1)));
            } catch (NumberFormatException unused) {
                throw new NumberFormatException(Bundler$$ExternalSyntheticOutline0.m("Invalid WindowMagnificationFrameSpec: \"", str, "\""));
            }
        }

        public final String serialize(int i, Size size) {
            return i + "," + size;
        }
    }

    public WindowMagnificationFrameSpec(int i, Size size) {
        this.index = i;
        this.size = size;
    }

    public static final WindowMagnificationFrameSpec deserialize(String str) {
        return Companion.deserialize(str);
    }

    public static final String serialize(int i, Size size) {
        return Companion.serialize(i, size);
    }

    public final Size component2() {
        return this.size;
    }

    public final WindowMagnificationFrameSpec copy(int i, Size size) {
        return new WindowMagnificationFrameSpec(i, size);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowMagnificationFrameSpec)) {
            return false;
        }
        WindowMagnificationFrameSpec windowMagnificationFrameSpec = (WindowMagnificationFrameSpec) obj;
        return this.index == windowMagnificationFrameSpec.index && Intrinsics.areEqual(this.size, windowMagnificationFrameSpec.size);
    }

    public final int getIndex() {
        return this.index;
    }

    public final Size getSize() {
        return this.size;
    }

    public final int hashCode() {
        return this.size.hashCode() + (Integer.hashCode(this.index) * 31);
    }

    public String toString() {
        return "WindowMagnificationFrameSpec(index=" + this.index + ", size=" + this.size + ")";
    }
}
