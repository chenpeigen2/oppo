package com.android.systemui.media.remedia.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaCardActionButtonLayout {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SecondaryActionsOnly implements MediaCardActionButtonLayout {
        private final List<Integer> indicesForCompressed;

        public SecondaryActionsOnly(List<Integer> list) {
            this.indicesForCompressed = list;
        }

        public final List<Integer> component1() {
            return this.indicesForCompressed;
        }

        public final SecondaryActionsOnly copy(List<Integer> list) {
            return new SecondaryActionsOnly(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SecondaryActionsOnly) && Intrinsics.areEqual(this.indicesForCompressed, ((SecondaryActionsOnly) obj).indicesForCompressed);
        }

        public final List<Integer> getIndicesForCompressed() {
            return this.indicesForCompressed;
        }

        public final int hashCode() {
            return this.indicesForCompressed.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("SecondaryActionsOnly(indicesForCompressed=", this.indicesForCompressed, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WithPlayPause implements MediaCardActionButtonLayout {
        public static final WithPlayPause INSTANCE = new WithPlayPause();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof WithPlayPause);
        }

        public final int hashCode() {
            return 359770028;
        }

        public String toString() {
            return "WithPlayPause";
        }
    }
}
