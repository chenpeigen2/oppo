package com.android.systemui.brightness.ui.viewmodel;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.domain.model.GammaBrightness;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Drag {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dragging implements Drag {
        public int brightness;

        public final boolean equals(Object obj) {
            return (obj instanceof Dragging) && this.brightness == ((Dragging) obj).brightness;
        }

        @Override // com.android.systemui.brightness.ui.viewmodel.Drag
        /* renamed from: getBrightness-EFqf-m4 */
        public int mo5558getBrightnessEFqfm4() {
            return this.brightness;
        }

        public final int hashCode() {
            return Integer.hashCode(this.brightness);
        }

        public final String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Dragging(brightness=", GammaBrightness.m5536toStringimpl(this.brightness), ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Stopped implements Drag {
        public int brightness;

        public final boolean equals(Object obj) {
            return (obj instanceof Stopped) && this.brightness == ((Stopped) obj).brightness;
        }

        @Override // com.android.systemui.brightness.ui.viewmodel.Drag
        /* renamed from: getBrightness-EFqf-m4 */
        public int mo5558getBrightnessEFqfm4() {
            return this.brightness;
        }

        public final int hashCode() {
            return Integer.hashCode(this.brightness);
        }

        public final String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Stopped(brightness=", GammaBrightness.m5536toStringimpl(this.brightness), ")");
        }
    }

    /* renamed from: getBrightness-EFqf-m4, reason: not valid java name */
    int mo5558getBrightnessEFqfm4();
}
