package androidx.window.embedding;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.RequiresWindowSdkExtension;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddingConfiguration {
    private final DimAreaBehavior dimAreaBehavior;
    public final boolean isAutoSaveEmbeddingState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private DimAreaBehavior mDimAreaBehavior = DimAreaBehavior.UNDEFINED;
        public boolean mSaveEmbeddingState;

        public final EmbeddingConfiguration build() {
            return new EmbeddingConfiguration(this.mDimAreaBehavior, this.mSaveEmbeddingState);
        }

        @RequiresWindowSdkExtension
        public final Builder setAutoSaveEmbeddingState(boolean z) {
            this.mSaveEmbeddingState = z;
            return this;
        }

        @RequiresWindowSdkExtension
        public final Builder setDimAreaBehavior(DimAreaBehavior dimAreaBehavior) {
            this.mDimAreaBehavior = dimAreaBehavior;
            return this;
        }
    }

    public EmbeddingConfiguration(DimAreaBehavior dimAreaBehavior, boolean z) {
        this.dimAreaBehavior = dimAreaBehavior;
        this.isAutoSaveEmbeddingState = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingConfiguration)) {
            return false;
        }
        EmbeddingConfiguration embeddingConfiguration = (EmbeddingConfiguration) obj;
        return Intrinsics.areEqual(this.dimAreaBehavior, embeddingConfiguration.dimAreaBehavior) && this.isAutoSaveEmbeddingState == embeddingConfiguration.isAutoSaveEmbeddingState;
    }

    public final DimAreaBehavior getDimAreaBehavior() {
        return this.dimAreaBehavior;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAutoSaveEmbeddingState) + (this.dimAreaBehavior.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EmbeddingConfiguration{dimArea=");
        sb.append(this.dimAreaBehavior);
        sb.append(", saveState=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isAutoSaveEmbeddingState, '}');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DimAreaBehavior {
        public final int value;
        public static final Companion Companion = new Companion(0);
        public static final DimAreaBehavior UNDEFINED = new DimAreaBehavior(0);
        public static final DimAreaBehavior ON_ACTIVITY_STACK = new DimAreaBehavior(1);
        public static final DimAreaBehavior ON_TASK = new DimAreaBehavior(2);

        public DimAreaBehavior(int i) {
            this.value = i;
        }

        public final int getValue$window() {
            return this.value;
        }

        public String toString() {
            int i = this.value;
            return "DimAreaBehavior=".concat(i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "ON_TASK" : "ON_ACTIVITY_STACK" : "UNDEFINED");
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }
    }
}
