package com.android.systemui.qs.panels.domain.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TextFeedbackModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadedTextFeedback implements TextFeedbackModel {
        private final Icon.Loaded icon;
        private final String label;

        public LoadedTextFeedback(String str, Icon.Loaded loaded) {
            this.label = str;
            this.icon = loaded;
        }

        public final String component1() {
            return this.label;
        }

        public final Icon.Loaded component2() {
            return this.icon;
        }

        public final LoadedTextFeedback copy(String str, Icon.Loaded loaded) {
            return new LoadedTextFeedback(str, loaded);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadedTextFeedback)) {
                return false;
            }
            LoadedTextFeedback loadedTextFeedback = (LoadedTextFeedback) obj;
            return Intrinsics.areEqual(this.label, loadedTextFeedback.label) && Intrinsics.areEqual(this.icon, loadedTextFeedback.icon);
        }

        public final Icon.Loaded getIcon() {
            return this.icon;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int hashCode() {
            return this.icon.hashCode() + (this.label.hashCode() * 31);
        }

        public String toString() {
            return "LoadedTextFeedback(label=" + this.label + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoFeedback implements TextFeedbackModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return -244619622;
        }

        public String toString() {
            return "NoFeedback";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextFeedback implements TextFeedbackModel {
        public final int iconResId;
        public final int nameResId;

        public TextFeedback(int i, int i2) {
            this.nameResId = i;
            this.iconResId = i2;
        }

        public final TextFeedback copy(int i, int i2) {
            return new TextFeedback(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextFeedback)) {
                return false;
            }
            TextFeedback textFeedback = (TextFeedback) obj;
            return this.nameResId == textFeedback.nameResId && this.iconResId == textFeedback.iconResId;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public final int getNameResId() {
            return this.nameResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.iconResId) + (Integer.hashCode(this.nameResId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("TextFeedback(nameResId=", this.nameResId, this.iconResId, ", iconResId=", ")");
        }
    }
}
