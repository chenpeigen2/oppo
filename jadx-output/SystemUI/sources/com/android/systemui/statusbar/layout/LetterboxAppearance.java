package com.android.systemui.statusbar.layout;

import android.view.InsetsFlags;
import android.view.ViewDebug;
import com.android.internal.view.AppearanceRegion;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LetterboxAppearance {
    public final int appearance;
    private final List<AppearanceRegion> appearanceRegions;

    public LetterboxAppearance(int i, List<? extends AppearanceRegion> list) {
        this.appearance = i;
        this.appearanceRegions = list;
    }

    public final List<AppearanceRegion> component2() {
        return this.appearanceRegions;
    }

    public final LetterboxAppearance copy(int i, List<? extends AppearanceRegion> list) {
        return new LetterboxAppearance(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxAppearance)) {
            return false;
        }
        LetterboxAppearance letterboxAppearance = (LetterboxAppearance) obj;
        return this.appearance == letterboxAppearance.appearance && Intrinsics.areEqual(this.appearanceRegions, letterboxAppearance.appearanceRegions);
    }

    public final int getAppearance() {
        return this.appearance;
    }

    public final List<AppearanceRegion> getAppearanceRegions() {
        return this.appearanceRegions;
    }

    public final int hashCode() {
        return this.appearanceRegions.hashCode() + (Integer.hashCode(this.appearance) * 31);
    }

    public String toString() {
        return "LetterboxAppearance{" + ViewDebug.flagsToString(InsetsFlags.class, "appearance", this.appearance) + ", " + this.appearanceRegions + "}";
    }
}
