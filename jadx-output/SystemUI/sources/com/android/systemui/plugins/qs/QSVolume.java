package com.android.systemui.plugins.qs;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSVolume {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int MUSIC_ROUTE_BLUETOOTH = 1;
    public static final int MUSIC_ROUTE_INVALID = -1;
    public static final int MUSIC_ROUTE_NORMAL = 2;
    public static final int MUSIC_ROUTE_WIRED = 0;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MUSIC_ROUTE_BLUETOOTH = 1;
        public static final int MUSIC_ROUTE_INVALID = -1;
        public static final int MUSIC_ROUTE_NORMAL = 2;
        public static final int MUSIC_ROUTE_WIRED = 0;
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    void disableShowVolumeDialog(boolean z);

    void forceVolumeControlStream();

    NonNullObservableField<Boolean> getA11yStreamShow();

    NonNullObservableField<String> getMusicStreamLabel();

    NonNullObservableField<Boolean> getMusicStreamZenMuted();

    int getMusicVolumeLevel();

    NonNullObservableField<VolumeState> getMusicVolumeState();

    NonNullObservableField<Boolean> getRingModeChanged();

    NonNullObservableField<Integer> getVolumeUnchange();

    NonNullObservableField<Boolean> isAllowedProgressUpdate();

    void registerCallbacks();

    void setAllowProgressUpdate(long j);

    void setAllowedProgressUpdate(NonNullObservableField<Boolean> nonNullObservableField);

    void setDisAllowProgressUpdate(long j);

    void setMusicVolumeLevel(int i);

    void unregisterCallbacks();

    void updateHint();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeState {
        public static final int $stable = 8;
        private int distanceFromBottom;
        private final boolean fromKey;
        private final int level;
        private final int maxLevel;
        private final int minLevel;
        private final int route;
        private boolean zenMuted;

        public /* synthetic */ VolumeState(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, i4, i5, z, (i6 & 64) != 0 ? false : z2);
        }

        public static /* synthetic */ VolumeState copy$default(VolumeState volumeState, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i = volumeState.minLevel;
            }
            if ((i6 & 2) != 0) {
                i2 = volumeState.maxLevel;
            }
            if ((i6 & 4) != 0) {
                i3 = volumeState.level;
            }
            if ((i6 & 8) != 0) {
                i4 = volumeState.route;
            }
            if ((i6 & 16) != 0) {
                i5 = volumeState.distanceFromBottom;
            }
            if ((i6 & 32) != 0) {
                z = volumeState.zenMuted;
            }
            if ((i6 & 64) != 0) {
                z2 = volumeState.fromKey;
            }
            boolean z3 = z;
            boolean z4 = z2;
            int i7 = i5;
            int i8 = i3;
            return volumeState.copy(i, i2, i8, i4, i7, z3, z4);
        }

        public final int component1() {
            return this.minLevel;
        }

        public final int component2() {
            return this.maxLevel;
        }

        public final int component3() {
            return this.level;
        }

        public final int component4() {
            return this.route;
        }

        public final int component5() {
            return this.distanceFromBottom;
        }

        public final boolean component6() {
            return this.zenMuted;
        }

        public final boolean component7() {
            return this.fromKey;
        }

        public final VolumeState copy(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
            return new VolumeState(i, i2, i3, i4, i5, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeState)) {
                return false;
            }
            VolumeState volumeState = (VolumeState) obj;
            return this.minLevel == volumeState.minLevel && this.maxLevel == volumeState.maxLevel && this.level == volumeState.level && this.route == volumeState.route && this.distanceFromBottom == volumeState.distanceFromBottom && this.zenMuted == volumeState.zenMuted && this.fromKey == volumeState.fromKey;
        }

        public final int getDistanceFromBottom() {
            return this.distanceFromBottom;
        }

        public final boolean getFromKey() {
            return this.fromKey;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getMaxLevel() {
            return this.maxLevel;
        }

        public final int getMinLevel() {
            return this.minLevel;
        }

        public final int getRoute() {
            return this.route;
        }

        public final boolean getZenMuted() {
            return this.zenMuted;
        }

        public int hashCode() {
            return Boolean.hashCode(this.fromKey) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.distanceFromBottom, MonoSpline$$ExternalSyntheticOutline0.m(this.route, MonoSpline$$ExternalSyntheticOutline0.m(this.level, MonoSpline$$ExternalSyntheticOutline0.m(this.maxLevel, Integer.hashCode(this.minLevel) * 31, 31), 31), 31), 31), 31, this.zenMuted);
        }

        public final void setDistanceFromBottom(int i) {
            this.distanceFromBottom = i;
        }

        public final void setZenMuted(boolean z) {
            this.zenMuted = z;
        }

        public String toString() {
            int i = this.minLevel;
            int i2 = this.maxLevel;
            int i3 = this.level;
            int i4 = this.route;
            int i5 = this.distanceFromBottom;
            boolean z = this.zenMuted;
            boolean z2 = this.fromKey;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("VolumeState(minLevel=", i, i2, ", maxLevel=", ", level=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", route=", ", distanceFromBottom=", sbM);
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i5, ", zenMuted=", ", fromKey=", sbM, z);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z2);
        }

        public VolumeState(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
            this.minLevel = i;
            this.maxLevel = i2;
            this.level = i3;
            this.route = i4;
            this.distanceFromBottom = i5;
            this.zenMuted = z;
            this.fromKey = z2;
        }
    }
}
