package com.android.systemui.qs.pipeline.domain.model;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AutoAddSignal {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AddTracking implements AutoAddSignal {
        private final TileSpec spec;

        public AddTracking(TileSpec tileSpec) {
            this.spec = tileSpec;
        }

        public final TileSpec component1() {
            return this.spec;
        }

        public final AddTracking copy(TileSpec tileSpec) {
            return new AddTracking(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AddTracking) && Intrinsics.areEqual(this.spec, ((AddTracking) obj).spec);
        }

        @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddSignal
        public TileSpec getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.spec.hashCode();
        }

        public String toString() {
            return "AddTracking(spec=" + this.spec + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AutoAddSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoAddSize[] $VALUES;
        public static final AutoAddSize DEFAULT;

        static {
            AutoAddSize autoAddSize = new AutoAddSize("DEFAULT", 0);
            DEFAULT = autoAddSize;
            AutoAddSize[] autoAddSizeArr = {autoAddSize, new AutoAddSize(FlashlightLiveAlertCard.SIZE_SMALL, 1), new AutoAddSize("LARGE", 2)};
            $VALUES = autoAddSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoAddSizeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AutoAddSize valueOf(String str) {
            return (AutoAddSize) Enum.valueOf(AutoAddSize.class, str);
        }

        public static AutoAddSize[] values() {
            return (AutoAddSize[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Remove implements AutoAddSignal {
        private final TileSpec spec;

        public Remove(TileSpec tileSpec) {
            this.spec = tileSpec;
        }

        public final TileSpec component1() {
            return this.spec;
        }

        public final Remove copy(TileSpec tileSpec) {
            return new Remove(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Remove) && Intrinsics.areEqual(this.spec, ((Remove) obj).spec);
        }

        @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddSignal
        public TileSpec getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.spec.hashCode();
        }

        public String toString() {
            return "Remove(spec=" + this.spec + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveTracking implements AutoAddSignal {
        private final TileSpec spec;

        public RemoveTracking(TileSpec tileSpec) {
            this.spec = tileSpec;
        }

        public final TileSpec component1() {
            return this.spec;
        }

        public final RemoveTracking copy(TileSpec tileSpec) {
            return new RemoveTracking(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoveTracking) && Intrinsics.areEqual(this.spec, ((RemoveTracking) obj).spec);
        }

        @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddSignal
        public TileSpec getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.spec.hashCode();
        }

        public String toString() {
            return "RemoveTracking(spec=" + this.spec + ")";
        }
    }

    TileSpec getSpec();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Add implements AutoAddSignal {
        public final int position;
        private final AutoAddSize size;
        private final TileSpec spec;

        public /* synthetic */ Add(TileSpec tileSpec, int i, int i2) {
            this(tileSpec, (i2 & 2) != 0 ? -1 : i, AutoAddSize.DEFAULT);
        }

        public final TileSpec component1() {
            return this.spec;
        }

        public final AutoAddSize component3() {
            return this.size;
        }

        public final Add copy(TileSpec tileSpec, int i, AutoAddSize autoAddSize) {
            return new Add(tileSpec, i, autoAddSize);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Add)) {
                return false;
            }
            Add add = (Add) obj;
            return Intrinsics.areEqual(this.spec, add.spec) && this.position == add.position && this.size == add.size;
        }

        public final int getPosition() {
            return this.position;
        }

        public final AutoAddSize getSize() {
            return this.size;
        }

        @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddSignal
        public TileSpec getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.size.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.position, this.spec.hashCode() * 31, 31);
        }

        public String toString() {
            return "Add(spec=" + this.spec + ", position=" + this.position + ", size=" + this.size + ")";
        }

        public Add(TileSpec tileSpec, int i, AutoAddSize autoAddSize) {
            this.spec = tileSpec;
            this.position = i;
            this.size = autoAddSize;
        }
    }
}
