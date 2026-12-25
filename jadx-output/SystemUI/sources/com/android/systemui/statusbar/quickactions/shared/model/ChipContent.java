package com.android.systemui.statusbar.quickactions.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.util.time.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ChipContent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconOnly extends ChipContent {
        private final Icon icon;

        public IconOnly(Icon icon) {
            this.icon = icon;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final IconOnly copy(Icon icon) {
            return new IconOnly(icon);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IconOnly) && Intrinsics.areEqual(this.icon, ((IconOnly) obj).icon);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final int hashCode() {
            return this.icon.hashCode();
        }

        public String toString() {
            return "IconOnly(icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Text extends ChipContent {
        private final String text;

        public Text(String str) {
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final Text copy(String str) {
            return new Text(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Text) && Intrinsics.areEqual(this.text, ((Text) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Text(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Timer extends ChipContent {
        private final Chronometer chronometer;
        private final SystemClock timeSource;

        public Timer(Chronometer chronometer, SystemClock systemClock) {
            this.chronometer = chronometer;
            this.timeSource = systemClock;
        }

        public final Chronometer component1() {
            return this.chronometer;
        }

        public final SystemClock component2() {
            return this.timeSource;
        }

        public final Timer copy(Chronometer chronometer, SystemClock systemClock) {
            return new Timer(chronometer, systemClock);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timer)) {
                return false;
            }
            Timer timer = (Timer) obj;
            return Intrinsics.areEqual(this.chronometer, timer.chronometer) && Intrinsics.areEqual(this.timeSource, timer.timeSource);
        }

        public final Chronometer getChronometer() {
            return this.chronometer;
        }

        public final SystemClock getTimeSource() {
            return this.timeSource;
        }

        public final int hashCode() {
            return this.timeSource.hashCode() + (this.chronometer.hashCode() * 31);
        }

        public String toString() {
            return "Timer(chronometer=" + this.chronometer + ", timeSource=" + this.timeSource + ")";
        }
    }
}
