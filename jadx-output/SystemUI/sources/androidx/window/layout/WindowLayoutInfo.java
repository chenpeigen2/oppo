package androidx.window.layout;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowLayoutInfo {
    private final List<DisplayFeature> displayFeatures;
    private final Set<EngagementMode> engagementModes;

    public /* synthetic */ WindowLayoutInfo(List list) {
        this(list, SetsKt__SetsKt.setOf((Object[]) new EngagementMode[]{EngagementMode.VISUALS_ON, EngagementMode.AUDIO_ON}));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowLayoutInfo)) {
            return false;
        }
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        return Intrinsics.areEqual(this.displayFeatures, windowLayoutInfo.displayFeatures) && Intrinsics.areEqual(this.engagementModes, windowLayoutInfo.engagementModes);
    }

    public final List<DisplayFeature> getDisplayFeatures() {
        return this.displayFeatures;
    }

    public final Set<EngagementMode> getEngagementModes() {
        return this.engagementModes;
    }

    public final boolean hasEngagementMode(EngagementMode engagementMode) {
        return this.engagementModes.contains(engagementMode);
    }

    public final boolean hasEngagementModes(EngagementMode... engagementModeArr) {
        return this.engagementModes.containsAll(ArraysKt___ArraysJvmKt.asList(engagementModeArr));
    }

    public final int hashCode() {
        return this.engagementModes.hashCode() + (this.displayFeatures.hashCode() * 31);
    }

    public String toString() {
        return "WindowLayoutInfo{ DisplayFeatures[" + CollectionsKt___CollectionsKt.joinToString$default(this.displayFeatures, null, null, null, null, 63) + "], engagementModes=" + this.engagementModes + " }";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EngagementMode {
        public final int id;
        public static final Companion Companion = new Companion(0);
        public static final EngagementMode VISUALS_ON = new EngagementMode(1);
        public static final EngagementMode AUDIO_ON = new EngagementMode(2);
        public static final EngagementMode ENGAGEMENT_TOUCH = new EngagementMode(3);
        public static final EngagementMode ENGAGEMENT_PRECISE_POINTER = new EngagementMode(4);

        public EngagementMode(int i) {
            this.id = i;
        }

        public boolean equals(Object obj) {
            if (obj instanceof EngagementMode) {
                return this.id == ((EngagementMode) obj).id;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            int i = this.id;
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? TransferableContent$Source$$ExternalSyntheticOutline0.m("UNKNOWN(", i, ')') : "ENGAGEMENT_PRECISE_POINTER" : "ENGAGEMENT_TOUCH" : "AUDIO_ON" : "VISUALS_ON";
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

    /* JADX WARN: Multi-variable type inference failed */
    public WindowLayoutInfo(List<? extends DisplayFeature> list, Set<EngagementMode> set) {
        this.displayFeatures = list;
        this.engagementModes = set;
    }
}
