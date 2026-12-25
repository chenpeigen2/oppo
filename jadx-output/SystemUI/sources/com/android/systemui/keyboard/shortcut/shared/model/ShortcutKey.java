package com.android.systemui.keyboard.shortcut.shared.model;

import android.graphics.drawable.Drawable;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ShortcutKey {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Icon extends ShortcutKey {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DrawableIcon implements Icon {
            private final Drawable drawable;

            public DrawableIcon(Drawable drawable) {
                this.drawable = drawable;
            }

            public final Drawable component1() {
                return this.drawable;
            }

            public final DrawableIcon copy(Drawable drawable) {
                return new DrawableIcon(drawable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof DrawableIcon) && Intrinsics.areEqual(this.drawable, ((DrawableIcon) obj).drawable);
            }

            public final Drawable getDrawable() {
                return this.drawable;
            }

            public final int hashCode() {
                return this.drawable.hashCode();
            }

            public String toString() {
                return "DrawableIcon(drawable=" + this.drawable + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ResIdIcon implements Icon {
            public final int drawableResId;

            public ResIdIcon(int i) {
                this.drawableResId = i;
            }

            public final ResIdIcon copy(int i) {
                return new ResIdIcon(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ResIdIcon) && this.drawableResId == ((ResIdIcon) obj).drawableResId;
            }

            public final int getDrawableResId() {
                return this.drawableResId;
            }

            public final int hashCode() {
                return Integer.hashCode(this.drawableResId);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.drawableResId, "ResIdIcon(drawableResId=", ")");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Text implements ShortcutKey {
        private final String value;

        public Text(String str) {
            this.value = str;
        }

        public final String component1() {
            return this.value;
        }

        public final Text copy(String str) {
            return new Text(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Text) && Intrinsics.areEqual(this.value, ((Text) obj).value);
        }

        public final String getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Text(value=", this.value, ")");
        }
    }
}
