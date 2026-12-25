package com.android.systemui.biometrics.ui;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NegativeButtonState {
    private final String text;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Cancel extends NegativeButtonState {
        private final String text;

        public Cancel(String str) {
            super(str);
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final Cancel copy(String str) {
            return new Cancel(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Cancel) && Intrinsics.areEqual(this.text, ((Cancel) obj).text);
        }

        @Override // com.android.systemui.biometrics.ui.NegativeButtonState
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Cancel(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FallbackOptions extends NegativeButtonState {
        private final String text;

        public FallbackOptions(String str) {
            super(str);
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final FallbackOptions copy(String str) {
            return new FallbackOptions(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FallbackOptions) && Intrinsics.areEqual(this.text, ((FallbackOptions) obj).text);
        }

        @Override // com.android.systemui.biometrics.ui.NegativeButtonState
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("FallbackOptions(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Gone extends NegativeButtonState {
        public static final Gone INSTANCE = new Gone(null);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Gone);
        }

        public final int hashCode() {
            return -2068545271;
        }

        public String toString() {
            return "Gone";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetNegative extends NegativeButtonState {
        private final String text;

        public SetNegative(String str) {
            super(str);
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final SetNegative copy(String str) {
            return new SetNegative(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetNegative) && Intrinsics.areEqual(this.text, ((SetNegative) obj).text);
        }

        @Override // com.android.systemui.biometrics.ui.NegativeButtonState
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("SetNegative(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SingleFallback extends NegativeButtonState {
        private final String text;

        public SingleFallback(String str) {
            super(str);
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final SingleFallback copy(String str) {
            return new SingleFallback(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SingleFallback) && Intrinsics.areEqual(this.text, ((SingleFallback) obj).text);
        }

        @Override // com.android.systemui.biometrics.ui.NegativeButtonState
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("SingleFallback(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UseCredential extends NegativeButtonState {
        private final String text;

        public UseCredential(String str) {
            super(str);
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final UseCredential copy(String str) {
            return new UseCredential(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UseCredential) && Intrinsics.areEqual(this.text, ((UseCredential) obj).text);
        }

        @Override // com.android.systemui.biometrics.ui.NegativeButtonState
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("UseCredential(text=", this.text, ")");
        }
    }

    public NegativeButtonState(String str) {
        this.text = str;
    }

    public String getText() {
        return this.text;
    }
}
