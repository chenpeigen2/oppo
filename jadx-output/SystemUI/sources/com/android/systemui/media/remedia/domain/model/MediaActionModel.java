package com.android.systemui.media.remedia.domain.model;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaActionModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Action implements MediaActionModel {
        private final Icon icon;
        public final int id;
        private final Function0 onClick;

        public Action(int i, Icon icon, Function0 function0) {
            this.id = i;
            this.icon = icon;
            this.onClick = function0;
        }

        public final Icon component2() {
            return this.icon;
        }

        public final Function0 component3() {
            return this.onClick;
        }

        public final Action copy(int i, Icon icon, Function0 function0) {
            return new Action(i, icon, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return this.id == action.id && Intrinsics.areEqual(this.icon, action.icon) && Intrinsics.areEqual(this.onClick, action.onClick);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final int getId() {
            return this.id;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            int iHashCode = (this.icon.hashCode() + (Integer.hashCode(this.id) * 31)) * 31;
            Function0 function0 = this.onClick;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public String toString() {
            return "Action(id=" + this.id + ", icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None implements MediaActionModel {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 305419758;
        }

        public String toString() {
            return "None";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReserveSpace implements MediaActionModel {
        public static final ReserveSpace INSTANCE = new ReserveSpace();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReserveSpace);
        }

        public final int hashCode() {
            return -1753605536;
        }

        public String toString() {
            return "ReserveSpace";
        }
    }
}
