package com.android.systemui.screencapture.record.smallscreen.ui;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SnackbarDialogDelegate implements DialogDelegate {
    private final ScreenCaptureRecordFeaturesInteractor featuresInteractor;
    private final Function0 onDismissed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.SnackbarDialogDelegate$onCreate$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ SnackbarDialogDelegate this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.onDismissed.invoke();
        }
    }

    public SnackbarDialogDelegate(ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, Function0 function0) {
        this.featuresInteractor = screenCaptureRecordFeaturesInteractor;
        this.onDismissed = function0;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        super.onCreate((Dialog) systemUIDialog, bundle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnDismissListener(anonymousClass1);
        Window window = systemUIDialog.getWindow();
        window.getClass();
        window.setGravity(this.featuresInteractor.isLargeScreenScreencaptureEnabled() ? 81 : 49);
        window.addFlags(R.string.config_systemAutomotiveCluster);
        window.addPrivateFlags(536870912);
        window.setWindowAnimations(-1);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public int getHeight(SystemUIDialog systemUIDialog) {
        return -2;
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public int getWidth(SystemUIDialog systemUIDialog) {
        return -2;
    }
}
