package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SensorAccessSummary {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Simple implements SensorAccessSummary {
        private final String text;

        public Simple(String str) {
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final Simple copy(String str) {
            return new Simple(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Simple) && Intrinsics.areEqual(this.text, ((Simple) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Simple(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WithCount implements SensorAccessSummary {
        private final String prefix;
        public final int suffixArg;
        public final int suffixResId;

        public WithCount(String str, int i, int i2) {
            this.prefix = str;
            this.suffixResId = i;
            this.suffixArg = i2;
        }

        public final String component1() {
            return this.prefix;
        }

        public final WithCount copy(String str, int i, int i2) {
            return new WithCount(str, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WithCount)) {
                return false;
            }
            WithCount withCount = (WithCount) obj;
            return Intrinsics.areEqual(this.prefix, withCount.prefix) && this.suffixResId == withCount.suffixResId && this.suffixArg == withCount.suffixArg;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final int getSuffixArg() {
            return this.suffixArg;
        }

        public final int getSuffixResId() {
            return this.suffixResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.suffixArg) + MonoSpline$$ExternalSyntheticOutline0.m(this.suffixResId, this.prefix.hashCode() * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.suffixArg, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.suffixResId, "WithCount(prefix=", this.prefix, ", suffixResId=", ", suffixArg="));
        }
    }
}
