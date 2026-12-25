package com.android.systemui.globalactions.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface GlobalActionUiState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden implements GlobalActionUiState {
        private final GlobalActionType key;

        public Hidden(GlobalActionType globalActionType) {
            this.key = globalActionType;
        }

        public final GlobalActionType component1() {
            return this.key;
        }

        public final Hidden copy(GlobalActionType globalActionType) {
            return new Hidden(globalActionType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Hidden) && this.key == ((Hidden) obj).key;
        }

        @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState
        public GlobalActionType getKey() {
            return this.key;
        }

        public final int hashCode() {
            return this.key.hashCode();
        }

        public String toString() {
            return "Hidden(key=" + this.key + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible implements GlobalActionUiState {
        private final Icon icon;
        private final GlobalActionType key;
        private final Function0 onClick;
        private final Function0 onLongClick;
        public final int textResId;

        public Visible(GlobalActionType globalActionType, Icon icon, int i, Function0 function0, Function0 function02) {
            this.key = globalActionType;
            this.icon = icon;
            this.textResId = i;
            this.onClick = function0;
            this.onLongClick = function02;
        }

        public final GlobalActionType component1() {
            return this.key;
        }

        public final Icon component2() {
            return this.icon;
        }

        public final Function0 component4() {
            return this.onClick;
        }

        public final Function0 component5() {
            return this.onLongClick;
        }

        public final Visible copy(GlobalActionType globalActionType, Icon icon, int i, Function0 function0, Function0 function02) {
            return new Visible(globalActionType, icon, i, function0, function02);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return this.key == visible.key && Intrinsics.areEqual(this.icon, visible.icon) && this.textResId == visible.textResId && Intrinsics.areEqual(this.onClick, visible.onClick) && Intrinsics.areEqual(this.onLongClick, visible.onLongClick);
        }

        public final Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState
        public GlobalActionType getKey() {
            return this.key;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        public final Function0 getOnLongClick() {
            return this.onLongClick;
        }

        public final int getTextResId() {
            return this.textResId;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.textResId, (this.icon.hashCode() + (this.key.hashCode() * 31)) * 31, 31), 31, this.onClick);
            Function0 function0 = this.onLongClick;
            return iM + (function0 == null ? 0 : function0.hashCode());
        }

        public String toString() {
            return "Visible(key=" + this.key + ", icon=" + this.icon + ", textResId=" + this.textResId + ", onClick=" + this.onClick + ", onLongClick=" + this.onLongClick + ")";
        }
    }

    GlobalActionType getKey();
}
