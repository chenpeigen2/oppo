package com.android.systemui.qs.pipeline.shared;

import android.content.ComponentName;
import android.text.TextUtils;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.CustomTile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TileSpec {
    public static final Companion Companion = new Companion();
    private final String spec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomTileSpec extends TileSpec {
        private final ComponentName componentName;
        private final String spec;

        public CustomTileSpec(String str, ComponentName componentName) {
            super(str);
            this.spec = str;
            this.componentName = componentName;
        }

        public final String component1() {
            return this.spec;
        }

        public final ComponentName component2() {
            return this.componentName;
        }

        public final CustomTileSpec copy$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str, ComponentName componentName) {
            return new CustomTileSpec(str, componentName);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomTileSpec)) {
                return false;
            }
            CustomTileSpec customTileSpec = (CustomTileSpec) obj;
            return Intrinsics.areEqual(this.spec, customTileSpec.spec) && Intrinsics.areEqual(this.componentName, customTileSpec.componentName);
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        @Override // com.android.systemui.qs.pipeline.shared.TileSpec
        public String getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.componentName.hashCode() + (this.spec.hashCode() * 31);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("C(", this.componentName.flattenToShortString(), ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Invalid extends TileSpec {
        public static final Invalid INSTANCE = new Invalid("");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Invalid);
        }

        public final int hashCode() {
            return 1236272636;
        }

        public String toString() {
            return "Invalid";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlatformTileSpec extends TileSpec {
        private final String spec;

        public PlatformTileSpec(String str) {
            super(str);
            this.spec = str;
        }

        public final String component1() {
            return this.spec;
        }

        public final PlatformTileSpec copy$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(String str) {
            return new PlatformTileSpec(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlatformTileSpec) && Intrinsics.areEqual(this.spec, ((PlatformTileSpec) obj).spec);
        }

        @Override // com.android.systemui.qs.pipeline.shared.TileSpec
        public String getSpec() {
            return this.spec;
        }

        public final int hashCode() {
            return this.spec.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("P(", getSpec(), ")");
        }
    }

    public TileSpec(String str) {
        this.spec = str;
    }

    public static final TileSpec create(String str) {
        return Companion.create(str);
    }

    public String getSpec() {
        return this.spec;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TileSpec create(String str) {
            if (TextUtils.isEmpty(str)) {
                return Invalid.INSTANCE;
            }
            if (!StringsKt__StringsJVMKt.startsWith(str, "custom(", false)) {
                return new PlatformTileSpec(str);
            }
            ComponentName componentNameUnflattenFromString = null;
            if (StringsKt__StringsJVMKt.startsWith(str, "custom(", false) && StringsKt__StringsJVMKt.endsWith(str, ")", false)) {
                componentNameUnflattenFromString = ComponentName.unflattenFromString(str.substring(7, str.length() - 1));
            }
            return componentNameUnflattenFromString != null ? new CustomTileSpec(str, componentNameUnflattenFromString) : Invalid.INSTANCE;
        }

        public final CustomTileSpec create(ComponentName componentName) {
            return new CustomTileSpec(CustomTile.toSpec(componentName), componentName);
        }
    }
}
