package com.android.personalcontext.ace.visualizer.templates.call;

import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerRowItemText {
    private final String text;
    private final TextSize textSize;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextSize[] $VALUES;
        public static final TextSize MEDIUM;

        static {
            TextSize textSize = new TextSize("UNKNOWN", 0);
            TextSize textSize2 = new TextSize(FlashlightLiveAlertCard.SIZE_SMALL, 1);
            TextSize textSize3 = new TextSize("MEDIUM", 2);
            MEDIUM = textSize3;
            TextSize[] textSizeArr = {textSize, textSize2, textSize3, new TextSize("LARGE", 3)};
            $VALUES = textSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textSizeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TextSize valueOf(String str) {
            return (TextSize) Enum.valueOf(TextSize.class, str);
        }

        public static TextSize[] values() {
            return (TextSize[]) $VALUES.clone();
        }
    }

    public CallVisualizerRowItemText(String str, TextSize textSize) {
        this.text = str;
        this.textSize = textSize;
    }

    public final String component1() {
        return this.text;
    }

    public final TextSize component2() {
        return this.textSize;
    }

    public final CallVisualizerRowItemText copy(String str, TextSize textSize) {
        return new CallVisualizerRowItemText(str, textSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerRowItemText)) {
            return false;
        }
        CallVisualizerRowItemText callVisualizerRowItemText = (CallVisualizerRowItemText) obj;
        return Intrinsics.areEqual(this.text, callVisualizerRowItemText.text) && this.textSize == callVisualizerRowItemText.textSize;
    }

    public final String getText() {
        return this.text;
    }

    public final TextSize getTextSize() {
        return this.textSize;
    }

    public final int hashCode() {
        return this.textSize.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        return "CallVisualizerRowItemText(text=" + this.text + ", textSize=" + this.textSize + ")";
    }
}
