package com.android.systemui.media.controls.models.player;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaActionPriority {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PreferNotificationActions implements MediaActionPriority {
        public static final PreferNotificationActions INSTANCE = new PreferNotificationActions();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PreferNotificationActions);
        }

        public final int hashCode() {
            return -353944486;
        }

        public String toString() {
            return "PreferNotificationActions";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PreferSemanticActions implements MediaActionPriority {
        public static final PreferSemanticActions INSTANCE = new PreferSemanticActions();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PreferSemanticActions);
        }

        public final int hashCode() {
            return -301211873;
        }

        public String toString() {
            return "PreferSemanticActions";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PreferSemanticActionsRule0 implements MediaActionPriority {
        public static final PreferSemanticActionsRule0 INSTANCE = new PreferSemanticActionsRule0();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PreferSemanticActionsRule0);
        }

        public final int hashCode() {
            return -483912491;
        }

        public String toString() {
            return "PreferSemanticActionsRule0";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PreferSemanticMixNotificationActions implements MediaActionPriority {
        private final List<Integer> notificationActionIndex;

        public PreferSemanticMixNotificationActions(List<Integer> list) {
            this.notificationActionIndex = list;
        }

        public final List<Integer> component1() {
            return this.notificationActionIndex;
        }

        public final PreferSemanticMixNotificationActions copy(List<Integer> list) {
            return new PreferSemanticMixNotificationActions(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PreferSemanticMixNotificationActions) && Intrinsics.areEqual(this.notificationActionIndex, ((PreferSemanticMixNotificationActions) obj).notificationActionIndex);
        }

        public final List<Integer> getNotificationActionIndex() {
            return this.notificationActionIndex;
        }

        public final int hashCode() {
            return this.notificationActionIndex.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("PreferSemanticMixNotificationActions(notificationActionIndex=", this.notificationActionIndex, ")");
        }
    }
}
