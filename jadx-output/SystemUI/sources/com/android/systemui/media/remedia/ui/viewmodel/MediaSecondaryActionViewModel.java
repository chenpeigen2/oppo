package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaSecondaryActionViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Action implements MediaSecondaryActionViewModel {
        private final Icon icon;
        private final Function0 onClick;

        public Action(Icon icon, Function0 function0) {
            this.icon = icon;
            this.onClick = function0;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Function0 component2() {
            return this.onClick;
        }

        public final Action copy(Icon icon, Function0 function0) {
            return new Action(icon, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return Intrinsics.areEqual(this.icon, action.icon) && Intrinsics.areEqual(this.onClick, action.onClick);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            Function0 function0 = this.onClick;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public String toString() {
            return "Action(icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None implements MediaSecondaryActionViewModel {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 1277012870;
        }

        public String toString() {
            return "None";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReserveSpace implements MediaSecondaryActionViewModel {
        public static final ReserveSpace INSTANCE = new ReserveSpace();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReserveSpace);
        }

        public final int hashCode() {
            return -1713350664;
        }

        public String toString() {
            return "ReserveSpace";
        }
    }
}
