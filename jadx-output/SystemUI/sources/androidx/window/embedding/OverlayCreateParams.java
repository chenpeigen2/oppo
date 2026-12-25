package androidx.window.embedding;

import androidx.window.embedding.OverlayAttributes;
import java.util.UUID;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OverlayCreateParams {
    public static final Companion Companion = new Companion(0);
    private final OverlayAttributes overlayAttributes;
    private final String tag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private OverlayAttributes launchAttrs;
        private String tag;

        public final OverlayCreateParams build() {
            String strGenerateOverlayTag = this.tag;
            if (strGenerateOverlayTag == null) {
                strGenerateOverlayTag = OverlayCreateParams.Companion.generateOverlayTag();
            }
            OverlayAttributes overlayAttributesBuild = this.launchAttrs;
            if (overlayAttributesBuild == null) {
                overlayAttributesBuild = new OverlayAttributes.Builder().build();
            }
            return new OverlayCreateParams(strGenerateOverlayTag, overlayAttributesBuild);
        }

        public final Builder setOverlayAttributes(OverlayAttributes overlayAttributes) {
            this.launchAttrs = overlayAttributes;
            return this;
        }

        public final Builder setTag(String str) {
            this.tag = str;
            return this;
        }
    }

    public /* synthetic */ OverlayCreateParams(String str, int i) {
        this((i & 1) != 0 ? Companion.generateOverlayTag() : str, new OverlayAttributes.Builder().build());
    }

    public static final String generateOverlayTag() {
        return Companion.generateOverlayTag();
    }

    public final OverlayAttributes getOverlayAttributes() {
        return this.overlayAttributes;
    }

    public final String getTag() {
        return this.tag;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(OverlayCreateParams.class).getSimpleName() + ":{ , tag=" + this.tag + ", attrs=" + this.overlayAttributes + '}';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final String generateOverlayTag() {
            return StringsKt__StringsKt.substring(UUID.randomUUID().toString(), new IntRange(0, 32, 1));
        }

        private Companion() {
        }
    }

    public OverlayCreateParams(String str) {
        this(str, 2);
    }

    public OverlayCreateParams(String str, OverlayAttributes overlayAttributes) {
        this.tag = str;
        this.overlayAttributes = overlayAttributes;
    }

    public OverlayCreateParams() {
        this((String) null, 3);
    }
}
