package androidx.window.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualStateRequest {
    public boolean sustainedVisualsEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public boolean isSustainedVisualsEnabled;

        public final VisualStateRequest build() {
            boolean z = this.isSustainedVisualsEnabled;
            VisualStateRequest visualStateRequest = new VisualStateRequest();
            visualStateRequest.sustainedVisualsEnabled = z;
            VarHandle.storeStoreFence();
            return visualStateRequest;
        }

        public final Builder setSustainedVisualsEnabled(boolean z) {
            this.isSustainedVisualsEnabled = z;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VisualStateRequest) && this.sustainedVisualsEnabled == ((VisualStateRequest) obj).sustainedVisualsEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.sustainedVisualsEnabled);
    }

    public String toString() {
        return ChangeSize$$ExternalSyntheticOutline0.m(new StringBuilder("VisualStateRequest{isSustainedVisualsEnabled="), this.sustainedVisualsEnabled, '}');
    }
}
