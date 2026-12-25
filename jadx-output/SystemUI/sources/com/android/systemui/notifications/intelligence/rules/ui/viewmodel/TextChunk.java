package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TextChunk {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BasicText implements TextChunk {
        private final String text;

        public BasicText(String str) {
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final BasicText copy(String str) {
            return new BasicText(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BasicText) && Intrinsics.areEqual(this.text, ((BasicText) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("BasicText(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClickableText implements TextChunk {
        public final boolean isAmbiguous;
        private final Function0 onClick;
        private final String text;

        public ClickableText(String str, Function0 function0, boolean z) {
            this.text = str;
            this.onClick = function0;
            this.isAmbiguous = z;
        }

        public final String component1() {
            return this.text;
        }

        public final Function0 component2() {
            return this.onClick;
        }

        public final ClickableText copy(String str, Function0 function0, boolean z) {
            return new ClickableText(str, function0, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClickableText)) {
                return false;
            }
            ClickableText clickableText = (ClickableText) obj;
            return Intrinsics.areEqual(this.text, clickableText.text) && Intrinsics.areEqual(this.onClick, clickableText.onClick) && this.isAmbiguous == clickableText.isAmbiguous;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isAmbiguous) + ChangeSize$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.onClick);
        }

        public String toString() {
            String str = this.text;
            Function0 function0 = this.onClick;
            StringBuilder sb = new StringBuilder("ClickableText(text=");
            sb.append(str);
            sb.append(", onClick=");
            sb.append(function0);
            sb.append(", isAmbiguous=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isAmbiguous);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FieldValueText implements TextChunk {
        private final String text;

        public FieldValueText(String str) {
            this.text = str;
        }

        public final String component1() {
            return this.text;
        }

        public final FieldValueText copy(String str) {
            return new FieldValueText(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FieldValueText) && Intrinsics.areEqual(this.text, ((FieldValueText) obj).text);
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("FieldValueText(text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Icon implements TextChunk {
        private final String iconId;
        public final Object model;

        public Icon(Object obj, String str) {
            this.model = obj;
            this.iconId = str;
        }

        public final String component2() {
            return this.iconId;
        }

        public final Icon copy(Object obj, String str) {
            return new Icon(obj, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.areEqual(this.model, icon.model) && Intrinsics.areEqual(this.iconId, icon.iconId);
        }

        public final String getIconId() {
            return this.iconId;
        }

        public final Object getModel() {
            return this.model;
        }

        public final int hashCode() {
            Object obj = this.model;
            return this.iconId.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public String toString() {
            return "Icon(model=" + this.model + ", iconId=" + this.iconId + ")";
        }
    }
}
