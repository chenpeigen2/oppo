package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarColors {
    public final long containerColor;
    public final long dividerColor;
    private final TextFieldColors inputFieldColors;

    public SearchBarColors(long j, long j2, TextFieldColors textFieldColors) {
        this.containerColor = j;
        this.dividerColor = j2;
        this.inputFieldColors = textFieldColors;
    }

    /* renamed from: copy-jxsXWHM, reason: not valid java name */
    public final SearchBarColors m1562copyjxsXWHM(long j, long j2, TextFieldColors textFieldColors) {
        return new SearchBarColors(j, j2, textFieldColors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBarColors)) {
            return false;
        }
        SearchBarColors searchBarColors = (SearchBarColors) obj;
        long j = searchBarColors.containerColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.containerColor, j) && ULong.m10838equalsimpl0(this.dividerColor, searchBarColors.dividerColor) && Intrinsics.areEqual(this.inputFieldColors, searchBarColors.inputFieldColors);
    }

    /* renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1563getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* renamed from: getDividerColor-0d7_KjU, reason: not valid java name */
    public final long m1564getDividerColor0d7_KjU() {
        return this.dividerColor;
    }

    public final TextFieldColors getInputFieldColors() {
        return this.inputFieldColors;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return this.inputFieldColors.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.containerColor) * 31, 31, this.dividerColor);
    }
}
