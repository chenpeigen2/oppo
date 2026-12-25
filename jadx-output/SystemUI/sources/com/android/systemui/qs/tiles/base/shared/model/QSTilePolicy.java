package com.android.systemui.qs.tiles.base.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSTilePolicy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoRestrictions implements QSTilePolicy {
        public static final NoRestrictions INSTANCE = new NoRestrictions();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoRestrictions);
        }

        public final int hashCode() {
            return 1144776877;
        }

        public String toString() {
            return "NoRestrictions";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Restricted implements QSTilePolicy {
        private final List<String> userRestrictions;

        public Restricted(List<String> list) {
            this.userRestrictions = list;
        }

        public final List<String> component1() {
            return this.userRestrictions;
        }

        public final Restricted copy(List<String> list) {
            return new Restricted(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Restricted) && Intrinsics.areEqual(this.userRestrictions, ((Restricted) obj).userRestrictions);
        }

        public final List<String> getUserRestrictions() {
            return this.userRestrictions;
        }

        public final int hashCode() {
            return this.userRestrictions.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("Restricted(userRestrictions=", this.userRestrictions, ")");
        }
    }
}
