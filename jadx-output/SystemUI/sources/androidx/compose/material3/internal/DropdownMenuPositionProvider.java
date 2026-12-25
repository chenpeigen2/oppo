package androidx.compose.material3.internal;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    private final MenuPosition.Vertical bottomToAnchorTop;
    private final MenuPosition.Vertical bottomToWindowBottom;
    private final MenuPosition.Vertical centerToAnchorTop;
    public final long contentOffset;
    private final Density density;
    private final MenuPosition.Horizontal endToAnchorEnd;
    public final int horizontalMargin;
    private final MenuPosition.Horizontal leftToWindowLeft;
    private final Function2 onPositionCalculated;
    private final MenuPosition.Horizontal rightToWindowRight;
    private final MenuPosition.Horizontal startToAnchorStart;
    private final MenuPosition.Vertical topToAnchorBottom;
    private final MenuPosition.Vertical topToWindowTop;
    public final int verticalMargin;

    public DropdownMenuPositionProvider(long j, Density density, int i, int i2, Function2 function2) {
        this.contentOffset = j;
        this.density = density;
        this.verticalMargin = i;
        this.horizontalMargin = i2;
        this.onPositionCalculated = function2;
        int iMo233roundToPx0680j_4 = density.mo233roundToPx0680j_4(DpOffset.m4528getXD9Ej5fM(j));
        MenuPosition menuPosition = MenuPosition.INSTANCE;
        this.startToAnchorStart = menuPosition.startToAnchorStart(iMo233roundToPx0680j_4);
        this.endToAnchorEnd = menuPosition.endToAnchorEnd(iMo233roundToPx0680j_4);
        this.leftToWindowLeft = menuPosition.leftToWindowLeft(i2);
        this.rightToWindowRight = menuPosition.rightToWindowRight(i2);
        int iMo233roundToPx0680j_42 = density.mo233roundToPx0680j_4(DpOffset.m4530getYD9Ej5fM(j));
        this.topToAnchorBottom = menuPosition.topToAnchorBottom(iMo233roundToPx0680j_42);
        this.bottomToAnchorTop = menuPosition.bottomToAnchorTop(iMo233roundToPx0680j_42);
        this.centerToAnchorTop = menuPosition.centerToAnchorTop(iMo233roundToPx0680j_42);
        this.topToWindowTop = menuPosition.topToWindowTop(i);
        this.bottomToWindowBottom = menuPosition.bottomToWindowBottom(i);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        IntRect intRect2;
        long j3;
        int iMo1907position95KtPRI;
        int i;
        int i2;
        int i3;
        int i4 = (int) (j >> 32);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MenuPosition.Horizontal[]{this.startToAnchorStart, this.endToAnchorEnd, ((int) (intRect.m4562getCenternOccac() >> 32)) < i4 / 2 ? this.leftToWindowLeft : this.rightToWindowRight});
        int size = listListOf.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                intRect2 = intRect;
                j3 = j;
                iMo1907position95KtPRI = 0;
                break;
            }
            int i6 = (int) (j2 >> 32);
            intRect2 = intRect;
            j3 = j;
            iMo1907position95KtPRI = ((MenuPosition.Horizontal) listListOf.get(i5)).mo1907position95KtPRI(intRect2, j3, i6, layoutDirection);
            if (i5 == CollectionsKt__CollectionsKt.getLastIndex(listListOf) || (iMo1907position95KtPRI >= (i3 = this.horizontalMargin) && i6 + iMo1907position95KtPRI <= i4 - i3)) {
                break;
            }
            i5++;
        }
        int i7 = (int) (j3 & 4294967295L);
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new MenuPosition.Vertical[]{this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, ((int) (intRect2.m4562getCenternOccac() & 4294967295L)) < i7 / 2 ? this.topToWindowTop : this.bottomToWindowBottom});
        int size2 = listListOf2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            int i9 = (int) (j2 & 4294967295L);
            int iMo1908positionJVtK1S4 = ((MenuPosition.Vertical) listListOf2.get(i8)).mo1908positionJVtK1S4(intRect2, j3, i9);
            if (i8 == CollectionsKt__CollectionsKt.getLastIndex(listListOf2) || (iMo1908positionJVtK1S4 >= (i2 = this.verticalMargin) && i9 + iMo1908positionJVtK1S4 <= i7 - i2)) {
                i = iMo1908positionJVtK1S4;
                break;
            }
        }
        i = 0;
        long j4 = (iMo1907position95KtPRI << 32) | (i & 4294967295L);
        this.onPositionCalculated.invoke(intRect2, IntRectKt.m4571IntRectVbeCjmY(j4, j2));
        return j4;
    }

    public final Density component2() {
        return this.density;
    }

    public final Function2 component5() {
        return this.onPositionCalculated;
    }

    /* renamed from: copy-_0NXZrk, reason: not valid java name */
    public final DropdownMenuPositionProvider m1931copy_0NXZrk(long j, Density density, int i, int i2, Function2 function2) {
        return new DropdownMenuPositionProvider(j, density, i, i2, function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DropdownMenuPositionProvider) {
            DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
            if (this.contentOffset == dropdownMenuPositionProvider.contentOffset && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && this.horizontalMargin == dropdownMenuPositionProvider.horizontalMargin && Intrinsics.areEqual(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getContentOffset-RKDOV3M, reason: not valid java name */
    public final long m1932getContentOffsetRKDOV3M() {
        return this.contentOffset;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final int getHorizontalMargin() {
        return this.horizontalMargin;
    }

    public final Function2 getOnPositionCalculated() {
        return this.onPositionCalculated;
    }

    public final int getVerticalMargin() {
        return this.verticalMargin;
    }

    public final int hashCode() {
        return this.onPositionCalculated.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.horizontalMargin, MonoSpline$$ExternalSyntheticOutline0.m(this.verticalMargin, (this.density.hashCode() + (Long.hashCode(this.contentOffset) * 31)) * 31, 31), 31);
    }

    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m4532toStringimpl(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", horizontalMargin=" + this.horizontalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j, Density density, Function2 function2, int i) {
        this(j, density, density.mo233roundToPx0680j_4(MenuKt.getMenuVerticalMargin()), (i & 8) != 0 ? density.mo233roundToPx0680j_4(MenuKt.getMenuHorizontalMargin()) : 0, function2);
    }
}
