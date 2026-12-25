package com.android.systemui.screencapture.common.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenCaptureUiState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Invisible implements ScreenCaptureUiState {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible implements ScreenCaptureUiState {
        private final ScreenCaptureUiParameters parameters;

        public Visible(ScreenCaptureUiParameters screenCaptureUiParameters) {
            this.parameters = screenCaptureUiParameters;
        }

        public final ScreenCaptureUiParameters component1() {
            return this.parameters;
        }

        public final Visible copy(ScreenCaptureUiParameters screenCaptureUiParameters) {
            return new Visible(screenCaptureUiParameters);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Visible) && Intrinsics.areEqual(this.parameters, ((Visible) obj).parameters);
        }

        public final ScreenCaptureUiParameters getParameters() {
            return this.parameters;
        }

        public final int hashCode() {
            return this.parameters.hashCode();
        }

        public String toString() {
            return "Visible(parameters=" + this.parameters + ")";
        }
    }
}
