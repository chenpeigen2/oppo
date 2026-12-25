package com.android.systemui.screencapture.record.smallscreen.shared.model;

import android.view.Display;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface RecordDetailsTargetModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SingleApp implements RecordDetailsTargetModel {
        private final CharSequence appLabel;
        private final ScreenCaptureTarget screenCaptureTarget;
        private final ScreenCaptureRecentTask task;
        private final Text label = new Text.Resource(R.string.screen_record_single_app);
        public final boolean isSelectable = true;
        public final boolean shouldShowAppSelector = true;
        public final int warningMessageRes = R.string.screenrecord_permission_dialog_warning_single_app;

        public SingleApp(ScreenCaptureRecentTask screenCaptureRecentTask, CharSequence charSequence) {
            this.task = screenCaptureRecentTask;
            this.appLabel = charSequence;
            this.screenCaptureTarget = new ScreenCaptureTarget.App(screenCaptureRecentTask.getDisplayId(), screenCaptureRecentTask.getTaskId());
        }

        public final ScreenCaptureRecentTask component1() {
            return this.task;
        }

        public final CharSequence component2() {
            return this.appLabel;
        }

        public final SingleApp copy(ScreenCaptureRecentTask screenCaptureRecentTask, CharSequence charSequence) {
            return new SingleApp(screenCaptureRecentTask, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SingleApp)) {
                return false;
            }
            SingleApp singleApp = (SingleApp) obj;
            return Intrinsics.areEqual(this.task, singleApp.task) && Intrinsics.areEqual(this.appLabel, singleApp.appLabel);
        }

        public final CharSequence getAppLabel() {
            return this.appLabel;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanShowTouches() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseCamera() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseMarkup() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public Text getLabel() {
            return this.label;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public ScreenCaptureTarget getScreenCaptureTarget() {
            return this.screenCaptureTarget;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getShouldShowAppSelector() {
            return this.shouldShowAppSelector;
        }

        public final ScreenCaptureRecentTask getTask() {
            return this.task;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public int getWarningMessageRes() {
            return this.warningMessageRes;
        }

        public final int hashCode() {
            int iHashCode = this.task.hashCode() * 31;
            CharSequence charSequence = this.appLabel;
            return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public final boolean isSelectable() {
            return this.isSelectable;
        }

        public String toString() {
            return "SingleApp(task=" + this.task + ", appLabel=" + ((Object) this.appLabel) + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SingleAppNoRecents implements RecordDetailsTargetModel {
        public static final SingleAppNoRecents INSTANCE = new SingleAppNoRecents();
        private static final Text label = new Text.Resource(R.string.screen_record_single_app_no_recents);
        private static final ScreenCaptureTarget screenCaptureTarget = null;

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SingleAppNoRecents);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanShowTouches() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseCamera() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseMarkup() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public Text getLabel() {
            return label;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public ScreenCaptureTarget getScreenCaptureTarget() {
            return screenCaptureTarget;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getShouldShowAppSelector() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public int getWarningMessageRes() {
            return R.string.screenrecord_permission_dialog_warning_single_app;
        }

        public final int hashCode() {
            return 1134171484;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public final boolean isSelectable() {
            return false;
        }

        public String toString() {
            return "SingleAppNoRecents";
        }
    }

    boolean getCanShowTouches();

    boolean getCanUseCamera();

    boolean getCanUseMarkup();

    Text getLabel();

    ScreenCaptureTarget getScreenCaptureTarget();

    boolean getShouldShowAppSelector();

    int getWarningMessageRes();

    boolean isSelectable();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EntireScreen implements RecordDetailsTargetModel {
        public final boolean canShowTouches;
        public final boolean canUseCamera;
        public final boolean canUseMarkup;
        public final boolean isSelectable;
        private final Text label;
        private final ScreenCaptureTarget screenCaptureTarget;
        public final int warningMessageRes;

        public EntireScreen(ScreenCaptureTarget screenCaptureTarget, Text text) {
            this.screenCaptureTarget = screenCaptureTarget;
            this.label = text;
            this.isSelectable = true;
            this.canShowTouches = true;
            this.canUseMarkup = true;
            this.canUseCamera = true;
            this.warningMessageRes = R.string.screenrecord_permission_dialog_warning_entire_screen;
        }

        public final ScreenCaptureTarget component1() {
            return this.screenCaptureTarget;
        }

        public final Text component2() {
            return this.label;
        }

        public final EntireScreen copy(ScreenCaptureTarget screenCaptureTarget, Text text) {
            return new EntireScreen(screenCaptureTarget, text);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EntireScreen)) {
                return false;
            }
            EntireScreen entireScreen = (EntireScreen) obj;
            return Intrinsics.areEqual(this.screenCaptureTarget, entireScreen.screenCaptureTarget) && Intrinsics.areEqual(this.label, entireScreen.label);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanShowTouches() {
            return this.canShowTouches;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseCamera() {
            return this.canUseCamera;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getCanUseMarkup() {
            return this.canUseMarkup;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public Text getLabel() {
            return this.label;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public ScreenCaptureTarget getScreenCaptureTarget() {
            return this.screenCaptureTarget;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public boolean getShouldShowAppSelector() {
            return false;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public int getWarningMessageRes() {
            return this.warningMessageRes;
        }

        public final int hashCode() {
            return this.label.hashCode() + (this.screenCaptureTarget.hashCode() * 31);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel
        public final boolean isSelectable() {
            return this.isSelectable;
        }

        public String toString() {
            return "EntireScreen(screenCaptureTarget=" + this.screenCaptureTarget + ", label=" + this.label + ")";
        }

        public EntireScreen(Display display, Text text) {
            this(new ScreenCaptureTarget.Fullscreen(display.getDisplayId()), text);
        }
    }
}
