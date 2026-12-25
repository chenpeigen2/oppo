package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface RingerDrawerState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Closed implements RingerDrawerState {
        public final int currentMode;
        public final int previousMode;

        public Closed(int i, int i2) {
            this.currentMode = i;
            this.previousMode = i2;
        }

        /* renamed from: copy-Ki3HzGM, reason: not valid java name */
        public final Closed m6909copyKi3HzGM(int i, int i2) {
            return new Closed(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Closed)) {
                return false;
            }
            Closed closed = (Closed) obj;
            int i = closed.currentMode;
            int i2 = RingerMode.$r8$clinit;
            return this.currentMode == i && this.previousMode == closed.previousMode;
        }

        /* renamed from: getCurrentMode-EBv56Hg, reason: not valid java name */
        public final int m6910getCurrentModeEBv56Hg() {
            return this.currentMode;
        }

        /* renamed from: getPreviousMode-EBv56Hg, reason: not valid java name */
        public final int m6911getPreviousModeEBv56Hg() {
            return this.previousMode;
        }

        public final int hashCode() {
            int i = RingerMode.$r8$clinit;
            return Integer.hashCode(this.previousMode) + (Integer.hashCode(this.currentMode) * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("Closed(currentMode=", RingerMode.m5401toStringimpl(this.currentMode), ", previousMode=", RingerMode.m5401toStringimpl(this.previousMode), ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Initial extends RingerDrawerState {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion implements Initial {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Open implements RingerDrawerState {
        public final int mode;

        public Open(int i) {
            this.mode = i;
        }

        /* renamed from: copy-yMlYaZY, reason: not valid java name */
        public final Open m6912copyyMlYaZY(int i) {
            return new Open(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Open)) {
                return false;
            }
            int i = ((Open) obj).mode;
            int i2 = RingerMode.$r8$clinit;
            return this.mode == i;
        }

        /* renamed from: getMode-EBv56Hg, reason: not valid java name */
        public final int m6913getModeEBv56Hg() {
            return this.mode;
        }

        public final int hashCode() {
            int i = RingerMode.$r8$clinit;
            return Integer.hashCode(this.mode);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Open(mode=", RingerMode.m5401toStringimpl(this.mode), ")");
        }
    }
}
