package com.android.systemui.statusbar.systemstatusicons.data.repository;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.CommandQueue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExternalSystemStatusIconRepository {
    private final StateFlow icons;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IconEvent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AddIcon implements IconEvent {
            private final StatusBarIcon icon;
            private final String slotName;

            public AddIcon(String str, StatusBarIcon statusBarIcon) {
                this.slotName = str;
                this.icon = statusBarIcon;
            }

            public final String component1() {
                return this.slotName;
            }

            public final StatusBarIcon component2() {
                return this.icon;
            }

            public final AddIcon copy(String str, StatusBarIcon statusBarIcon) {
                return new AddIcon(str, statusBarIcon);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AddIcon)) {
                    return false;
                }
                AddIcon addIcon = (AddIcon) obj;
                return Intrinsics.areEqual(this.slotName, addIcon.slotName) && Intrinsics.areEqual(this.icon, addIcon.icon);
            }

            public final StatusBarIcon getIcon() {
                return this.icon;
            }

            public final String getSlotName() {
                return this.slotName;
            }

            public final int hashCode() {
                return this.icon.hashCode() + (this.slotName.hashCode() * 31);
            }

            public String toString() {
                return "AddIcon(slotName=" + this.slotName + ", icon=" + this.icon + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class RemoveIcon implements IconEvent {
            private final String slotName;

            public RemoveIcon(String str) {
                this.slotName = str;
            }

            public final String component1() {
                return this.slotName;
            }

            public final RemoveIcon copy(String str) {
                return new RemoveIcon(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RemoveIcon) && Intrinsics.areEqual(this.slotName, ((RemoveIcon) obj).slotName);
            }

            public final String getSlotName() {
                return this.slotName;
            }

            public final int hashCode() {
                return this.slotName.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("RemoveIcon(slotName=", this.slotName, ")");
            }
        }
    }

    public ExternalSystemStatusIconRepository(CommandQueue commandQueue, CoroutineScope coroutineScope) {
        this.icons = FlowKt.stateIn(FlowKt.scan(FlowKt.callbackFlow(new ExternalSystemStatusIconRepository$icons$1(commandQueue, null)), CollectionsKt__CollectionsKt.emptyList(), new ExternalSystemStatusIconRepository$icons$2(3, null)), coroutineScope, SharingStarted.Companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final StateFlow getIcons() {
        return this.icons;
    }
}
