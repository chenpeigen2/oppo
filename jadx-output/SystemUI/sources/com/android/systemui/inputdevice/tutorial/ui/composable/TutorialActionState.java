package com.android.systemui.inputdevice.tutorial.ui.composable;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.runtime.saveable.Saver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TutorialActionState {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Saver stateSaver() {
            TutorialActionState$Companion$$ExternalSyntheticLambda0 tutorialActionState$Companion$$ExternalSyntheticLambda0 = new TutorialActionState$Companion$$ExternalSyntheticLambda0();
            VarHandle.storeStoreFence();
            TutorialActionState$Companion$$ExternalSyntheticLambda1 tutorialActionState$Companion$$ExternalSyntheticLambda1 = new TutorialActionState$Companion$$ExternalSyntheticLambda1();
            VarHandle.storeStoreFence();
            return MapSaverKt.mapSaver(tutorialActionState$Companion$$ExternalSyntheticLambda0, tutorialActionState$Companion$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Error implements TutorialActionState {
        public static final Error INSTANCE = new Error();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public final int hashCode() {
            return -1127423507;
        }

        public String toString() {
            return "Error";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Finished implements TutorialActionState {
        public final int successAnimation;

        public Finished(int i) {
            this.successAnimation = i;
        }

        public final Finished copy(int i) {
            return new Finished(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Finished) && this.successAnimation == ((Finished) obj).successAnimation;
        }

        public final int getSuccessAnimation() {
            return this.successAnimation;
        }

        public final int hashCode() {
            return Integer.hashCode(this.successAnimation);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.successAnimation, "Finished(successAnimation=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InProgress implements TutorialActionState, Progress {
        private final String endMarker;
        public final float progress;
        private final String startMarker;

        public InProgress(float f, String str, String str2) {
            this.progress = f;
            this.startMarker = str;
            this.endMarker = str2;
        }

        public final String component2() {
            return this.startMarker;
        }

        public final String component3() {
            return this.endMarker;
        }

        public final InProgress copy(float f, String str, String str2) {
            return new InProgress(f, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Float.compare(this.progress, inProgress.progress) == 0 && Intrinsics.areEqual(this.startMarker, inProgress.startMarker) && Intrinsics.areEqual(this.endMarker, inProgress.endMarker);
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public String getEndMarker() {
            return this.endMarker;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public float getProgress() {
            return this.progress;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public String getStartMarker() {
            return this.startMarker;
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.progress) * 31;
            String str = this.startMarker;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.endMarker;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.startMarker;
            String str2 = this.endMarker;
            StringBuilder sb = new StringBuilder("InProgress(progress=");
            sb.append(this.progress);
            sb.append(", startMarker=");
            sb.append(str);
            sb.append(", endMarker=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InProgressAfterError implements TutorialActionState, Progress {
        private final InProgress inProgress;

        public InProgressAfterError(InProgress inProgress) {
            this.inProgress = inProgress;
        }

        public final InProgress component1() {
            return this.inProgress;
        }

        public final InProgressAfterError copy(InProgress inProgress) {
            return new InProgressAfterError(inProgress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InProgressAfterError) && Intrinsics.areEqual(this.inProgress, ((InProgressAfterError) obj).inProgress);
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public String getEndMarker() {
            return this.inProgress.getEndMarker();
        }

        public final InProgress getInProgress() {
            return this.inProgress;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public float getProgress() {
            return this.inProgress.getProgress();
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public String getStartMarker() {
            return this.inProgress.getStartMarker();
        }

        public final int hashCode() {
            return this.inProgress.hashCode();
        }

        public String toString() {
            return "InProgressAfterError(inProgress=" + this.inProgress + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotStarted implements TutorialActionState {
        public static final NotStarted INSTANCE = new NotStarted();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotStarted);
        }

        public final int hashCode() {
            return -757726871;
        }

        public String toString() {
            return "NotStarted";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PartialSuccess implements TutorialActionState {
        public static final PartialSuccess INSTANCE = new PartialSuccess();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PartialSuccess);
        }

        public final int hashCode() {
            return -1045459715;
        }

        public String toString() {
            return "PartialSuccess";
        }
    }
}
