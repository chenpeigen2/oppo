package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ImageResult {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Image implements ImageResult {
        private final Drawable drawable;

        public Image(Drawable drawable) {
            this.drawable = drawable;
        }

        public final Drawable component1() {
            return this.drawable;
        }

        public final Image copy(Drawable drawable) {
            return new Image(drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Image) && Intrinsics.areEqual(this.drawable, ((Image) obj).drawable);
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final int hashCode() {
            return this.drawable.hashCode();
        }

        public String toString() {
            return "Image(drawable=" + this.drawable + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements ImageResult {
        private final String reason;
        private final Date time;

        public /* synthetic */ Empty(String str) {
            this(str, new Date());
        }

        public final String component1() {
            return this.reason;
        }

        public final Date component2() {
            return this.time;
        }

        public final Empty copy(String str, Date date) {
            return new Empty(str, date);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Empty)) {
                return false;
            }
            Empty empty = (Empty) obj;
            return Intrinsics.areEqual(this.reason, empty.reason) && Intrinsics.areEqual(this.time, empty.time);
        }

        public final String getReason() {
            return this.reason;
        }

        public final Date getTime() {
            return this.time;
        }

        public final int hashCode() {
            return this.time.hashCode() + (this.reason.hashCode() * 31);
        }

        public String toString() {
            return "Empty(reason=" + this.reason + ", time=" + this.time + ")";
        }

        public Empty(String str, Date date) {
            this.reason = str;
            this.time = date;
        }
    }
}
