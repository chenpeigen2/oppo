package com.android.wm.shell.shared;

import android.graphics.Typeface;
import android.widget.TextView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TypefaceUtils {
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FontFamily {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FontFamily[] $VALUES;
        private final String value;
        public static final FontFamily GSF_DISPLAY_LARGE = new FontFamily("GSF_DISPLAY_LARGE", 0, "variable-display-large");
        public static final FontFamily GSF_DISPLAY_MEDIUM = new FontFamily("GSF_DISPLAY_MEDIUM", 1, "variable-display-medium");
        public static final FontFamily GSF_DISPLAY_SMALL = new FontFamily("GSF_DISPLAY_SMALL", 2, "variable-display-small");
        public static final FontFamily GSF_HEADLINE_LARGE = new FontFamily("GSF_HEADLINE_LARGE", 3, "variable-headline-large");
        public static final FontFamily GSF_HEADLINE_MEDIUM = new FontFamily("GSF_HEADLINE_MEDIUM", 4, "variable-headline-medium");
        public static final FontFamily GSF_HEADLINE_SMALL = new FontFamily("GSF_HEADLINE_SMALL", 5, "variable-headline-small");
        public static final FontFamily GSF_TITLE_LARGE = new FontFamily("GSF_TITLE_LARGE", 6, "variable-title-large");
        public static final FontFamily GSF_TITLE_MEDIUM = new FontFamily("GSF_TITLE_MEDIUM", 7, "variable-title-medium");
        public static final FontFamily GSF_TITLE_SMALL = new FontFamily("GSF_TITLE_SMALL", 8, "variable-title-small");
        public static final FontFamily GSF_LABEL_LARGE = new FontFamily("GSF_LABEL_LARGE", 9, "variable-label-large");
        public static final FontFamily GSF_LABEL_MEDIUM = new FontFamily("GSF_LABEL_MEDIUM", 10, "variable-label-medium");
        public static final FontFamily GSF_LABEL_SMALL = new FontFamily("GSF_LABEL_SMALL", 11, "variable-label-small");
        public static final FontFamily GSF_BODY_LARGE = new FontFamily("GSF_BODY_LARGE", 12, "variable-body-large");
        public static final FontFamily GSF_BODY_MEDIUM = new FontFamily("GSF_BODY_MEDIUM", 13, "variable-body-medium");
        public static final FontFamily GSF_BODY_SMALL = new FontFamily("GSF_BODY_SMALL", 14, "variable-body-small");
        public static final FontFamily GSF_DISPLAY_LARGE_EMPHASIZED = new FontFamily("GSF_DISPLAY_LARGE_EMPHASIZED", 15, "variable-display-large-emphasized");
        public static final FontFamily GSF_DISPLAY_MEDIUM_EMPHASIZED = new FontFamily("GSF_DISPLAY_MEDIUM_EMPHASIZED", 16, "variable-display-medium-emphasized");
        public static final FontFamily GSF_DISPLAY_SMALL_EMPHASIZED = new FontFamily("GSF_DISPLAY_SMALL_EMPHASIZED", 17, "variable-display-small-emphasized");
        public static final FontFamily GSF_HEADLINE_LARGE_EMPHASIZED = new FontFamily("GSF_HEADLINE_LARGE_EMPHASIZED", 18, "variable-headline-large-emphasized");
        public static final FontFamily GSF_HEADLINE_MEDIUM_EMPHASIZED = new FontFamily("GSF_HEADLINE_MEDIUM_EMPHASIZED", 19, "variable-headline-medium-emphasized");
        public static final FontFamily GSF_HEADLINE_SMALL_EMPHASIZED = new FontFamily("GSF_HEADLINE_SMALL_EMPHASIZED", 20, "variable-headline-small-emphasized");
        public static final FontFamily GSF_TITLE_LARGE_EMPHASIZED = new FontFamily("GSF_TITLE_LARGE_EMPHASIZED", 21, "variable-title-large-emphasized");
        public static final FontFamily GSF_TITLE_MEDIUM_EMPHASIZED = new FontFamily("GSF_TITLE_MEDIUM_EMPHASIZED", 22, "variable-title-medium-emphasized");
        public static final FontFamily GSF_TITLE_SMALL_EMPHASIZED = new FontFamily("GSF_TITLE_SMALL_EMPHASIZED", 23, "variable-title-small-emphasized");
        public static final FontFamily GSF_LABEL_LARGE_EMPHASIZED = new FontFamily("GSF_LABEL_LARGE_EMPHASIZED", 24, "variable-label-large-emphasized");
        public static final FontFamily GSF_LABEL_MEDIUM_EMPHASIZED = new FontFamily("GSF_LABEL_MEDIUM_EMPHASIZED", 25, "variable-label-medium-emphasized");
        public static final FontFamily GSF_LABEL_SMALL_EMPHASIZED = new FontFamily("GSF_LABEL_SMALL_EMPHASIZED", 26, "variable-label-small-emphasized");
        public static final FontFamily GSF_BODY_LARGE_EMPHASIZED = new FontFamily("GSF_BODY_LARGE_EMPHASIZED", 27, "variable-body-large-emphasized");
        public static final FontFamily GSF_BODY_MEDIUM_EMPHASIZED = new FontFamily("GSF_BODY_MEDIUM_EMPHASIZED", 28, "variable-body-medium-emphasized");
        public static final FontFamily GSF_BODY_SMALL_EMPHASIZED = new FontFamily("GSF_BODY_SMALL_EMPHASIZED", 29, "variable-body-small-emphasized");

        private static final /* synthetic */ FontFamily[] $values() {
            return new FontFamily[]{GSF_DISPLAY_LARGE, GSF_DISPLAY_MEDIUM, GSF_DISPLAY_SMALL, GSF_HEADLINE_LARGE, GSF_HEADLINE_MEDIUM, GSF_HEADLINE_SMALL, GSF_TITLE_LARGE, GSF_TITLE_MEDIUM, GSF_TITLE_SMALL, GSF_LABEL_LARGE, GSF_LABEL_MEDIUM, GSF_LABEL_SMALL, GSF_BODY_LARGE, GSF_BODY_MEDIUM, GSF_BODY_SMALL, GSF_DISPLAY_LARGE_EMPHASIZED, GSF_DISPLAY_MEDIUM_EMPHASIZED, GSF_DISPLAY_SMALL_EMPHASIZED, GSF_HEADLINE_LARGE_EMPHASIZED, GSF_HEADLINE_MEDIUM_EMPHASIZED, GSF_HEADLINE_SMALL_EMPHASIZED, GSF_TITLE_LARGE_EMPHASIZED, GSF_TITLE_MEDIUM_EMPHASIZED, GSF_TITLE_SMALL_EMPHASIZED, GSF_LABEL_LARGE_EMPHASIZED, GSF_LABEL_MEDIUM_EMPHASIZED, GSF_LABEL_SMALL_EMPHASIZED, GSF_BODY_LARGE_EMPHASIZED, GSF_BODY_MEDIUM_EMPHASIZED, GSF_BODY_SMALL_EMPHASIZED};
        }

        static {
            FontFamily[] fontFamilyArr$values = $values();
            $VALUES = fontFamilyArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(fontFamilyArr$values);
        }

        private FontFamily(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FontFamily valueOf(String str) {
            return (FontFamily) Enum.valueOf(FontFamily.class, str);
        }

        public static FontFamily[] values() {
            return (FontFamily[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static final void setTypeface(TextView textView, FontFamily fontFamily) {
        Companion.setTypeface(textView, fontFamily);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void setTypeface$default(Companion companion, TextView textView, FontFamily fontFamily, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            companion.setTypeface(textView, fontFamily, i);
        }

        public final void setTypeface(TextView textView, FontFamily fontFamily, int i) {
            if (textView != null) {
                textView.setTypeface(Typeface.create(fontFamily.getValue(), i));
            }
        }

        private Companion() {
        }

        public final void setTypeface(TextView textView, FontFamily fontFamily) {
            setTypeface$default(this, textView, fontFamily, 0, 4, null);
        }
    }

    public static final void setTypeface(TextView textView, FontFamily fontFamily, int i) {
        Companion.setTypeface(textView, fontFamily, i);
    }
}
