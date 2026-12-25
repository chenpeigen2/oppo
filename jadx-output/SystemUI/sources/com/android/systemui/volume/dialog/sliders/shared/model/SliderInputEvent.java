package com.android.systemui.volume.dialog.sliders.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SliderInputEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Button implements SliderInputEvent {
        public static final Button INSTANCE = new Button();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Button);
        }

        public final int hashCode() {
            return -842599122;
        }

        public String toString() {
            return "Button";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Touch extends SliderInputEvent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class End implements Touch {
            public final float x;
            public final float y;

            public End(float f, float f2) {
                this.x = f;
                this.y = f2;
            }

            public final End copy(float f, float f2) {
                return new End(f, f2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof End)) {
                    return false;
                }
                End end = (End) obj;
                return Float.compare(this.x, end.x) == 0 && Float.compare(this.y, end.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getX() {
                return this.x;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m("End(x=", this.x, ", y=", this.y, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Move implements Touch {
            public final float x;
            public final float y;

            public Move(float f, float f2) {
                this.x = f;
                this.y = f2;
            }

            public final Move copy(float f, float f2) {
                return new Move(f, f2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Move)) {
                    return false;
                }
                Move move = (Move) obj;
                return Float.compare(this.x, move.x) == 0 && Float.compare(this.y, move.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getX() {
                return this.x;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m("Move(x=", this.x, ", y=", this.y, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Start implements Touch {
            public final float x;
            public final float y;

            public Start(float f, float f2) {
                this.x = f;
                this.y = f2;
            }

            public final Start copy(float f, float f2) {
                return new Start(f, f2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Start)) {
                    return false;
                }
                Start start = (Start) obj;
                return Float.compare(this.x, start.x) == 0 && Float.compare(this.y, start.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getX() {
                return this.x;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m("Start(x=", this.x, ", y=", this.y, ")");
            }
        }

        float getX();

        float getY();
    }
}
