package com.android.systemui.bouncer.ui.viewmodel;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationPatternCoordinate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PatternDotViewModel {
    public final int x;
    public final int y;

    public PatternDotViewModel(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public final PatternDotViewModel copy(int i, int i2) {
        return new PatternDotViewModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternDotViewModel)) {
            return false;
        }
        PatternDotViewModel patternDotViewModel = (PatternDotViewModel) obj;
        return this.x == patternDotViewModel.x && this.y == patternDotViewModel.y;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int hashCode() {
        return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
    }

    public final AuthenticationPatternCoordinate toCoordinate() {
        return new AuthenticationPatternCoordinate(this.x, this.y);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("PatternDotViewModel(x=", this.x, this.y, ", y=", ")");
    }
}
