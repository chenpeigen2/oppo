package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AppBarWithSearchColors {
    public final long appBarActionIconColor;
    public final long appBarContainerColor;
    public final long appBarNavigationIconColor;
    public final long scrolledAppBarContainerColor;
    public final long scrolledSearchBarContainerColor;
    private final SearchBarColors searchBarColors;

    public AppBarWithSearchColors(SearchBarColors searchBarColors, long j, long j2, long j3, long j4, long j5) {
        this.searchBarColors = searchBarColors;
        this.scrolledSearchBarContainerColor = j;
        this.appBarContainerColor = j2;
        this.scrolledAppBarContainerColor = j3;
        this.appBarNavigationIconColor = j4;
        this.appBarActionIconColor = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBarWithSearchColors)) {
            return false;
        }
        AppBarWithSearchColors appBarWithSearchColors = (AppBarWithSearchColors) obj;
        if (!Intrinsics.areEqual(this.searchBarColors, appBarWithSearchColors.searchBarColors)) {
            return false;
        }
        long j = appBarWithSearchColors.scrolledSearchBarContainerColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.scrolledSearchBarContainerColor, j) && ULong.m10838equalsimpl0(this.appBarContainerColor, appBarWithSearchColors.appBarContainerColor) && ULong.m10838equalsimpl0(this.scrolledAppBarContainerColor, appBarWithSearchColors.scrolledAppBarContainerColor) && ULong.m10838equalsimpl0(this.appBarNavigationIconColor, appBarWithSearchColors.appBarNavigationIconColor) && ULong.m10838equalsimpl0(this.appBarActionIconColor, appBarWithSearchColors.appBarActionIconColor);
    }

    /* renamed from: getAppBarActionIconColor-0d7_KjU, reason: not valid java name */
    public final long m1059getAppBarActionIconColor0d7_KjU() {
        return this.appBarActionIconColor;
    }

    /* renamed from: getAppBarContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1060getAppBarContainerColor0d7_KjU() {
        return this.appBarContainerColor;
    }

    /* renamed from: getAppBarNavigationIconColor-0d7_KjU, reason: not valid java name */
    public final long m1061getAppBarNavigationIconColor0d7_KjU() {
        return this.appBarNavigationIconColor;
    }

    /* renamed from: getScrolledAppBarContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1062getScrolledAppBarContainerColor0d7_KjU() {
        return this.scrolledAppBarContainerColor;
    }

    /* renamed from: getScrolledSearchBarContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1063getScrolledSearchBarContainerColor0d7_KjU() {
        return this.scrolledSearchBarContainerColor;
    }

    public final SearchBarColors getSearchBarColors() {
        return this.searchBarColors;
    }

    public final int hashCode() {
        int iHashCode = this.searchBarColors.hashCode() * 31;
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.appBarActionIconColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.scrolledSearchBarContainerColor), 31, this.appBarContainerColor), 31, this.scrolledAppBarContainerColor), 31, this.appBarNavigationIconColor);
    }
}
