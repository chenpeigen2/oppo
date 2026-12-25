package com.android.systemui.volume.dialog.shared.model;

import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogCsdWarningModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Invisible implements VolumeDialogCsdWarningModel {
        public static final Invisible INSTANCE = new Invisible();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Invisible);
        }

        public final int hashCode() {
            return -883243775;
        }

        public String toString() {
            return "Invisible";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible implements VolumeDialogCsdWarningModel {
        public final long duration;
        public final int warning;

        public Visible(int i, long j) {
            this.warning = i;
            this.duration = j;
        }

        /* renamed from: copy-HG0u8IE, reason: not valid java name */
        public final Visible m6918copyHG0u8IE(int i, long j) {
            return new Visible(i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Visible) {
                Visible visible = (Visible) obj;
                if (this.warning == visible.warning) {
                    long j = visible.duration;
                    Duration.Companion companion = Duration.Companion;
                    return this.duration == j;
                }
            }
            return false;
        }

        /* renamed from: getDuration-UwyO8pc, reason: not valid java name */
        public final long m6919getDurationUwyO8pc() {
            return this.duration;
        }

        public final int getWarning() {
            return this.warning;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.warning) * 31;
            Duration.Companion companion = Duration.Companion;
            return Long.hashCode(this.duration) + iHashCode;
        }

        public String toString() {
            return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.warning, "Visible(warning=", ", duration=", Duration.m11105toStringimpl(this.duration), ")");
        }
    }
}
