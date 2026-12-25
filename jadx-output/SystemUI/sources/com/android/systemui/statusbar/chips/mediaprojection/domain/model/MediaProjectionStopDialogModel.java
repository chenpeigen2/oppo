package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaProjectionStopDialogModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden implements MediaProjectionStopDialogModel {
        public static final Hidden INSTANCE = new Hidden();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Hidden);
        }

        public final int hashCode() {
            return -618354261;
        }

        public String toString() {
            return "Hidden";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Shown implements MediaProjectionStopDialogModel {
        private final SystemUIDialog.Delegate dialogDelegate;
        private final Function0 onDismissAction;

        public Shown(SystemUIDialog.Delegate delegate, Function0 function0) {
            this.dialogDelegate = delegate;
            this.onDismissAction = function0;
        }

        public final SystemUIDialog.Delegate component1() {
            return this.dialogDelegate;
        }

        public final Shown copy(SystemUIDialog.Delegate delegate, Function0 function0) {
            return new Shown(delegate, function0);
        }

        public final void createAndShowDialog() {
            SystemUIDialog systemUIDialogCreateDialog = this.dialogDelegate.createDialog();
            systemUIDialogCreateDialog.setCanceledOnTouchOutside(false);
            MediaProjectionStopDialogModel$Shown$createAndShowDialog$1 mediaProjectionStopDialogModel$Shown$createAndShowDialog$1 = new MediaProjectionStopDialogModel$Shown$createAndShowDialog$1();
            mediaProjectionStopDialogModel$Shown$createAndShowDialog$1.this$0 = this;
            VarHandle.storeStoreFence();
            systemUIDialogCreateDialog.setOnCancelListener(mediaProjectionStopDialogModel$Shown$createAndShowDialog$1);
            MediaProjectionStopDialogModel$Shown$createAndShowDialog$2 mediaProjectionStopDialogModel$Shown$createAndShowDialog$2 = new MediaProjectionStopDialogModel$Shown$createAndShowDialog$2();
            mediaProjectionStopDialogModel$Shown$createAndShowDialog$2.this$0 = this;
            VarHandle.storeStoreFence();
            systemUIDialogCreateDialog.setOnDismissListener(mediaProjectionStopDialogModel$Shown$createAndShowDialog$2);
            systemUIDialogCreateDialog.show();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Shown)) {
                return false;
            }
            Shown shown = (Shown) obj;
            return Intrinsics.areEqual(this.dialogDelegate, shown.dialogDelegate) && Intrinsics.areEqual(this.onDismissAction, shown.onDismissAction);
        }

        public final SystemUIDialog.Delegate getDialogDelegate() {
            return this.dialogDelegate;
        }

        public final int hashCode() {
            return this.onDismissAction.hashCode() + (this.dialogDelegate.hashCode() * 31);
        }

        public String toString() {
            return "Shown(dialogDelegate=" + this.dialogDelegate + ", onDismissAction=" + this.onDismissAction + ")";
        }
    }
}
