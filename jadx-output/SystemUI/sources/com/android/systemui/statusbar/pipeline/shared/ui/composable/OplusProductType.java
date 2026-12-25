package com.android.systemui.statusbar.pipeline.shared.ui.composable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class OplusProductType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BigType extends OplusProductType {
        public static final BigType INSTANCE = new BigType();
        private static final String code = "BIGTYPE";
        private static final String displayName = "BigType";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BigType);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getCode() {
            return code;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getDisplayName() {
            return displayName;
        }

        public final int hashCode() {
            return -1860092164;
        }

        public String toString() {
            return "BigType";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Default extends OplusProductType {
        public static final Default INSTANCE = new Default();
        private static final String code = "DEFAULT";
        private static final String displayName = "Default";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getCode() {
            return code;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getDisplayName() {
            return displayName;
        }

        public final int hashCode() {
            return -200141597;
        }

        public String toString() {
            return "Default";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TigoFiveG extends OplusProductType {
        public static final TigoFiveG INSTANCE = new TigoFiveG();
        private static final String code = "TIGO_5G";
        private static final String displayName = "TigoFiveG";

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TigoFiveG);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getCode() {
            return code;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusProductType
        public String getDisplayName() {
            return displayName;
        }

        public final int hashCode() {
            return 1709082074;
        }

        public String toString() {
            return "TigoFiveG";
        }
    }

    public abstract String getCode();

    public abstract String getDisplayName();
}
