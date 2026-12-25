package com.android.systemui.headline.ui.viewmodel;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.util.time.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface HeadlineItemContent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconItem implements HeadlineItemContent {
        private final Icon icon;

        public IconItem(Icon icon) {
            this.icon = icon;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final IconItem copy(Icon icon) {
            return new IconItem(icon);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IconItem) && Intrinsics.areEqual(this.icon, ((IconItem) obj).icon);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final int hashCode() {
            return this.icon.hashCode();
        }

        public String toString() {
            return "IconItem(icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImageViewItem implements HeadlineItemContent {
        private final String iconKey;

        public ImageViewItem(String str) {
            this.iconKey = str;
        }

        public final String component1() {
            return this.iconKey;
        }

        public final ImageViewItem copy(String str) {
            return new ImageViewItem(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ImageViewItem) && Intrinsics.areEqual(this.iconKey, ((ImageViewItem) obj).iconKey);
        }

        public final String getIconKey() {
            return this.iconKey;
        }

        public final int hashCode() {
            return this.iconKey.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("ImageViewItem(iconKey=", this.iconKey, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TextBasedContent extends HeadlineItemContent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ShortTimeDelta implements TextBasedContent {
            public final long time;
            private final SystemClock timeSource;

            public ShortTimeDelta(long j, SystemClock systemClock) {
                this.time = j;
                this.timeSource = systemClock;
            }

            public final SystemClock component2() {
                return this.timeSource;
            }

            public final ShortTimeDelta copy(long j, SystemClock systemClock) {
                return new ShortTimeDelta(j, systemClock);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShortTimeDelta)) {
                    return false;
                }
                ShortTimeDelta shortTimeDelta = (ShortTimeDelta) obj;
                return this.time == shortTimeDelta.time && Intrinsics.areEqual(this.timeSource, shortTimeDelta.timeSource);
            }

            public final long getTime() {
                return this.time;
            }

            public final SystemClock getTimeSource() {
                return this.timeSource;
            }

            public final int hashCode() {
                return this.timeSource.hashCode() + (Long.hashCode(this.time) * 31);
            }

            public String toString() {
                return "ShortTimeDelta(time=" + this.time + ", timeSource=" + this.timeSource + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TextItem implements TextBasedContent {
            private final Text text;

            public TextItem(Text text) {
                this.text = text;
            }

            public final Text component1() {
                return this.text;
            }

            public final TextItem copy(Text text) {
                return new TextItem(text);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof TextItem) && Intrinsics.areEqual(this.text, ((TextItem) obj).text);
            }

            public final Text getText() {
                return this.text;
            }

            public final int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "TextItem(text=" + this.text + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TimerItem implements TextBasedContent {
            private final OngoingActivityChipModel.Content.Timer timer;

            public TimerItem(OngoingActivityChipModel.Content.Timer timer) {
                this.timer = timer;
            }

            public final OngoingActivityChipModel.Content.Timer component1() {
                return this.timer;
            }

            public final TimerItem copy(OngoingActivityChipModel.Content.Timer timer) {
                return new TimerItem(timer);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof TimerItem) && Intrinsics.areEqual(this.timer, ((TimerItem) obj).timer);
            }

            public final OngoingActivityChipModel.Content.Timer getTimer() {
                return this.timer;
            }

            public final int hashCode() {
                return this.timer.hashCode();
            }

            public String toString() {
                return "TimerItem(timer=" + this.timer + ")";
            }
        }
    }
}
