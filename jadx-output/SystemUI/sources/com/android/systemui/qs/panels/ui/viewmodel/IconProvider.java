package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.plugins.qs.QSTile;
import java.util.function.Supplier;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IconProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConstantIcon implements IconProvider {
        private final QSTile.Icon icon;

        public ConstantIcon(QSTile.Icon icon) {
            this.icon = icon;
        }

        public final QSTile.Icon component1() {
            return this.icon;
        }

        public final ConstantIcon copy(QSTile.Icon icon) {
            return new ConstantIcon(icon);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConstantIcon) && Intrinsics.areEqual(this.icon, ((ConstantIcon) obj).icon);
        }

        @Override // com.android.systemui.qs.panels.ui.viewmodel.IconProvider
        public QSTile.Icon getIcon() {
            return this.icon;
        }

        public final int hashCode() {
            return this.icon.hashCode();
        }

        public String toString() {
            return "ConstantIcon(icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements IconProvider {
        public static final Empty INSTANCE = new Empty();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.qs.panels.ui.viewmodel.IconProvider
        public QSTile.Icon getIcon() {
            return null;
        }

        public final int hashCode() {
            return 501808411;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconSupplier implements IconProvider {
        private final Supplier<QSTile.Icon> supplier;

        public IconSupplier(Supplier<QSTile.Icon> supplier) {
            this.supplier = supplier;
        }

        public final Supplier<QSTile.Icon> component1() {
            return this.supplier;
        }

        public final IconSupplier copy(Supplier<QSTile.Icon> supplier) {
            return new IconSupplier(supplier);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IconSupplier) && Intrinsics.areEqual(this.supplier, ((IconSupplier) obj).supplier);
        }

        @Override // com.android.systemui.qs.panels.ui.viewmodel.IconProvider
        public QSTile.Icon getIcon() {
            return this.supplier.get();
        }

        public final Supplier<QSTile.Icon> getSupplier() {
            return this.supplier;
        }

        public final int hashCode() {
            return this.supplier.hashCode();
        }

        public String toString() {
            return "IconSupplier(supplier=" + this.supplier + ")";
        }
    }

    QSTile.Icon getIcon();
}
